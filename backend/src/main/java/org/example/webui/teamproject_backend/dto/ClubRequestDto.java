package org.example.webui.teamproject_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClubRequestDto {

    @NotBlank(message = "동아리 이름은 필수입니다.")
    private String name;

    private String description;
    private String recruitmentStatus;
    private String posterUrl;

    // 최고 관리자가 동아리 운영자를 지정할 때 사용
    private Long userId;
}