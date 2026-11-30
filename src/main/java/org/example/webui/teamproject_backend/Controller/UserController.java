package org.example.webui.teamproject_backend.Controller;

import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Service.UserService;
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
    public List<User>findAll(){
        return userService.findAll();
    }

    @GetMapping("/{userId}")
    public User findById(@PathVariable Long userId){
        return userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
    }

    @PostMapping
    public User save(@RequestBody User user){
        return userService.save(user);
    }

    @DeleteMapping
    public void delete(@PathVariable Long userId){
        userService.delete(userId);
    }
}
