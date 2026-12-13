package org.example.webui.teamproject_backend.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Optional;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final UserRepository userRepository;

    public AuthInterceptor(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ) {
        String method = request.getMethod();
        String uri = request.getRequestURI();

        // 브라우저 CORS 사전 요청(OPTIONS)은 인증 없이 통과
        if ("OPTIONS".equalsIgnoreCase(method)) {
            return true;
        }

        // 동아리/게시글 조회(GET)는 비로그인 허용
        boolean isPublicGet = "GET".equalsIgnoreCase(method)
                && (uri.startsWith("/api/clubs") || uri.startsWith("/api/posts"));

        HttpSession session = request.getSession(false);
        User loginUser = null;

        if (session != null && session.getAttribute("userId") != null) {
            Long userId = (Long) session.getAttribute("userId");
            Optional<User> found = userRepository.findById(userId);
            if (found.isPresent()) {
                loginUser = found.get();
                request.setAttribute("currentUser", loginUser);
            }
        }

        if (isPublicGet) {
            return true;
        }

        if (loginUser == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "로그인이 필요합니다."
            );
        }

        return true;
    }
}