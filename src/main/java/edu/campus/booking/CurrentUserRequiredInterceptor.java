package edu.campus.booking;

import edu.campus.booking.user.CurrentUserController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class CurrentUserRequiredInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        Object currentUserId = session == null ? null : session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY);
        if (currentUserId != null) {
            return true;
        }
        response.sendRedirect(request.getContextPath() + "/welcome");
        return false;
    }
}
