package org.example.webui.teamproject_backend.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Service.PostService;
import org.example.webui.teamproject_backend.dto.PostRequestDto;
import org.example.webui.teamproject_backend.dto.PostResponseDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    private User currentUser(HttpServletRequest request) {
        return (User) request.getAttribute("currentUser");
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
    public PostResponseDto save(
            @Valid @RequestBody PostRequestDto dto,
            HttpServletRequest request
    ) {
        return postService.save(dto, currentUser(request));
    }

    @PutMapping("/{postId}")
    public PostResponseDto update(
            @PathVariable Long postId,
            @Valid @RequestBody PostRequestDto dto,
            HttpServletRequest request
    ) {
        return postService.update(postId, dto, currentUser(request));
    }

    @DeleteMapping("/{postId}")
    public void delete(
            @PathVariable Long postId,
            HttpServletRequest request
    ) {
        postService.delete(postId, currentUser(request));
    }

    @DeleteMapping("/admin/all")
    public void deleteAll(HttpServletRequest request) {
        postService.deleteAll(currentUser(request));
    }
}