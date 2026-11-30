package org.example.webui.teamproject_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClubRequestDto {
    private String name;
    private String description;
    private String recruitmentStatus;
    private String posterUrl;
    private Long userId;
}
