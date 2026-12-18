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
    void validFilterShowsOnlyAvailableRooms() throws Exception {
        bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));

        mockMvc.perform(get("/rooms").session(session)
                        .param("date", "2026-03-10")
                        .param("startTime", "10:00")
                        .param("endTime", "11:00"))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("Hall A"))))
                .andExpect(content().string(containsString("Hall B")))
                .andExpect(content().string(containsString("Lab 1")));
    }

    @Test
    void validFilterWithNoResultShowsNoRoomAvailableMessage() throws Exception {
        Room hallB = roomRepository.findAll().stream().filter(r -> r.getName().equals("Hall B")).findFirst().orElseThrow();
        Room lab1 = roomRepository.findAll().stream().filter(r -> r.getName().equals("Lab 1")).findFirst().orElseThrow();
        User carol = userRepository.findAll().stream().filter(u -> u.getName().equals("Carol")).findFirst().orElseThrow();
        bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
        bookingService.book(alice, hallB, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
        bookingService.book(carol, lab1, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
        for (Room room : roomRepository.findAll()) {
            boolean alreadyBooked = room.getName().equals("Hall A") || room.getName().equals("Hall B") || room.getName().equals("Lab 1");
            if (!alreadyBooked) {
                User owner = room.isRestricted() ? carol : alice;
                bookingService.book(owner, room, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
            }
        }

        mockMvc.perform(get("/rooms").session(session)
                        .param("date", "2026-03-10")
                        .param("startTime", "10:00")
                        .param("endTime", "11:00"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("No room available")))
                .andExpect(content().string(not(containsString("Hall A"))))
                .andExpect(content().string(not(containsString("Hall B"))))
                .andExpect(content().string(not(containsString("Lab 1"))));
    }

    @Test
    void partialFilterAppliesNoFilter() throws Exception {
        bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));

        mockMvc.perform(get("/rooms").session(session)
                        .param("date", "2026-03-10")
                        .param("startTime", "10:00"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hall A")))
                .andExpect(content().string(containsString("Hall B")))
                .andExpect(content().string(containsString("Lab 1")))
                .andExpect(content().string(not(containsString("No room available"))));
    }

    @Test
    void invalidFilterAppliesNoFilter() throws Exception {
        bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));

        mockMvc.perform(get("/rooms").session(session)
                        .param("date", "2026-03-10")
                        .param("startTime", "11:00")
                        .param("endTime", "10:00"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hall A")))
                .andExpect(content().string(containsString("Hall B")))
                .andExpect(content().string(containsString("Lab 1")))
                .andExpect(content().string(not(containsString("No room available"))));
    }
}
