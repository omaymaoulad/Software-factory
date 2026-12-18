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
class RoomPageTests {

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
    private User bob;
    private MockHttpSession session;

    @BeforeEach
    void setUp() {
        bookingRepository.deleteAll();
        hallA = roomRepository.findAll().stream().filter(r -> r.getName().equals("Hall A")).findFirst().orElseThrow();
        alice = userRepository.findAll().stream().filter(u -> u.getName().equals("Alice")).findFirst().orElseThrow();
        bob = userRepository.findAll().stream().filter(u -> u.getName().equals("Bob")).findFirst().orElseThrow();
        session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, alice.getId());
    }

    @Test
    void roomPageShowsBookingsThatHaveNotEndedSortedWithOnlyOwnerName() throws Exception {
        bookingService.book(bob, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(12, 0), LocalTime.of(13, 0));
        bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(9, 0), LocalTime.of(10, 0));
        bookingRepository.save(new edu.campus.booking.booking.Booking(alice, hallA, LocalDate.of(2026, 3, 1), LocalTime.of(8, 0), LocalTime.of(9, 0))); // ended before now (10:00)

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(stringContainsInOrder("<td>Alice</td>", "<td>Bob</td>")))
                .andExpect(content().string(not(containsString("2026-03-01"))))
                .andExpect(content().string(containsString("2026-03-10")))
                .andExpect(content().string(not(containsString("alice@"))));
    }

    @Test
    void roomPageShowsHourlyGridWithPartlyCoveredHourOccupied() throws Exception {
        bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(9, 30), LocalTime.of(10, 30));

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session).param("date", "2026-03-10"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("08:00-09:00")))
                .andExpect(content().string(containsString("17:00-18:00")))
                .andExpect(content().string(stringContainsInOrder(
                        "08:00-09:00", "free",
                        "09:00-10:00", "occupied",
                        "10:00-11:00", "occupied",
                        "11:00-12:00", "free")));
    }

    @Test
    void cancelledBookingIsNotShownAndDoesNotOccupyHour() throws Exception {
        edu.campus.booking.booking.Booking cancelled = new edu.campus.booking.booking.Booking(alice, hallA,
                LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
        cancelled.cancel();
        bookingRepository.save(cancelled);

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session).param("date", "2026-03-10"))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("<td>Alice</td>"))))
                .andExpect(content().string(stringContainsInOrder("10:00-11:00", "free")));
    }

    @Test
    void hourlyGridMarksPastActiveBookingAsOccupied() throws Exception {
        bookingRepository.save(new edu.campus.booking.booking.Booking(alice, hallA,
                LocalDate.of(2026, 2, 20), LocalTime.of(10, 0), LocalTime.of(11, 0)));

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session).param("date", "2026-02-20"))
                .andExpect(status().isOk())
                .andExpect(content().string(stringContainsInOrder("10:00-11:00", "occupied")));
    }
}
