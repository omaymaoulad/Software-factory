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
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BookingCancellationTests {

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
    private UserRepository userRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingService bookingService;

    private User alice;
    private User bob;
    private Room hallA;

    @BeforeEach
    void setUp() {
        bookingRepository.deleteAll();
        alice = userRepository.findAll().stream().filter(u -> u.getName().equals("Alice")).findFirst().orElseThrow();
        bob = userRepository.findAll().stream().filter(u -> u.getName().equals("Bob")).findFirst().orElseThrow();
        hallA = roomRepository.findAll().stream().filter(r -> r.getName().equals("Hall A")).findFirst().orElseThrow();
    }

    @Test
    void owningUserCanCancelBookingAndSeeConfirmation() throws Exception {
        Booking booking = bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, alice.getId());

        MvcResult result = mockMvc.perform(post("/bookings/" + booking.getId() + "/cancel").session(session))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms/" + hallA.getId()))
                .andExpect(flash().attribute("message", "Booking cancelled"))
                .andReturn();

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session).flashAttrs(result.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Booking cancelled")));

        assertEquals(BookingStatus.CANCELLED, bookingRepository.findById(booking.getId()).orElseThrow().getStatus());
    }

    @Test
    void cancellationRefusedForNonOwnerShowsReasonAndLeavesBookingActive() throws Exception {
        Booking booking = bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, bob.getId());

        MvcResult result = mockMvc.perform(post("/bookings/" + booking.getId() + "/cancel").session(session))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms/" + hallA.getId()))
                .andExpect(flash().attribute("message", "Only the owning User may cancel a Booking"))
                .andReturn();

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session).flashAttrs(result.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Only the owning User may cancel a Booking")));

        assertEquals(BookingStatus.ACTIVE, bookingRepository.findById(booking.getId()).orElseThrow().getStatus());
    }

    @Test
    void cancellationRefusedAfterStartShowsReasonAndLeavesBookingActive() throws Exception {
        Booking booking = bookingService.book(alice, hallA, LocalDate.of(2026, 3, 1), LocalTime.of(10, 0), LocalTime.of(11, 0));
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, alice.getId());

        MvcResult result = mockMvc.perform(post("/bookings/" + booking.getId() + "/cancel").session(session))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms/" + hallA.getId()))
                .andExpect(flash().attribute("message", "A Booking may be cancelled only before its startTime"))
                .andReturn();

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session).flashAttrs(result.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("A Booking may be cancelled only before its startTime")));

        assertEquals(BookingStatus.ACTIVE, bookingRepository.findById(booking.getId()).orElseThrow().getStatus());
    }
}
