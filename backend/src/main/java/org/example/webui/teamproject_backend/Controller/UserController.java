package org.example.webui.teamproject_backend.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Service.UserService;
import org.example.webui.teamproject_backend.dto.UserResponseDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    private User currentUser(HttpServletRequest request) {
        return (User) request.getAttribute("currentUser");
    }

    @GetMapping("/me")
    public UserResponseDto findMe(HttpServletRequest request) {
        return userService.findMe(currentUser(request));
    }

    @GetMapping
    public List<UserResponseDto> findAll(HttpServletRequest request) {
        return userService.findAll(currentUser(request));
    }

    @DeleteMapping("/{userId}")
    public void delete(
            @PathVariable Long userId,
            HttpServletRequest request
    ) {
        userService.delete(userId, currentUser(request));
    }
}
