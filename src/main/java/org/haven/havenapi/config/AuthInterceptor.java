package org.haven.havenapi.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.haven.havenapi.service.UserService;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Optional;

/** Resolves "Authorization: Bearer <token>" to a user id stored in the request attribute {@link #USER_ID}. */
@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor, WebMvcConfigurer {

    public static final String USER_ID = "authUserId";
    private static final String BEARER = "Bearer ";

    private final UserService userService;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/quotes", "/api/quotes/**");
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // sign-up is the only way to obtain a token
        if ("POST".equals(request.getMethod()) && "/api/users".equals(request.getRequestURI())) {
            return true;
        }
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        Optional<String> userId = header != null && header.startsWith(BEARER)
                ? userService.findIdByToken(header.substring(BEARER.length()))
                : Optional.empty();
        if (userId.isEmpty()) {
            response.setHeader(HttpHeaders.WWW_AUTHENTICATE, "Bearer");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        request.setAttribute(USER_ID, userId.get());
        return true;
    }
}
