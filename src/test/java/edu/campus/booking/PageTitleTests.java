package edu.campus.booking;

import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.UserRepository;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.matchesRegex;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PageTitleTests {

    private static final Pattern HEAD = Pattern.compile("(?s)<head\\b[^>]*>(.*?)</head>");
    private static final String NON_EMPTY_TITLE = "<title[^>]*>\\s*\\S[^<]*</title>";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RequestMappingHandlerMapping handlerMapping;

    @Test
    void everyPageRendersAndOwnsANonEmptyTitleInItsHead() throws Exception {
        List<String> paths = pagePaths();
        assertFalse(paths.isEmpty(), "No pages discovered");
        MockHttpSession session = sessionWithCurrentUser();

        for (String path : paths) {
            MvcResult result = mockMvc.perform(get(path).session(session))
                    .andExpect(status().isOk())
                    .andReturn();

            String renderedHead = headOf(result.getResponse().getContentAsString(), path + " response");
            assertThat("rendered head of " + path, renderedHead,
                    matchesRegex("(?s).*" + NON_EMPTY_TITLE + ".*"));

            String viewName = result.getModelAndView().getViewName();
            String template = new ClassPathResource("templates/" + viewName + ".html")
                    .getContentAsString(StandardCharsets.UTF_8);
            assertThat("own head of " + viewName + ".html", headOf(template, viewName + ".html"),
                    matchesRegex("(?s).*" + NON_EMPTY_TITLE + ".*"));
        }
    }

    private List<String> pagePaths() {
        String roomId = String.valueOf(roomRepository.findAll().getFirst().getId());
        List<String> discovered = handlerMapping.getHandlerMethods().entrySet().stream()
                .filter(entry -> entry.getKey().getMethodsCondition().getMethods().isEmpty()
                        || entry.getKey().getMethodsCondition().getMethods().contains(RequestMethod.GET))
                .filter(entry -> entry.getValue().getBeanType().getPackageName().startsWith("edu.campus.booking"))
                .flatMap(entry -> entry.getKey().getPatternValues().stream())
                .map(pattern -> pattern.replaceAll("\\{[^/}]+\\}", roomId))
                .toList();
        return Stream.concat(Stream.of("/welcome", "/rooms", "/rooms/" + roomId, "/rooms/" + roomId + "/book"),
                discovered.stream()).distinct().toList();
    }

    private MockHttpSession sessionWithCurrentUser() {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY,
                userRepository.findAll().getFirst().getId());
        return session;
    }

    private static String headOf(String html, String description) {
        Matcher matcher = HEAD.matcher(html);
        assertTrue(matcher.find(), "No head element in " + description);
        return matcher.group(1);
    }
}
