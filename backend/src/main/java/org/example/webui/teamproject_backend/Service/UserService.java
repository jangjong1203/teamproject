
package org.example.webui.teamproject_backend.Service;

import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Repository.ClubRepository;
import org.example.webui.teamproject_backend.Repository.UserRepository;
import org.example.webui.teamproject_backend.dto.UserResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ClubRepository clubRepository;
    private final AuthService authService;

    public UserService(
            UserRepository userRepository,
            ClubRepository clubRepository,
            AuthService authService
    ) {
        this.userRepository = userRepository;
        this.clubRepository = clubRepository;
        this.authService = authService;
    }

    public UserResponseDto findMe(User user) {
        return authService.convertToDto(user);
    }

    public List<UserResponseDto> findAll(User requester) {
        requireSuperAdmin(requester);

        return userRepository.findAll()
                .stream()
                .map(authService::convertToDto)
                .toList();
    }

    @Transactional
    public void delete(Long userId, User requester) {
        requireSuperAdmin(requester);

        User target = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."
                ));

        if (User.SUPER_ADMIN.equals(target.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "최고 관리자 계정은 이 API로 삭제할 수 없습니다."
            );
        }

        if (clubRepository.existsByUserUserId(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "동아리 운영자 계정은 동아리 운영자 변경 후 삭제해 주세요."
            );
        }

        userRepository.delete(target);
    }

    private void requireSuperAdmin(User user) {
        if (!User.SUPER_ADMIN.equals(user.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "최고 관리자 권한이 필요합니다."
            );
        }
    }
}
