package com.recruitcrm.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

public record CandidateSkillResponse(
        @Schema(description = "Numeric ID of the candidate-skill assignment.", example = "1042")
        Integer candidateSkillId,
        @Schema(description = "UUID of the assigned skill.", example = "a22c33ad-43b7-4a14-8ba8-42bfa623f8a5")
        UUID skillId,
        @Schema(description = "Unique skill name.", example = "java")
        String skillName,
        @Schema(description = "Human-readable skill name.", example = "Java")
        String displayName,
        @Schema(description = "Years the candidate has used this skill.", example = "3")
        Integer yearsUsed,
        @Schema(description = "Candidate's proficiency level.", example = "ADVANCED")
        String proficiency
) {
}