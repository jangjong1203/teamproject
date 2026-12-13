
package org.example.webui.teamproject_backend.Service;

import org.example.webui.teamproject_backend.Entity.Club;
import org.example.webui.teamproject_backend.Entity.Post;
import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Repository.ClubRepository;
import org.example.webui.teamproject_backend.Repository.PostRepository;
import org.example.webui.teamproject_backend.dto.PostRequestDto;
import org.example.webui.teamproject_backend.dto.PostResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final ClubRepository clubRepository;

    public PostService(
            PostRepository postRepository,
            ClubRepository clubRepository
    ) {
        this.postRepository = postRepository;
        this.clubRepository = clubRepository;
    }

    private PostResponseDto convertToDto(Post post) {
        PostResponseDto dto = new PostResponseDto();

        dto.setPostId(post.getPostId());
        dto.setMenuType(post.getMenuType());
        dto.setCategory(post.getCategory());
        dto.setTitle(post.getTitle());
        dto.setSummary(post.getSummary());
        dto.setDescription(post.getDescription());
        dto.setDate(post.getDate());
        dto.setLocation(post.getLocation());
        dto.setContact(post.getContact());
        dto.setRecruiting(post.isRecruiting());
        dto.setRecruitmentUrl(post.getRecruitmentUrl());
        dto.setClubId(post.getClub().getClubId());
        dto.setClubName(post.getClub().getName());

        return dto;
    }

    public List<PostResponseDto> findAll(
            String menuType,
            String category,
            String keyword
    ) {
        return postRepository.findAll()
                .stream()
                .filter(p -> menuType == null || menuType.isBlank()
                        || menuType.equals(p.getMenuType()))
                .filter(p -> category == null || category.isBlank()
                        || category.equals(p.getCategory()))
                .filter(p -> keyword == null || keyword.isBlank()
                        || p.getTitle().toLowerCase()
                        .contains(keyword.toLowerCase())
                        || p.getClub().getName().toLowerCase()
                        .contains(keyword.toLowerCase())
                        || p.getSummary().toLowerCase()
                        .contains(keyword.toLowerCase()))
                .map(this::convertToDto)
                .toList();
    }

    public PostResponseDto findById(Long postId) {
        return convertToDto(getPost(postId));
    }

    @Transactional
    public PostResponseDto save(PostRequestDto dto, User requester) {
        requireClubAdmin(requester);

        Club club = clubRepository.findByUserUserId(requester.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "운영 중인 동아리를 찾을 수 없습니다."
                ));

        Post post = new Post();
        applyDto(post, dto);
        post.setClub(club);

        return convertToDto(postRepository.save(post));
    }

    @Transactional
    public PostResponseDto update(
            Long postId,
            PostRequestDto dto,
            User requester
    ) {
        requireClubAdmin(requester);

        Post post = getPost(postId);

        if (!post.getClub().getUser().getUserId()
                .equals(requester.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "본인 동아리의 게시글만 수정할 수 있습니다."
            );
        }

        applyDto(post, dto);
        return convertToDto(post);
    }

    @Transactional
    public void delete(Long postId, User requester) {
        Post post = getPost(postId);

        if (User.SUPER_ADMIN.equals(requester.getRole())) {
            postRepository.delete(post);
            return;
        }

        requireClubAdmin(requester);

        if (!post.getClub().getUser().getUserId()
                .equals(requester.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "본인 동아리의 게시글만 삭제할 수 있습니다."
            );
        }

        postRepository.delete(post);
    }

    @Transactional
    public void deleteAll(User requester) {
        requireSuperAdmin(requester);
        postRepository.deleteAll();
    }

    private void applyDto(Post post, PostRequestDto dto) {
        if (dto.getTitle() == null || dto.getTitle().isBlank()
                || dto.getSummary() == null || dto.getSummary().isBlank()
                || dto.getDescription() == null || dto.getDescription().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "제목, 한 줄 요약, 상세 내용은 필수입니다."
            );
        }

        post.setMenuType(dto.getMenuType());
        post.setCategory(dto.getCategory());
        post.setTitle(dto.getTitle());
        post.setSummary(dto.getSummary());
        post.setDescription(dto.getDescription());
        post.setDate(dto.getDate());
        post.setLocation(dto.getLocation());
        post.setContact(dto.getContact());
        post.setRecruiting(dto.isRecruiting());
        post.setRecruitmentUrl(dto.getRecruitmentUrl());
    }

    private Post getPost(Long postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "게시글을 찾을 수 없습니다."
                ));
    }

    private void requireClubAdmin(User user) {
        if (!User.CLUB_ADMIN.equals(user.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "동아리 운영자만 이용할 수 있습니다."
            );
        }
    }

    private void requireSuperAdmin(User user) {
        if (!User.SUPER_ADMIN.equals(user.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "최고 관리자 권한이 필요합니다."
            );
        }
    }
}
