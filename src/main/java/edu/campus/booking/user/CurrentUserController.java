package edu.campus.booking.user;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CurrentUserController {

    public static final String CURRENT_USER_ID_SESSION_KEY = "currentUserId";

    private final UserRepository userRepository;

    public CurrentUserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/current-user")
    public String selectCurrentUser(@RequestParam("userId") Long userId, HttpSession session) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown user"));
        session.setAttribute(CURRENT_USER_ID_SESSION_KEY, user.getId());
        return "redirect:/rooms";
    }
}
