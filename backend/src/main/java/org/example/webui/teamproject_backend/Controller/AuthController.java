package org.example.webui.teamproject_backend.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Repository.UserRepository;
import org.example.webui.teamproject_backend.Service.AuthService;
import org.example.webui.teamproject_backend.dto.LoginRequestDto;
import org.example.webui.teamproject_backend.dto.SignupRequestDto;
import org.example.webui.teamproject_backend.dto.UserResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(
            AuthService authService,
            UserRepository userRepository
    ) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("/signup")
    public UserResponseDto signup(@Valid @RequestBody SignupRequestDto dto) {
        return authService.signup(dto);
    }

    @PostMapping("/login")
    public UserResponseDto login(
            @Valid @RequestBody LoginRequestDto dto,
            HttpServletRequest request
    ) {
        UserResponseDto result = authService.login(dto);

        // 기존 세션이 있다면 폐기
        HttpSession oldSession = request.getSession(false);
        if (oldSession != null) {
            oldSession.invalidate();
        }

        // 새 세션 생성
        HttpSession session = request.getSession(true);
        session.setAttribute("userId", result.getUserId());

        return result;
    }

    @PostMapping("/logout")
    public void logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }
    }

    @GetMapping("/me")
    public UserResponseDto me(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "로그인이 필요합니다."
            );
        }

        Long userId = (Long) session.getAttribute("userId");

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "사용자 정보를 찾을 수 없습니다."
                ));

        return authService.convertToDto(user);
    }
}