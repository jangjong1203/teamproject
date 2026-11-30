package org.example.webui.teamproject_backend.dto;

import lombok.Getter;
import lombok.Setter;
import tools.jackson.databind.node.StringNode;

@Getter
@Setter
public class ClubResponseDto {

    private Long clubId;
    private String name;
    private String description;
    private String recruitmentStatus;
    private String posterUrl;
    private Long userId;
}
