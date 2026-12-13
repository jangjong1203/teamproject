package org.example.webui.teamproject_backend.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Service.ClubService;
import org.example.webui.teamproject_backend.dto.ClubRequestDto;
import org.example.webui.teamproject_backend.dto.ClubResponseDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {

    private final ClubService clubService;

    public ClubController(ClubService clubService) {
        this.clubService = clubService;
    }

    private User currentUser(HttpServletRequest request) {
        return (User) request.getAttribute("currentUser");
    }

    @GetMapping
    public List<ClubResponseDto> findAll() {
        return clubService.findAll();
    }

    @GetMapping("/{clubId}")
    public ClubResponseDto findById(@PathVariable Long clubId) {
        return clubService.findById(clubId);
    }

    @GetMapping("/search")
    public List<ClubResponseDto> searchByName(
            @RequestParam String keyword
    ) {
        return clubService.searchByName(keyword);
    }

    @GetMapping("/status")
    public List<ClubResponseDto> searchByStatus(
            @RequestParam String status
    ) {
        return clubService.searchByStatus(status);
    }

    @PostMapping
    public ClubResponseDto save(
            @Valid @RequestBody ClubRequestDto dto,
            HttpServletRequest request
    ) {
        return clubService.save(dto, currentUser(request));
    }

    @PutMapping("/{clubId}")
    public ClubResponseDto update(
            @PathVariable Long clubId,
            @Valid @RequestBody ClubRequestDto dto,
            HttpServletRequest request
    ) {
        return clubService.update(clubId, dto, currentUser(request));
    }

    @DeleteMapping("/{clubId}")
    public void delete(
            @PathVariable Long clubId,
            HttpServletRequest request
    ) {
        clubService.delete(clubId, currentUser(request));
    }
}