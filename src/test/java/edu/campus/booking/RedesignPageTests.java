package edu.campus.booking;

import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.UserRepository;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RedesignPageTests {

    private static final Pattern ROOM_CARD = Pattern.compile(
            "(?s)<article class=\"room-card\">(?:(?!</article>).)*?%s(?:(?!</article>).)*?</article>");
    private static final Pattern USER_CARD = Pattern.compile("class=\"user-card\"");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void roomsPageShowsRoomsAsCardsWithNameCapacityRestrictedBadgeAndBookButton() throws Exception {
        String html = mockMvc.perform(get("/rooms").session(sessionWithCurrentUser()))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        assertThat(html, containsString("class=\"rooms-grid\""));
        assertThat(html, not(containsString("class=\"room-table\"")));
        assertThat(html, containsString("<h1 class=\"hero-title\">Rooms</h1>"));

        String restrictedCard = cardContaining(html, "Lab 1");
        assertThat(restrictedCard, containsString("16"));
        assertThat(restrictedCard, containsString("Yes"));
        assertThat(restrictedCard, containsString("badge badge-restricted"));
        assertThat(restrictedCard, containsString("Restricted Room"));
        assertThat(restrictedCard, containsString(">Book</a>"));

        String normalCard = cardContaining(html, "Hall A");
        assertThat(normalCard, containsString("30"));
        assertThat(normalCard, containsString("No"));
        assertThat(normalCard, not(containsString("badge-restricted")));
        assertThat(normalCard, containsString(">Book</a>"));
    }

    @Test
    void welcomePageShowsEveryPredefinedUserAsACard() throws Exception {
        String html = mockMvc.perform(get("/welcome"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Matcher cards = USER_CARD.matcher(html);
        int cardCount = 0;
        while (cards.find()) {
            cardCount++;
        }
        assertEquals(userRepository.count(), cardCount);
        for (String label : userRepository.findAll().stream().map(user -> user.label()).toList()) {
            assertThat(html, containsString(label));
        }
    }

    @Test
    void everyPageRendersTheSharedFooter() throws Exception {
        MockHttpSession session = sessionWithCurrentUser();
        String roomId = String.valueOf(roomRepository.findAll().getFirst().getId());

        for (String path : List.of("/welcome", "/rooms", "/rooms/" + roomId, "/rooms/" + roomId + "/book")) {
            String html = mockMvc.perform(get(path).session(session))
                    .andExpect(status().isOk())
                    .andReturn().getResponse().getContentAsString();
            assertThat(path, html, containsString("<footer class=\"site-footer\""));
        }
    }

    @Test
    void formLabelsAreGroupedAboveTheirControls() throws Exception {
        MockHttpSession session = sessionWithCurrentUser();
        String roomId = String.valueOf(roomRepository.findAll().getFirst().getId());

        for (String path : List.of("/welcome", "/rooms", "/rooms/" + roomId + "/book")) {
            String html = mockMvc.perform(get(path).session(session))
                    .andExpect(status().isOk())
                    .andReturn().getResponse().getContentAsString();

            for (String field : List.of("userId", "type", "name", "sort", "date", "startTime", "endTime")) {
                if (!html.contains("for=\"" + field + "\"")) {
                    continue;
                }
                Pattern grouped = Pattern.compile(
                        "(?s)<div class=\"field\">\\s*<label for=\"" + field + "\">[^<]*</label>\\s*"
                                + "<(?:input|select)\\b[^>]*id=\"" + field + "\"");
                assertTrue(grouped.matcher(html).find(), path + ": " + field + " label is not above its control");
            }
        }
    }

    private MockHttpSession sessionWithCurrentUser() {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY,
                userRepository.findAll().getFirst().getId());
        return session;
    }

    private static String cardContaining(String html, String roomName) {
        Pattern withRoom = Pattern.compile(
                String.format(ROOM_CARD.pattern(), Pattern.quote(roomName)));
        Matcher matchingCard = withRoom.matcher(html);
        assertTrue(matchingCard.find(), "No Room card for " + roomName);
        return matchingCard.group();
    }
}
