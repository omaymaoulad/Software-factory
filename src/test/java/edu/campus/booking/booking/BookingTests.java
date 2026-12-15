package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.User;
import edu.campus.booking.user.UserRepository;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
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
class BookingTests {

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

    @Test
    void currentUserCanBookAnAvailableRoomAndReceiveConfirmation() throws Exception {
        bookingRepository.deleteAll();
        User alice = userRepository.findAll().stream()
                .filter(u -> u.getName().equals("Alice"))
                .findFirst()
                .orElseThrow();
        Room hallA = roomRepository.findAll().stream()
                .filter(r -> r.getName().equals("Hall A"))
                .findFirst()
                .orElseThrow();

        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, alice.getId());

        MvcResult postResult = mockMvc.perform(post("/bookings").session(session)
                        .param("roomId", hallA.getId().toString())
                        .param("date", "2026-03-10")
                        .param("startTime", "10:00")
                        .param("endTime", "11:00"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms/" + hallA.getId()))
                .andExpect(flash().attribute("message", "Booking confirmed"))
                .andReturn();

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session)
                        .flashAttrs(postResult.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Booking confirmed")))
                .andExpect(content().string(containsString("Hall A")));

        assertEquals(1, bookingRepository.count());
        Booking booking = bookingRepository.findAll().get(0);
        assertEquals(alice.getId(), booking.getUser().getId());
        assertEquals(hallA.getId(), booking.getRoom().getId());
        assertEquals("2026-03-10", booking.getDate().toString());
        assertEquals("10:00", booking.getStartTime().toString());
        assertEquals("11:00", booking.getEndTime().toString());
    }

    @Test
    void bookingRequiresCurrentUserAndShowsMessageWhenMissing() throws Exception {
        bookingRepository.deleteAll();
        Room hallA = roomRepository.findAll().stream()
                .filter(r -> r.getName().equals("Hall A"))
                .findFirst()
                .orElseThrow();

        MvcResult result = mockMvc.perform(post("/bookings")
                        .param("roomId", hallA.getId().toString())
                        .param("date", "2026-12-20")
                        .param("startTime", "10:00")
                        .param("endTime", "11:00"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms/" + hallA.getId()))
                .andExpect(flash().attribute("message", "Select a Current User before booking"))
                .andReturn();

        mockMvc.perform(get("/rooms/" + hallA.getId()).flashAttrs(result.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Select a Current User before booking")));

        assertEquals(0, bookingRepository.count());
    }

    @Test
    void refusesInvalidBookingAndShowsReasonWithoutCreatingBooking() throws Exception {
        bookingRepository.deleteAll();
        User alice = userRepository.findAll().stream()
                .filter(u -> u.getName().equals("Alice"))
                .findFirst()
                .orElseThrow();
        Room hallA = roomRepository.findAll().stream()
                .filter(r -> r.getName().equals("Hall A"))
                .findFirst()
                .orElseThrow();

        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, alice.getId());

        MvcResult result = mockMvc.perform(post("/bookings").session(session)
                        .param("roomId", hallA.getId().toString())
                        .param("date", "2026-03-10")
                        .param("startTime", "11:00")
                        .param("endTime", "10:00"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms/" + hallA.getId()))
                .andExpect(flash().attribute("message", "startTime must be before endTime"))
                .andReturn();

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session)
                        .flashAttrs(result.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("startTime must be before endTime")));

        assertEquals(0, bookingRepository.count());
    }

    @Test
    void refusesBookingWithMissingFieldAndShowsReasonWithoutCreatingBooking() throws Exception {
        bookingRepository.deleteAll();
        User alice = userRepository.findAll().stream()
                .filter(u -> u.getName().equals("Alice"))
                .findFirst()
                .orElseThrow();
        Room hallA = roomRepository.findAll().stream()
                .filter(r -> r.getName().equals("Hall A"))
                .findFirst()
                .orElseThrow();

        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, alice.getId());

        MvcResult result = mockMvc.perform(post("/bookings").session(session)
                        .param("roomId", hallA.getId().toString())
                        .param("date", "")
                        .param("startTime", "10:00")
                        .param("endTime", "11:00"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms/" + hallA.getId()))
                .andExpect(flash().attribute("message", "date, startTime, and endTime are required"))
                .andReturn();

        mockMvc.perform(get("/rooms/" + hallA.getId()).session(session)
                        .flashAttrs(result.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("date, startTime, and endTime are required")));

        assertEquals(0, bookingRepository.count());
    }

    @Test
    void refusesStudentBookingRestrictedRoomAndShowsReason() throws Exception {
        bookingRepository.deleteAll();
        User alice = userRepository.findAll().stream()
                .filter(u -> u.getName().equals("Alice"))
                .findFirst()
                .orElseThrow();
        Room lab1 = roomRepository.findAll().stream()
                .filter(r -> r.getName().equals("Lab 1"))
                .findFirst()
                .orElseThrow();

        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, alice.getId());

        MvcResult result = mockMvc.perform(post("/bookings").session(session)
                        .param("roomId", lab1.getId().toString())
                        .param("date", "2026-03-10")
                        .param("startTime", "10:00")
                        .param("endTime", "11:00"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms/" + lab1.getId()))
                .andExpect(flash().attribute("message", "Only Staff may book a Restricted Room"))
                .andReturn();

        mockMvc.perform(get("/rooms/" + lab1.getId()).session(session)
                        .flashAttrs(result.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Only Staff may book a Restricted Room")));

        assertEquals(0, bookingRepository.count());
    }

    @Test
    void staffUserCanBookRestrictedRoomAndReceiveConfirmation() throws Exception {
        bookingRepository.deleteAll();
        User carol = userRepository.findAll().stream()
                .filter(u -> u.getName().equals("Carol"))
                .findFirst()
                .orElseThrow();
        Room lab1 = roomRepository.findAll().stream()
                .filter(r -> r.getName().equals("Lab 1"))
                .findFirst()
                .orElseThrow();

        MockHttpSession session = new MockHttpSession();
        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY, carol.getId());

        MvcResult postResult = mockMvc.perform(post("/bookings").session(session)
                        .param("roomId", lab1.getId().toString())
                        .param("date", "2026-03-10")
                        .param("startTime", "10:00")
                        .param("endTime", "11:00"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms/" + lab1.getId()))
                .andExpect(flash().attribute("message", "Booking confirmed"))
                .andReturn();

        mockMvc.perform(get("/rooms/" + lab1.getId()).session(session)
                        .flashAttrs(postResult.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Booking confirmed")));

        assertEquals(1, bookingRepository.count());
        Booking booking = bookingRepository.findAll().get(0);
        assertEquals(carol.getId(), booking.getUser().getId());
        assertEquals(lab1.getId(), booking.getRoom().getId());
    }
}
