package org.example.webui.teamproject_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {
    private Long userId;
    private String email;
    private String role;
    private Long clubId;
    private String clubName;
}
