package edu.campus.booking.room;

import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.stringContainsInOrder;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RoomCatalogTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Test
    void roomListShowsSeededRoomsWithCapacityAndRestrictedStatus() throws Exception {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY,
                userRepository.findAll().getFirst().getId());

        mockMvc.perform(get("/rooms").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(stringContainsInOrder("Hall A", "30", "No")))
                .andExpect(content().string(stringContainsInOrder("Hall B", "20", "No")))
                .andExpect(content().string(stringContainsInOrder("Lab 1", "16", "Yes")));

        assertEquals(20, roomRepository.count());
        assertEquals(7, roomRepository.findAll().stream().filter(Room::isRestricted).count());
        assertEquals(13, roomRepository.findAll().stream().filter(r -> !r.isRestricted()).count());
    }
}
