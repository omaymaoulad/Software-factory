package edu.campus.booking.user;

import edu.campus.booking.booking.Booking;
import edu.campus.booking.booking.BookingService;
import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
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
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class WelcomePageTests {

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
    private BookingService bookingService;

    @Autowired
    private edu.campus.booking.booking.BookingRepository bookingRepository;

    private User alice;
    private Room hallA;

    @BeforeEach
    void setUp() {
        bookingRepository.deleteAll();
        alice = userRepository.findAll().stream().filter(u -> u.getName().equals("Alice")).findFirst().orElseThrow();
        hallA = roomRepository.findAll().stream().filter(r -> r.getName().equals("Hall A")).findFirst().orElseThrow();
    }

    @Test
    void welcomePageIsPublicAndOffersEveryPredefinedUser() throws Exception {
        mockMvc.perform(get("/welcome"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("<title>Welcome</title>")))
                .andExpect(content().string(containsString("Alice (Student)")))
                .andExpect(content().string(containsString("Bob (Student)")))
                .andExpect(content().string(containsString("Carol (Staff)")))
                .andExpect(content().string(containsString("<select id=\"userId\" name=\"userId\">")))
                .andExpect(content().string(not(containsString("Set Current User"))));
    }

    @Test
    void choosingUserSetsCurrentUserAndRedirectsToRooms() throws Exception {
        MockHttpSession session = new MockHttpSession();
        mockMvc.perform(post("/current-user").session(session).param("userId", alice.getId().toString()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms"));

        assertEquals(alice.getId(), session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));

        mockMvc.perform(get("/rooms").session(session))
                .andExpect(status().isOk());
    }

    @Test
    void roomPagesRedirectToWelcomeWhenNoCurrentUser() throws Exception {
        mockMvc.perform(get("/rooms"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/welcome"));
        mockMvc.perform(get("/rooms/" + hallA.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/welcome"));
        mockMvc.perform(get("/rooms/" + hallA.getId() + "/book"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/welcome"));
    }

    @Test
    void bookingAndCancelPostsRedirectToWelcomeWhenNoCurrentUser() throws Exception {
        mockMvc.perform(post("/bookings")
                        .param("roomId", hallA.getId().toString())
                        .param("date", "2026-03-10")
                        .param("startTime", "10:00")
                        .param("endTime", "11:00"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/welcome"));

        Booking booking = bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
        mockMvc.perform(post("/bookings/" + booking.getId() + "/cancel"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/welcome"));
    }
}
