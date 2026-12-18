package edu.campus.booking.room;

import edu.campus.booking.booking.Booking;
import edu.campus.booking.booking.BookingRepository;
import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.UserRepository;
import jakarta.servlet.http.HttpSession;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class RoomController {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final Clock clock;

    public RoomController(RoomRepository roomRepository, UserRepository userRepository,
                          BookingRepository bookingRepository, Clock clock) {
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.clock = clock;
    }

    @GetMapping("/rooms/{id}")
    public String showRoom(@PathVariable("id") Long roomId, Model model, HttpSession session) {
        Room room = roomRepository.findById(roomId).orElseThrow(() -> new IllegalArgumentException("Unknown room"));
        LocalDateTime now = LocalDateTime.now(clock);
        List<Booking> bookings = bookingRepository.findBookingsNotEndedForRoom(room, now.toLocalDate(), now.toLocalTime());
        model.addAttribute("room", room);
        model.addAttribute("bookings", bookings);
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("currentUserId", session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));
        return "room";
    }

    @GetMapping("/rooms")
    public String listRooms(Model model, HttpSession session) {
        model.addAttribute("rooms", roomRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("currentUserId", session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));
        return "rooms";
    }
}
