package com.recruitcrm.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record SkillRequest(
        @Schema(description = "Unique skill name used for identification.", example = "java", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank String name,
        @Schema(description = "Human-readable skill name.", example = "Java", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank String displayName,
        @Schema(description = "Skill category.", example = "Programming")
        String category
) {
}