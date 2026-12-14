package edu.campus.booking.room;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CurrentUserSelectorTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void userCanChooseAndChangeCurrentUserFromHeaderSelector() throws Exception {
        MvcResult page = mockMvc.perform(get("/rooms"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Alice (Student)")))
                .andExpect(content().string(containsString("Bob (Student)")))
                .andExpect(content().string(containsString("Carol (Staff)")))
                .andReturn();
        String html = page.getResponse().getContentAsString();
        String aliceId = idForUser(html, "Alice");
        String bobId = idForUser(html, "Bob");

        MockHttpSession session = new MockHttpSession();
        mockMvc.perform(post("/current-user").session(session).param("userId", aliceId))
                .andExpect(status().is3xxRedirection());

        MvcResult afterAlice = mockMvc.perform(get("/rooms").session(session))
                .andExpect(status().isOk())
                .andReturn();
        assertThat(afterAlice.getResponse().getContentAsString(), containsSelectedOption(aliceId, "Alice (Student)"));

        mockMvc.perform(post("/current-user").session(session).param("userId", bobId))
                .andExpect(status().is3xxRedirection());

        MvcResult afterBob = mockMvc.perform(get("/rooms").session(session))
                .andExpect(status().isOk())
                .andReturn();
        assertThat(afterBob.getResponse().getContentAsString(), containsSelectedOption(bobId, "Bob (Student)"));
    }

    private String idForUser(String html, String name) {
        Pattern pattern = Pattern.compile("<option[^>]*value=\"([^\"]+)\"[^>]*>" + Pattern.quote(name) + "\\s*\\(");
        Matcher matcher = pattern.matcher(html);
        if (!matcher.find()) {
            throw new AssertionError("No option found for user " + name + " in html: " + html);
        }
        return matcher.group(1);
    }

    private org.hamcrest.Matcher<String> containsSelectedOption(String id, String label) {
        Pattern pattern = Pattern.compile("<option[^>]*value=\"" + Pattern.quote(id) + "\"[^>]*selected[^>]*>" + Pattern.quote(label) + "</option>");
        return org.hamcrest.Matchers.matchesRegex("(?s).*" + pattern.pattern() + ".*");
    }
}
