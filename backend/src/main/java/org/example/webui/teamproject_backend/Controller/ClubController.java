package org.example.webui.teamproject_backend.Controller;

import jakarta.validation.Valid;
import org.example.webui.teamproject_backend.Service.AuthService;
import org.example.webui.teamproject_backend.Service.ClubService;
import org.example.webui.teamproject_backend.dto.ClubRequestDto;
import org.example.webui.teamproject_backend.dto.ClubResponseDto;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {

    private final ClubService clubService;
    private final AuthService authService;

    public ClubController(ClubService clubService, AuthService authService) {
        this.clubService = clubService;
        this.authService = authService;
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
    public List<ClubResponseDto> searchByName(@RequestParam String keyword) {
        return clubService.searchByName(keyword);
    }

    @GetMapping("/status")
    public List<ClubResponseDto> searchByStatus(@RequestParam String status) {
        return clubService.searchByStatus(status);
    }

    @PostMapping
    public ClubResponseDto save(@Valid @RequestBody ClubRequestDto dto, Principal principal) {
        return clubService.save(dto, authService.getLoginUser(principal));
    }

    @PutMapping("/{clubId}")
    public ClubResponseDto update(@PathVariable Long clubId, @Valid @RequestBody ClubRequestDto dto, Principal principal) {
        return clubService.update(clubId, dto, authService.getLoginUser(principal));
    }

    @DeleteMapping("/{clubId}")
    public void delete(@PathVariable Long clubId, Principal principal) {
        clubService.delete(clubId, authService.getLoginUser(principal));
    }

    @PostMapping(
            value = "/{clubId}/poster",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ClubResponseDto uploadPoster(
            @PathVariable Long clubId,
            @RequestParam("file") MultipartFile file,
            Principal principal
    ) {
        return clubService.updatePoster(
                clubId,
                file,
                authService.getLoginUser(principal)
        );
    }
}