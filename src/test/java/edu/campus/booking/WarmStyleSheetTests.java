package edu.campus.booking;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class WarmStyleSheetTests {

    private static final Pattern HEX_COLOUR = Pattern.compile("#([0-9a-fA-F]{6}|[0-9a-fA-F]{3})\\b");
    private static final Pattern NAMED_BLUE = Pattern.compile(
            "(?i)\\b(blue|navy|azure|teal|cyan|aqua|indigo|slateblue|steelblue|royalblue|dodgerblue|"
                    + "cornflowerblue|darkblue|lightblue|aliceblue|cadetblue|skyblue|turquoise)\\b");

    @Autowired
    private MockMvc mockMvc;

    @Test
    void styleSheetIsServedWithWarmPaletteAndNoBlue() throws Exception {
        String css = mockMvc.perform(get("/css/style.css"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString()
                .toLowerCase(Locale.ROOT);

        for (String warmColour : new String[]{"#f5ede0", "#fffaf2", "#4a3426", "#b07d4f"}) {
            assertThat(css, containsString(warmColour));
        }
        assertFalse(containsBlue(css), "local stylesheet contains a blue colour");
    }

    @Test
    void styleSheetUsesNoExternalResources() throws Exception {
        String css = mockMvc.perform(get("/css/style.css"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString()
                .toLowerCase(Locale.ROOT);

        assertFalse(css.contains("@import"), "local stylesheet imports another stylesheet");
        assertFalse(css.contains("http://") || css.contains("https://"),
                "local stylesheet references an external URL");
    }

    private static boolean containsBlue(String css) {
        if (NAMED_BLUE.matcher(css).find()) {
            return true;
        }
        Matcher colours = HEX_COLOUR.matcher(css);
        while (colours.find()) {
            String hex = colours.group(1);
            if (hex.length() == 3) {
                hex = "" + hex.charAt(0) + hex.charAt(0) + hex.charAt(1) + hex.charAt(1)
                        + hex.charAt(2) + hex.charAt(2);
            }
            int red = Integer.parseInt(hex.substring(0, 2), 16);
            int green = Integer.parseInt(hex.substring(2, 4), 16);
            int blue = Integer.parseInt(hex.substring(4, 6), 16);
            if (blue >= red && blue >= green && blue - Math.min(red, green) >= 5) {
                return true;
            }
        }
        return false;
    }
}
