package org.example.webui.teamproject_backend.Controller;

import org.example.webui.teamproject_backend.Service.AuthService;
import org.example.webui.teamproject_backend.Service.UserService;
import org.example.webui.teamproject_backend.dto.UserResponseDto;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final AuthService authService;

    public UserController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @GetMapping("/me")
    public UserResponseDto findMe(Principal principal) {
        return userService.findMe(authService.getLoginUser(principal));
    }

    @GetMapping
    public List<UserResponseDto> findAll(Principal principal) {
        return userService.findAll(authService.getLoginUser(principal));
    }

    @DeleteMapping("/{userId}")
    public void delete(@PathVariable Long userId, Principal principal) {
        userService.delete(userId, authService.getLoginUser(principal));
    }
}