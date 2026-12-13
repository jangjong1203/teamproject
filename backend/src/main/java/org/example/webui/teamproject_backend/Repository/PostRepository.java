package org.example.webui.teamproject_backend.Repository;

import org.example.webui.teamproject_backend.Entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByClubClubId(Long clubId);

    List<Post> findByMenuType(String menuType);

    List<Post> findByCategory(String category);

    List<Post> findByTitleContainingIgnoreCase(String keyword);
}
