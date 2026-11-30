package org.example.webui.teamproject_backend.Controller;


import org.example.webui.teamproject_backend.Service.ClubService;
import org.example.webui.teamproject_backend.dto.ClubRequestDto;
import org.example.webui.teamproject_backend.dto.ClubResponseDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
@CrossOrigin(origins = "Http://localhost:5173")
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
}

