package org.example.webui.teamproject_backend.Repository;

import org.example.webui.teamproject_backend.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {


}
