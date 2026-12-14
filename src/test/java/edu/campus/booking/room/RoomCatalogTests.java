package edu.campus.booking.room;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.stringContainsInOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RoomCatalogTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void roomListShowsSeededRoomsWithCapacityAndRestrictedStatus() throws Exception {
        mockMvc.perform(get("/rooms"))
                .andExpect(status().isOk())
                .andExpect(content().string(stringContainsInOrder("Hall A", "30", "No")))
                .andExpect(content().string(stringContainsInOrder("Hall B", "20", "No")))
                .andExpect(content().string(stringContainsInOrder("Lab 1", "16", "Yes")));
    }
}
