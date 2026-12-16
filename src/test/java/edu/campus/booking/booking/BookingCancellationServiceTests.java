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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class BookingCancellationServiceTests {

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
    void owningUserCanCancelBookingBeforeStartTime() {
        Booking booking = bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));

        bookingService.cancel(alice, booking.getId());

        Booking cancelled = bookingRepository.findById(booking.getId()).orElseThrow();
        assertEquals(BookingStatus.CANCELLED, cancelled.getStatus());
    }

    @Test
    void nonOwningUserCannotCancelBooking() {
        Booking booking = bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));

        BookingRefusalException refusal = assertThrows(BookingRefusalException.class,
                () -> bookingService.cancel(bob, booking.getId()));

        assertEquals("Only the owning User may cancel a Booking", refusal.getMessage());
        Booking unchanged = bookingRepository.findById(booking.getId()).orElseThrow();
        assertEquals(BookingStatus.ACTIVE, unchanged.getStatus());
    }

    @Test
    void owningUserCannotCancelBookingAtOrAfterStartTime() {
        Booking booking = bookingService.book(alice, hallA, LocalDate.of(2026, 3, 1), LocalTime.of(10, 0), LocalTime.of(11, 0));

        BookingRefusalException refusal = assertThrows(BookingRefusalException.class,
                () -> bookingService.cancel(alice, booking.getId()));

        assertEquals("A Booking may be cancelled only before its startTime", refusal.getMessage());
        Booking unchanged = bookingRepository.findById(booking.getId()).orElseThrow();
        assertEquals(BookingStatus.ACTIVE, unchanged.getStatus());
    }

    @Test
    void cancelledBookingFreesRoomForSameSlot() {
        Booking booking = bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
        bookingService.cancel(alice, booking.getId());

        Booking rebooked = bookingService.book(bob, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));

        assertEquals(BookingStatus.ACTIVE, rebooked.getStatus());
        assertEquals(2, bookingRepository.count());
        assertEquals(BookingStatus.CANCELLED, bookingRepository.findById(booking.getId()).orElseThrow().getStatus());
    }

    @Test
    void cancellingAnAlreadyCancelledBookingIsRefused() {
        Booking booking = bookingService.book(alice, hallA, LocalDate.of(2026, 3, 10), LocalTime.of(10, 0), LocalTime.of(11, 0));
        bookingService.cancel(alice, booking.getId());

        BookingRefusalException refusal = assertThrows(BookingRefusalException.class,
                () -> bookingService.cancel(alice, booking.getId()));

        assertEquals("Booking is already cancelled", refusal.getMessage());
        Booking unchanged = bookingRepository.findById(booking.getId()).orElseThrow();
        assertEquals(BookingStatus.CANCELLED, unchanged.getStatus());
    }
}
