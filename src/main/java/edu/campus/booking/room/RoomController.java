package edu.campus.booking.room;

import edu.campus.booking.booking.Booking;
import edu.campus.booking.booking.BookingRefusalException;
import edu.campus.booking.booking.BookingRepository;
import edu.campus.booking.booking.BookingService;
import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.UserRepository;
import jakarta.servlet.http.HttpSession;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RoomController {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final BookingService bookingService;
    private final Clock clock;

    public RoomController(RoomRepository roomRepository, UserRepository userRepository,
                          BookingRepository bookingRepository, BookingService bookingService, Clock clock) {
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.bookingService = bookingService;
        this.clock = clock;
    }

    @GetMapping("/rooms/{id}")
    public String showRoom(@PathVariable("id") Long roomId,
                           @RequestParam(name = "date", required = false) String date,
                           Model model, HttpSession session) {
        Room room = roomRepository.findById(roomId).orElseThrow(() -> new IllegalArgumentException("Unknown room"));
        LocalDateTime now = LocalDateTime.now(clock);
        List<Booking> bookings = bookingRepository.findBookingsNotEndedForRoom(room, now.toLocalDate(), now.toLocalTime());
        LocalDate selectedDate = parseDate(date);
        List<HourSlot> hourSlots = buildHourSlots(selectedDate == null ? List.of() : bookingRepository.findActiveBookingsForRoomOnDate(room, selectedDate), selectedDate);
        model.addAttribute("room", room);
        model.addAttribute("bookings", bookings);
        model.addAttribute("date", date == null ? "" : date);
        model.addAttribute("hourSlots", hourSlots);
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("currentUserId", session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));
        return "room";
    }

    @GetMapping("/rooms")
    public String listRooms(@RequestParam(name = "date", required = false) String date,
                            @RequestParam(name = "startTime", required = false) String startTime,
                            @RequestParam(name = "endTime", required = false) String endTime,
                            Model model, HttpSession session) {
        List<Room> rooms = roomRepository.findAll();
        boolean filterApplied = false;
        LocalDate parsedDate = parseDate(date);
        LocalTime parsedStartTime = parseTime(startTime);
        LocalTime parsedEndTime = parseTime(endTime);
        if (parsedDate != null && parsedStartTime != null && parsedEndTime != null) {
            try {
                bookingService.validate(parsedDate, parsedStartTime, parsedEndTime);
                rooms = rooms.stream()
                        .filter(room -> !bookingRepository.existsOverlappingBooking(room, parsedDate, parsedStartTime, parsedEndTime))
                        .toList();
                filterApplied = true;
            } catch (BookingRefusalException ignored) {
                // partial/invalid filter applies no filter
            }
        }
        model.addAttribute("rooms", rooms);
        model.addAttribute("filterApplied", filterApplied);
        model.addAttribute("noRoomAvailable", filterApplied && rooms.isEmpty());
        model.addAttribute("date", date == null ? "" : date);
        model.addAttribute("startTime", startTime == null ? "" : startTime);
        model.addAttribute("endTime", endTime == null ? "" : endTime);
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("currentUserId", session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));
        return "rooms";
    }

    private LocalDate parseDate(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(value);
        } catch (Exception e) {
            return null;
        }
    }

    private LocalTime parseTime(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return LocalTime.parse(value);
        } catch (Exception e) {
            return null;
        }
    }

    private List<HourSlot> buildHourSlots(List<Booking> bookings, LocalDate selectedDate) {
        List<HourSlot> hourSlots = new ArrayList<>();
        if (selectedDate == null) {
            return hourSlots;
        }
        for (int hour = 8; hour < 18; hour++) {
            LocalTime slotStart = LocalTime.of(hour, 0);
            LocalTime slotEnd = LocalTime.of(hour + 1, 0);
            boolean occupied = bookings.stream()
                    .filter(booking -> booking.getDate().equals(selectedDate))
                    .anyMatch(booking -> booking.getStartTime().isBefore(slotEnd) && slotStart.isBefore(booking.getEndTime()));
            hourSlots.add(new HourSlot(slotStart, slotEnd, occupied));
        }
        return hourSlots;
    }

    public static class HourSlot {
        private final LocalTime startTime;
        private final LocalTime endTime;
        private final boolean occupied;

        public HourSlot(LocalTime startTime, LocalTime endTime, boolean occupied) {
            this.startTime = startTime;
            this.endTime = endTime;
            this.occupied = occupied;
        }

        public LocalTime getStartTime() {
            return startTime;
        }

        public LocalTime getEndTime() {
            return endTime;
        }

        public boolean isOccupied() {
            return occupied;
        }

        public String getLabel() {
            return startTime + "-" + endTime;
        }
    }
}
