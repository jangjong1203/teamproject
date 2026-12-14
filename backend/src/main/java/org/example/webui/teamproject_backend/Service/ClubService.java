
package org.example.webui.teamproject_backend.Service;

import org.example.webui.teamproject_backend.Entity.Club;
import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Repository.ClubRepository;
import org.example.webui.teamproject_backend.Repository.UserRepository;
import org.example.webui.teamproject_backend.dto.ClubRequestDto;
import org.example.webui.teamproject_backend.dto.ClubResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ClubService {

    private final ClubRepository clubRepository;
    private final UserRepository userRepository;
    private final FileUploadService fileUploadService;

    public ClubService(
            ClubRepository clubRepository,
            UserRepository userRepository,
            FileUploadService fileUploadService
    ) {
        this.clubRepository = clubRepository;
        this.userRepository = userRepository;
        this.fileUploadService = fileUploadService;
    }

    private ClubResponseDto convertToDto(Club club) {
        ClubResponseDto dto = new ClubResponseDto();

        dto.setClubId(club.getClubId());
        dto.setName(club.getName());
        dto.setDescription(club.getDescription());
        dto.setRecruitmentStatus(club.getRecruitmentStatus());
        dto.setPosterUrl(club.getPosterUrl());
        dto.setUserId(club.getUser().getUserId());
        dto.setManagerEmail(club.getUser().getEmail());

        return dto;
    }

    public List<ClubResponseDto> findAll() {
        return clubRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public ClubResponseDto findById(Long clubId) {
        Club club = getClub(clubId);
        return convertToDto(club);
    }

    // 최고 관리자가 동아리와 운영자를 최초 등록
    @Transactional
    public ClubResponseDto save(ClubRequestDto dto, User requester) {
        requireSuperAdmin(requester);

        if (dto.getUserId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "운영자 계정이 필요합니다."
            );
        }

        User manager = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "운영자 계정을 찾을 수 없습니다."
                ));

        if (User.SUPER_ADMIN.equals(manager.getRole())
                || User.CLUB_ADMIN.equals(manager.getRole())
                || manager.getClub() != null
                || clubRepository.existsByUserUserId(manager.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "이미 동아리를 관리 중이거나 운영자로 지정할 수 없는 계정입니다."
            );
        }

        Club club = new Club();
        club.setName(dto.getName());
        club.setDescription(dto.getDescription());
        club.setRecruitmentStatus(dto.getRecruitmentStatus());
        club.setPosterUrl(dto.getPosterUrl());
        club.setUser(manager);
        manager.setClub(club);
        manager.setRole(User.CLUB_ADMIN);

        return convertToDto(clubRepository.save(club));
    }

    // 동아리 운영자는 자기 동아리만 수정
    @Transactional
    public ClubResponseDto update(
            Long clubId,
            ClubRequestDto dto,
            User requester
    ) {
        if (!User.CLUB_ADMIN.equals(requester.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "동아리 운영자만 동아리 정보를 수정할 수 있습니다."
            );
        }

        Club club = getClub(clubId);

        if (!club.getUser().getUserId().equals(requester.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "본인 동아리만 수정할 수 있습니다."
            );
        }

        club.setName(dto.getName());
        club.setDescription(dto.getDescription());
        club.setRecruitmentStatus(dto.getRecruitmentStatus());
        club.setPosterUrl(dto.getPosterUrl());

        return convertToDto(club);
    }

    // 최고 관리자만 동아리 삭제 가능
    @Transactional
    public void delete(Long clubId, User requester) {
        requireSuperAdmin(requester);

        Club club = getClub(clubId);
        User manager = club.getUser();

        manager.setClub(null);
        manager.setRole(User.USER);

        clubRepository.delete(club);
    }

    public List<ClubResponseDto> searchByName(String keyword) {
        return clubRepository.findByNameContaining(keyword)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public List<ClubResponseDto> searchByStatus(String status) {
        return clubRepository.findByRecruitmentStatus(status)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    private Club getClub(Long clubId) {
        return clubRepository.findById(clubId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "동아리를 찾을 수 없습니다."
                ));
    }

    private void requireSuperAdmin(User user) {
        if (!User.SUPER_ADMIN.equals(user.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "최고 관리자 권한이 필요합니다."
            );
        }
    }

    // 동아리 운영자는 본인 동아리의 포스터만 업로드 가능
    @Transactional
    public ClubResponseDto updatePoster(
            Long clubId,
            MultipartFile file,
            User requester
    ) {
        if (!User.CLUB_ADMIN.equals(requester.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "동아리 운영자만 포스터를 업로드할 수 있습니다."
            );
        }

        Club club = getClub(clubId);

        if (!club.getUser().getUserId().equals(requester.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "본인 동아리의 포스터만 변경할 수 있습니다."
            );
        }

        String posterUrl = fileUploadService.savePoster(file);

        club.setPosterUrl(posterUrl);

        return convertToDto(club);
    }
}
