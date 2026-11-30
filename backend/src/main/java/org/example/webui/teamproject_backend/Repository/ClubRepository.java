package org.example.webui.teamproject_backend.Repository;

import org.example.webui.teamproject_backend.Entity.Club;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClubRepository extends JpaRepository<Club, Long> {

    List<Club> findByNameContaining(String keyword);
    List<Club> findByRecruitmentStatus(String recruitmentStatus);
}
