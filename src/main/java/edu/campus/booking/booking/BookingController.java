package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.User;
import edu.campus.booking.user.UserRepository;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BookingController {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final BookingService bookingService;

    public BookingController(RoomRepository roomRepository, UserRepository userRepository, BookingService bookingService) {
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.bookingService = bookingService;
    }

    @GetMapping("/rooms/{id}/book")
    public String showBookingForm(@PathVariable("id") Long roomId,
                                  @RequestParam(name = "date", required = false) String date,
                                  Model model, HttpSession session) {
        Room room = roomRepository.findById(roomId).orElseThrow(() -> new IllegalArgumentException("Unknown room"));
        LocalDate selectedDate = parseDate(date);
        List<AvailabilityRange> availabilityList = selectedDate == null
                ? List.of()
                : bookingService.availabilityList(room, selectedDate);
        model.addAttribute("room", room);
        model.addAttribute("date", date == null ? "" : date);
        model.addAttribute("availabilityList", availabilityList);
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("currentUserId", session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));
        return "book";
    }

    @PostMapping("/bookings")
    public String bookRoom(@RequestParam("roomId") Long roomId,
                           @RequestParam("date") String date,
                           @RequestParam("startTime") String startTime,
                           @RequestParam("endTime") String endTime,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        Long currentUserId = (Long) session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY);
        if (currentUserId == null) {
            redirectAttributes.addFlashAttribute("message", "Select a Current User before booking");
            return "redirect:/rooms/" + roomId;
        }
        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown user"));
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown room"));
        LocalDate bookingDate = parseDate(date);
        LocalTime bookingStartTime = parseTime(startTime);
        LocalTime bookingEndTime = parseTime(endTime);
        try {
            bookingService.book(currentUser, room, bookingDate, bookingStartTime, bookingEndTime);
        } catch (BookingRefusalException refusal) {
            redirectAttributes.addFlashAttribute("message", refusal.getMessage());
            return "redirect:/rooms/" + roomId;
        }
        redirectAttributes.addFlashAttribute("message", "Booking confirmed");
        return "redirect:/rooms/" + roomId;
    }

    @PostMapping("/bookings/{id}/cancel")
    public String cancelBooking(@PathVariable("id") Long bookingId,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Booking booking = bookingService.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown booking"));
        Long roomId = booking.getRoom().getId();
        Long currentUserId = (Long) session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY);
        if (currentUserId == null) {
            redirectAttributes.addFlashAttribute("message", "Select a Current User before cancelling");
            return "redirect:/rooms/" + roomId;
        }
        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown user"));
        try {
            bookingService.cancel(currentUser, bookingId);
        } catch (BookingRefusalException refusal) {
            redirectAttributes.addFlashAttribute("message", refusal.getMessage());
            return "redirect:/rooms/" + roomId;
        }
        redirectAttributes.addFlashAttribute("message", "Booking cancelled");
        return "redirect:/rooms/" + roomId;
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
