package edu.campus.booking.user;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class CurrentUserModelAdvice {

    private final UserRepository userRepository;

    public CurrentUserModelAdvice(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @ModelAttribute("currentUserName")
    public String currentUserName(HttpSession session) {
        Object id = session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY);
        if (!(id instanceof Long currentUserId)) {
            return null;
        }
        return userRepository.findById(currentUserId).map(User::getName).orElse(null);
    }

    @ModelAttribute("currentUserId")
    public Long currentUserId(HttpSession session) {
        Object id = session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY);
        return id instanceof Long currentUserId ? currentUserId : null;
    }
}
