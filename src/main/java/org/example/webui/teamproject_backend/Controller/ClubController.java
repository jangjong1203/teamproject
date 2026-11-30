package org.example.webui.teamproject_backend.Controller;

import org.example.webui.teamproject_backend.Entity.Club;
import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Service.ClubService;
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
    public List<Club>findAll(){
        return clubService.findAll();
    }

    @GetMapping("/{clubId}")
    public Club findById(@PathVariable Long clubId){
        return clubService.findById(clubId)
                .orElseThrow(() -> new RuntimeException("동아리를 찾을 수 없습니다."));
    }

    @PostMapping
    public Club save(@RequestBody Club club){
        return clubService.save(club);
    }

    @DeleteMapping
    public void delete(@PathVariable Long clubId){
        clubService.delete(clubId);
    }
}

