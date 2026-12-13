package org.example.webui.teamproject_backend.Service;

import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Repository.UserRepository;
import org.example.webui.teamproject_backend.dto.SignupRequestDto;
import org.example.webui.teamproject_backend.dto.UserResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto signup(SignupRequestDto dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "이미 사용 중인 이메일입니다.");
        }

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(User.USER);

        return convertToDto(userRepository.save(user));
    }

    public User getLoginUser(Principal principal) {
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }

        Optional<User> found = userRepository.findByEmail(principal.getName());
        if (found.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "사용자 정보를 찾을 수 없습니다.");
        }
        return found.get();
    }

    public UserResponseDto findByEmail(String email) {
        Optional<User> found = userRepository.findByEmail(email);
        if (found.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "사용자 정보를 찾을 수 없습니다.");
        }
        return convertToDto(found.get());
    }

    public UserResponseDto convertToDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setUserId(user.getUserId());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());

        if (user.getClub() != null) {
            dto.setClubId(user.getClub().getClubId());
            dto.setClubName(user.getClub().getName());
        }
        return dto;
    }
}