package org.example.webui.teamproject_backend.Service;

import org.example.webui.teamproject_backend.Entity.Club;
import org.example.webui.teamproject_backend.Repository.ClubRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClubService {
    private final ClubRepository clubRepository;

    public ClubService(ClubRepository clubRepository){
        this.clubRepository=clubRepository;
    }

    public List<Club> findAll(){
        return clubRepository.findAll();
    }

    public Optional<Club> findById(Long clubId){
        return clubRepository.findById(clubId);
    }

    public Club save(Club club){
        return clubRepository.save(club);
    }

    public void delete(Long clubId){
        clubRepository.deleteById(clubId);
    }
}
