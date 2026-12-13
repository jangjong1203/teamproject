package org.example.webui.teamproject_backend.Controller;

import jakarta.validation.Valid;
import org.example.webui.teamproject_backend.Service.AuthService;
import org.example.webui.teamproject_backend.Service.PostService;
import org.example.webui.teamproject_backend.dto.PostRequestDto;
import org.example.webui.teamproject_backend.dto.PostResponseDto;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;
    private final AuthService authService;

    public PostController(PostService postService, AuthService authService) {
        this.postService = postService;
        this.authService = authService;
    }

    @GetMapping
    public List<PostResponseDto> findAll(
            @RequestParam(required = false) String menuType,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword
    ) {
        return postService.findAll(menuType, category, keyword);
    }

    @GetMapping("/{postId}")
    public PostResponseDto findById(@PathVariable Long postId) {
        return postService.findById(postId);
    }

    @PostMapping
    public PostResponseDto save(@Valid @RequestBody PostRequestDto dto, Principal principal) {
        return postService.save(dto, authService.getLoginUser(principal));
    }

    @PutMapping("/{postId}")
    public PostResponseDto update(@PathVariable Long postId, @Valid @RequestBody PostRequestDto dto, Principal principal) {
        return postService.update(postId, dto, authService.getLoginUser(principal));
    }

    @DeleteMapping("/{postId}")
    public void delete(@PathVariable Long postId, Principal principal) {
        postService.delete(postId, authService.getLoginUser(principal));
    }

    @DeleteMapping("/admin/all")
    public void deleteAll(Principal principal) {
        postService.deleteAll(authService.getLoginUser(principal));
    }
}