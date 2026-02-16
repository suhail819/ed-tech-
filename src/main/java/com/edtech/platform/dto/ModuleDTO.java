package com.edtech.platform.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuleDTO {
    private Long id;
    private String title;
    private String description;
    private Integer sequenceNumber;
    private String videoUrl;
    private String audioUrl;
    private String resourceUrl;
    private String content;
    private Integer durationMinutes;
}
