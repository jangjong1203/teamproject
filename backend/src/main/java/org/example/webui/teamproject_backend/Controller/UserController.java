package org.example.webui.teamproject_backend.Controller;

import org.example.webui.teamproject_backend.Service.UserService;
import org.example.webui.teamproject_backend.dto.UserRequestDto;
import org.example.webui.teamproject_backend.dto.UserResponseDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "Http://localhost:5173")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    @GetMapping
    public List<UserResponseDto>findAll(){
        return userService.findAll();
    }

    @GetMapping("/{userId}")
    public UserResponseDto findById(@PathVariable Long userId){
        return userService.findById(userId);
    }

    @PostMapping
    public UserResponseDto save(@RequestBody UserRequestDto dto){
        return userService.save(dto);
    }

    @DeleteMapping("/{userId}")
    public void delete(@PathVariable Long userId){
        userService.delete(userId);
    }
}
