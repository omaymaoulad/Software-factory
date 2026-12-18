package edu.campus.booking.room;

import edu.campus.booking.user.CurrentUserController;
import edu.campus.booking.user.User;
import edu.campus.booking.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CurrentUserSelectorTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Test
    void userCanChooseCurrentUserFromWelcomePage() throws Exception {
        User alice = userRepository.findAll().stream().filter(u -> u.getName().equals("Alice")).findFirst().orElseThrow();
        User bob = userRepository.findAll().stream().filter(u -> u.getName().equals("Bob")).findFirst().orElseThrow();

        mockMvc.perform(get("/welcome"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("action=\"/current-user\"")))
                .andExpect(content().string(containsString("Alice (Student)")))
                .andExpect(content().string(containsString("Bob (Student)")));

        MockHttpSession session = new MockHttpSession();
        mockMvc.perform(post("/current-user").session(session).param("userId", alice.getId().toString()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms"));
        assertEquals(alice.getId(), session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));

        mockMvc.perform(post("/current-user").session(session).param("userId", bob.getId().toString()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/rooms"));
        assertEquals(bob.getId(), session.getAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY));
    }
}
