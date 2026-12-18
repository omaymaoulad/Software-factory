package edu.campus.booking.user;

import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WelcomePageController {

    private final UserRepository userRepository;

    public WelcomePageController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/welcome")
    public String welcome(Model model, HttpSession session) {
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("currentUserId", session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));
        return "welcome";
    }
}
