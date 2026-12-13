
package org.example.webui.teamproject_backend.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PostRequestDto {
    private String menuType;
    private String category;
    private String title;
    private String summary;
    private String description;
    private LocalDate date;
    private String location;
    private String contact;
    private boolean isRecruiting;
    private String recruitmentUrl;
}
