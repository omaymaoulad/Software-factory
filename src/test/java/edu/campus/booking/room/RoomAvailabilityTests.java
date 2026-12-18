package edu.campus.booking.room;

import edu.campus.booking.booking.BookingRepository;
import edu.campus.booking.booking.BookingService;
import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.User;
import edu.campus.booking.user.UserRepository;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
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
class RoomAvailabilityTests {

    @TestConfiguration
    static class FixedClockConfiguration {
        @Bean
        @Primary
        Clock fixedClock() {
            return Clock.fixed(Instant.parse("2026-03-01T10:00:00Z"), ZoneId.of("UTC"));
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

    private Room hallA;
    private User alice;
    private MockHttpSession session;

    @BeforeEach
    void setUp() {
        bookingRepository.deleteAll();
        hallA = roomRepository.findAll().stream().filter(r -> r.getName().equals("Hall A")).findFirst().orElseThrow();
        alice = userRepository.findAll().stream().filter(u -> u.getName().equals("Alice")).findFirst().orElseThrow();
        session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, alice.getId());
    }

    @Test
    void noFilterShowsEveryRoom() throws Exception {
        mockMvc.perform(get("/rooms").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(stringContainsInOrder("Hall A", "Hall B", "Lab 1")));
    }

    @Test
    void roomsPageHasNoDateStartEndFilterOrNoRoomAvailableMessage() throws Exception {
        mockMvc.perform(get("/rooms").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("name=\"date\""))))
                .andExpect(content().string(not(containsString("name=\"startTime\""))))
                .andExpect(content().string(not(containsString("name=\"endTime\""))))
                .andExpect(content().string(not(containsString("No room available"))));
    }
}
