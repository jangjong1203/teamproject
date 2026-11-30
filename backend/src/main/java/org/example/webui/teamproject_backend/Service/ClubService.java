package org.example.webui.teamproject_backend.Service;

import org.example.webui.teamproject_backend.Entity.Club;
import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Repository.ClubRepository;
import org.example.webui.teamproject_backend.Repository.UserRepository;
import org.example.webui.teamproject_backend.dto.ClubRequestDto;
import org.example.webui.teamproject_backend.dto.ClubResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClubService {
    private final ClubRepository clubRepository;
    private final UserRepository userRepository;

    public ClubService(
            ClubRepository clubRepository,
            UserRepository userRepository
    ){
        this.clubRepository=clubRepository;
        this.userRepository=userRepository;
    }

    private ClubResponseDto convertToDto(Club club){
        ClubResponseDto dto = new ClubResponseDto();

        dto.setClubId(club.getClubId());
        dto.setName(club.getName());
        dto.setDescription(club.getDescription());
        dto.setRecruitmentStatus(club.getRecruitmentStatus());
        dto.setPosterUrl(club.getPosterUrl());
        dto.setUserId(club.getUser().getUserId());

        return dto;
    }
    public List<ClubResponseDto> findAll(){
        return clubRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public ClubResponseDto findById(Long clubId){
        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new RuntimeException("동아리를 찾을 수 없습니다."));
        return convertToDto(club);
    }

    public ClubResponseDto save(ClubRequestDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

        Club club = new Club();

        club.setName(dto.getName());
        club.setDescription(dto.getDescription());
        club.setRecruitmentStatus(dto.getRecruitmentStatus());
        club.setPosterUrl(dto.getPosterUrl());
        club.setUser(user);

        Club saveClub = clubRepository.save((club));

        return convertToDto(saveClub);
    }

    public void delete(Long clubId){
        clubRepository.deleteById(clubId);
    }
}
