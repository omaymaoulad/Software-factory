package edu.campus.booking.room;

import edu.campus.booking.booking.Booking;
import edu.campus.booking.booking.BookingRepository;
import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.UserRepository;
import jakarta.servlet.http.HttpSession;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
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
    public String listRooms(@RequestParam(name = "type", required = false, defaultValue = "all") String type,
                            @RequestParam(name = "name", required = false, defaultValue = "") String name,
                            @RequestParam(name = "sort", required = false, defaultValue = "name") String sort,
                            Model model, HttpSession session) {
        String selectedType = normalizeType(type);
        String selectedSort = normalizeSort(sort);
        String selectedName = name == null ? "" : name;

        List<Room> rooms = roomRepository.findAll().stream()
                .filter(room -> matchesType(room, selectedType))
                .filter(room -> matchesName(room, selectedName))
                .sorted(comparatorFor(selectedSort))
                .toList();

        model.addAttribute("rooms", rooms);
        model.addAttribute("roomCount", rooms.size());
        model.addAttribute("selectedType", selectedType);
        model.addAttribute("selectedName", selectedName);
        model.addAttribute("selectedSort", selectedSort);
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("currentUserId", session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));
        return "rooms";
    }

    private String normalizeType(String type) {
        if (type == null) {
            return "all";
        }
        String normalized = type.toLowerCase(Locale.ROOT);
        if ("normal".equals(normalized) || "restricted".equals(normalized) || "all".equals(normalized)) {
            return normalized;
        }
        return "all";
    }

    private String normalizeSort(String sort) {
        if ("capacity".equalsIgnoreCase(sort)) {
            return "capacity";
        }
        return "name";
    }

    private boolean matchesType(Room room, String selectedType) {
        if ("restricted".equals(selectedType)) {
            return room.isRestricted();
        }
        if ("normal".equals(selectedType)) {
            return !room.isRestricted();
        }
        return true;
    }

    private boolean matchesName(Room room, String selectedName) {
        String query = selectedName.trim().toLowerCase(Locale.ROOT);
        if (query.isEmpty()) {
            return true;
        }
        return room.getName().toLowerCase(Locale.ROOT).contains(query);
    }

    private Comparator<Room> comparatorFor(String selectedSort) {
        if ("capacity".equals(selectedSort)) {
            return Comparator.comparingInt(Room::getCapacity)
                    .thenComparing(Room::getName, String.CASE_INSENSITIVE_ORDER)
                    .thenComparing(Room::getId);
        }
        return Comparator.comparing(Room::getName, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Room::getId);
    }
}
