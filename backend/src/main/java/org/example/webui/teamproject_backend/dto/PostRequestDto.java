package org.example.webui.teamproject_backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PostRequestDto {

    @NotBlank(message = "메뉴 구분은 필수입니다.")
    private String menuType;

    @NotBlank(message = "카테고리는 필수입니다.")
    private String category;

    @NotBlank(message = "제목은 필수입니다.")
    private String title;

    @NotBlank(message = "한 줄 요약은 필수입니다.")
    private String summary;

    @NotBlank(message = "상세 내용은 필수입니다.")
    private String description;

    private LocalDate date;
    private String location;
    private String contact;

    @JsonProperty("isRecruiting")
    private boolean isRecruiting;

    private String recruitmentUrl;
}