package org.example.webui.teamproject_backend.Controller;


import org.example.webui.teamproject_backend.Service.ClubService;
import org.example.webui.teamproject_backend.dto.ClubRequestDto;
import org.example.webui.teamproject_backend.dto.ClubResponseDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
@CrossOrigin(origins = "http://localhost:5173")
public class ClubController {

    private final ClubService clubService;

    public ClubController(ClubService clubService){
        this.clubService = clubService;
    }
    @GetMapping
    public List<ClubResponseDto>findAll(){
        return clubService.findAll();
    }

    @GetMapping("/{clubId}")
    public ClubResponseDto findById(@PathVariable Long clubId){
        return clubService.findById(clubId);
    }

    @PostMapping
    public ClubResponseDto save(@RequestBody ClubRequestDto dto){
        return clubService.save(dto);
    }

    @DeleteMapping("/{clubId}")
    public void delete(@PathVariable Long clubId){
        clubService.delete(clubId);
    }

    @PutMapping("/{clubId}")
    public ClubResponseDto update(@PathVariable Long clubId, @RequestBody ClubRequestDto dto) {
        return clubService.update(clubId, dto);
    }

    @GetMapping("/search")
    public List<ClubResponseDto> searchByName(@RequestParam String keyword) {
        return clubService.searchByName(keyword);
    }

    @GetMapping("/status")
    public List<ClubResponseDto> searchByStatus(@RequestParam String status) {
        return clubService.searchByStatus(status);
    }
}

