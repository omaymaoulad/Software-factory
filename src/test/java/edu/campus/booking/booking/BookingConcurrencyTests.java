package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.User;
import edu.campus.booking.user.UserRepository;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class BookingConcurrencyTests {

    @TestConfiguration
    static class FixedClockConfiguration {
        @Bean
        @Primary
        Clock fixedClock() {
            return Clock.fixed(Instant.parse("2026-03-01T10:00:00Z"), ZoneId.of("UTC"));
        }
    }

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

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
    void simultaneousOverlappingBookingsProduceOneBookingAndOneConflict() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);
        List<String> outcomes = Collections.synchronizedList(new ArrayList<>());

        Future<?> first = executor.submit(() -> attemptBooking(alice, ready, start, outcomes));
        Future<?> second = executor.submit(() -> attemptBooking(bob, ready, start, outcomes));

        assertTrue(ready.await(5, TimeUnit.SECONDS));
        start.countDown();
        first.get(10, TimeUnit.SECONDS);
        second.get(10, TimeUnit.SECONDS);
        executor.shutdown();

        assertEquals(1, bookingRepository.count());
        assertEquals(2, outcomes.size());
        assertTrue(outcomes.contains("confirmed"));
        assertTrue(outcomes.contains("Room is not available on that slot"));
    }

    private void attemptBooking(User user, CountDownLatch ready, CountDownLatch start, List<String> outcomes) {
        try {
            ready.countDown();
            assertTrue(start.await(5, TimeUnit.SECONDS));
            bookingService.book(user, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
            outcomes.add("confirmed");
        } catch (BookingRefusalException refusal) {
            outcomes.add(refusal.getMessage());
        } catch (Exception e) {
            outcomes.add("error:" + e.getClass().getSimpleName());
        }
    }
}
