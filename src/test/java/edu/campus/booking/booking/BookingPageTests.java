package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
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
class BookingPageTests {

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
    void bookingPageOffersDateChoiceAndShowsAvailabilityListForChosenDate() throws Exception {
        bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(9, 0), LocalTime.of(10, 0));

        mockMvc.perform(get("/rooms/" + hallA.getId() + "/book").session(session).param("date", "2026-03-10"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("name=\"date\"")))
                .andExpect(content().string(containsString("Availability list")))
                .andExpect(content().string(stringContainsInOrder("08:00", "09:00")))
                .andExpect(content().string(stringContainsInOrder("10:00", "18:00")))
                .andExpect(content().string(not(containsString("09:00-10:00"))));
    }

    @Test
    void availabilityListRangePopulatesStartAndEnd() throws Exception {
        bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(9, 0), LocalTime.of(10, 0));

        mockMvc.perform(get("/rooms/" + hallA.getId() + "/book").session(session).param("date", "2026-03-10"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("data-start=\"08:00\"")))
                .andExpect(content().string(containsString("data-end=\"09:00\"")))
                .andExpect(content().string(containsString("data-start=\"10:00\"")))
                .andExpect(content().string(containsString("data-end=\"18:00\"")));
    }

    @Test
    void bookingPageScriptFillsStartAndEndFromAvailabilityRange() throws Exception {
        bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(9, 0), LocalTime.of(10, 0));

        mockMvc.perform(get("/rooms/" + hallA.getId() + "/book").session(session).param("date", "2026-03-10"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(".availability-range")))
                .andExpect(content().string(containsString("getElementById('startTime')")))
                .andExpect(content().string(containsString("getElementById('endTime')")))
                .andExpect(content().string(containsString("button.dataset.start")))
                .andExpect(content().string(containsString("button.dataset.end")));
    }
}
