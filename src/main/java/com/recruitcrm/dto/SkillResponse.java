package com.recruitcrm.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

public record SkillResponse(
        @Schema(description = "Skill UUID.", example = "a22c33ad-43b7-4a14-8ba8-42bfa623f8a5")
        UUID id,
        @Schema(description = "Unique skill name.", example = "java")
        String name,
        @Schema(description = "Human-readable skill name.", example = "Java")
        String displayName,
        @Schema(description = "Skill category.", example = "Programming")
        String category
) {
}