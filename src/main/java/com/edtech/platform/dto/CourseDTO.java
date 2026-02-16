package com.edtech.platform.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDTO {
    private Long id;
    private String title;
    private String description;
    private String category;
    private Double rating;
    private Integer enrollmentCount;
    private String thumbnailUrl;
    private Boolean isPublished;
}
