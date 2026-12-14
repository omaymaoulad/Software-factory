package edu.campus.booking.room;

import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RoomController {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public RoomController(RoomRepository roomRepository, UserRepository userRepository) {
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/rooms")
    public String listRooms(Model model, HttpSession session) {
        model.addAttribute("rooms", roomRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("currentUserId", session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));
        return "rooms";
    }
}
