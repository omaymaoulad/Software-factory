package edu.campus.booking.room;

import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.stringContainsInOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RoomListControlsTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    private MockHttpSession session;

    @BeforeEach
    void setUp() {
        session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY,
                userRepository.findAll().getFirst().getId());
    }

    @Test
    void roomsListFiltersByType() throws Exception {
        mockMvc.perform(get("/rooms").session(session).param("type", "restricted"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Lab 1")))
                .andExpect(content().string(containsString("Server Room")))
                .andExpect(content().string(not(containsString("Hall A"))))
                .andExpect(content().string(not(containsString("Conference Room"))));
    }

    @Test
    void roomsListSearchesByNameCaseInsensitiveContains() throws Exception {
        mockMvc.perform(get("/rooms").session(session).param("name", "hall"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hall A")))
                .andExpect(content().string(containsString("Hall B")))
                .andExpect(content().string(containsString("Lecture Hall C")))
                .andExpect(content().string(not(containsString("Lab 1"))));
    }

    @Test
    void roomsListSortsByCapacity() throws Exception {
        mockMvc.perform(get("/rooms").session(session).param("sort", "capacity"))
                .andExpect(status().isOk())
                .andExpect(content().string(stringContainsInOrder(
                        "Recording Studio", "Study Room 1", "Hall A", "Lecture Hall D")));
    }

    @Test
    void roomsListSortsByName() throws Exception {
        mockMvc.perform(get("/rooms").session(session).param("sort", "name"))
                .andExpect(status().isOk())
                .andExpect(content().string(stringContainsInOrder(
                        "Computer Lab 2", "Conference Room", "Exam Room", "Hall A", "Lab 1")));
    }

    @Test
    void roomsListCombinesControlsAndReflectsAppliedValues() throws Exception {
        mockMvc.perform(get("/rooms").session(session)
                        .param("type", "normal")
                        .param("name", "room")
                        .param("sort", "capacity"))
                .andExpect(status().isOk())
                .andExpect(content().string(stringContainsInOrder("Study Room 1", "Project Room 1", "Seminar Room 1")))
                .andExpect(content().string(not(containsString("Lab 1"))))
                .andExpect(content().string(containsString("name=\"type\"")))
                .andExpect(content().string(containsString("value=\"normal\"")))
                .andExpect(content().string(containsString("name=\"name\"")))
                .andExpect(content().string(containsString("value=\"room\"")))
                .andExpect(content().string(containsString("name=\"sort\"")))
                .andExpect(content().string(containsString("value=\"capacity\"")));
    }

    @Test
    void roomsListShowsMatchingCountAndNoMatchMessage() throws Exception {
        mockMvc.perform(get("/rooms").session(session).param("name", "zzzz-no-match"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("No Rooms match")))
                .andExpect(content().string(containsString("0")));

        mockMvc.perform(get("/rooms").session(session).param("type", "restricted"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("7")))
                .andExpect(content().string(not(containsString("No Rooms match"))));
    }
}
