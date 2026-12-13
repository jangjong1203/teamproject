
package org.example.webui.teamproject_backend.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {

    public static final String SUPER_ADMIN = "SUPER_ADMIN";
    public static final String CLUB_ADMIN = "CLUB_ADMIN";
    public static final String USER = "USER";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role = USER;

    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY)
    private Club club;
}
