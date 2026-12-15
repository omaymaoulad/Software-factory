package edu.campus.booking.room;

import edu.campus.booking.booking.BookingRefusalException;
import edu.campus.booking.booking.BookingRepository;
import edu.campus.booking.booking.BookingService;
import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.UserRepository;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RoomController {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final BookingService bookingService;

    public RoomController(RoomRepository roomRepository, UserRepository userRepository,
                          BookingRepository bookingRepository, BookingService bookingService) {
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.bookingService = bookingService;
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
}
