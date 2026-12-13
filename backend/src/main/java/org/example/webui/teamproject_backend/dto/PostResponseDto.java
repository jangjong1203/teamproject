package org.example.webui.teamproject_backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PostResponseDto {
    private Long postId;
    private String menuType;
    private String category;
    private String title;
    private String summary;
    private String description;
    private LocalDate date;
    private String location;
    private String contact;

    @JsonProperty("isRecruiting")
    private boolean isRecruiting;

    private String recruitmentUrl;
    private Long clubId;
    private String clubName;
}