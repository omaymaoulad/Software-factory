package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.Role;
import edu.campus.booking.user.User;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

    private static final LocalTime OPENING_START = LocalTime.of(8, 0);
    private static final LocalTime OPENING_END = LocalTime.of(18, 0);

    private final Clock clock;
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingService(Clock clock, BookingRepository bookingRepository, RoomRepository roomRepository) {
        this.clock = clock;
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    @Transactional
    public Booking book(User user, Room room, LocalDate date, LocalTime startTime, LocalTime endTime) {
        Room lockedRoom = roomRepository.findByIdForUpdate(room.getId())
                .orElseThrow(() -> new IllegalArgumentException("Unknown room"));
        validate(user, lockedRoom, date, startTime, endTime);
        if (bookingRepository.existsOverlappingBooking(lockedRoom, date, startTime, endTime)) {
            throw new BookingRefusalException("Room is not available on that slot");
        }
        return bookingRepository.save(new Booking(user, lockedRoom, date, startTime, endTime));
    }

    public void validate(User user, Room room, LocalDate date, LocalTime startTime, LocalTime endTime) {
        if (room.isRestricted() && user.getRole() != Role.STAFF) {
            throw new BookingRefusalException("Only Staff may book a Restricted Room");
        }
        validate(date, startTime, endTime);
    }

    public void validate(LocalDate date, LocalTime startTime, LocalTime endTime) {
        if (date == null || startTime == null || endTime == null) {
            throw new BookingRefusalException("date, startTime, and endTime are required");
        }
        if (!startTime.isBefore(endTime)) {
            throw new BookingRefusalException("startTime must be before endTime");
        }
        LocalDateTime now = LocalDateTime.now(clock);
        if (LocalDateTime.of(date, startTime).isBefore(now)) {
            throw new BookingRefusalException("start must not be in the past");
        }
        if (Duration.between(startTime, endTime).toMinutes() > 240) {
            throw new BookingRefusalException("duration must not exceed 4 hours");
        }
        if (startTime.isBefore(OPENING_START) || endTime.isAfter(OPENING_END)) {
            throw new BookingRefusalException("booking must fall within Opening Hours (08:00-18:00)");
        }
        LocalDate today = now.toLocalDate();
        if (date.isAfter(today.plusDays(14))) {
            throw new BookingRefusalException("date must be within the Advance Window (14 days)");
        }
    }

    public List<AvailabilityRange> availabilityList(Room room, LocalDate date) {
        List<Booking> bookings = bookingRepository.findActiveBookingsForRoomOnDate(room, date).stream()
                .sorted(Comparator.comparing(Booking::getStartTime))
                .toList();
        List<AvailabilityRange> ranges = new ArrayList<>();
        LocalTime cursor = OPENING_START;
        for (Booking booking : bookings) {
            if (booking.getStartTime().isAfter(cursor)) {
                ranges.add(new AvailabilityRange(cursor, booking.getStartTime()));
            }
            if (booking.getEndTime().isAfter(cursor)) {
                cursor = booking.getEndTime();
            }
        }
        if (cursor.isBefore(OPENING_END)) {
            ranges.add(new AvailabilityRange(cursor, OPENING_END));
        }
        return ranges;
    }

    @Transactional
    public void cancel(User currentUser, Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown booking"));
        if (!booking.getUser().getId().equals(currentUser.getId())) {
            throw new BookingRefusalException("Only the owning User may cancel a Booking");
        }
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BookingRefusalException("Booking is already cancelled");
        }
        LocalDateTime now = LocalDateTime.now(clock);
        if (!now.isBefore(LocalDateTime.of(booking.getDate(), booking.getStartTime()))) {
            throw new BookingRefusalException("A Booking may be cancelled only before its startTime");
        }
        booking.cancel();
        bookingRepository.save(booking);
    }

    public Optional<Booking> findById(Long bookingId) {
        return bookingRepository.findById(bookingId);
    }
}
