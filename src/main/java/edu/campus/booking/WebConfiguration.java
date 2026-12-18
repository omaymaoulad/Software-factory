package edu.campus.booking;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfiguration implements WebMvcConfigurer {

    private final CurrentUserRequiredInterceptor currentUserRequiredInterceptor;

    public WebConfiguration(CurrentUserRequiredInterceptor currentUserRequiredInterceptor) {
        this.currentUserRequiredInterceptor = currentUserRequiredInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(currentUserRequiredInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/welcome", "/current-user", "/css/**", "/error");
    }
}
