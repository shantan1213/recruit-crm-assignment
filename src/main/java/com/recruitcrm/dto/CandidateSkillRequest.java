package com.recruitcrm.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.UUID;

public record CandidateSkillRequest(
        @Schema(description = "UUID of the skill to assign.", example = "a22c33ad-43b7-4a14-8ba8-42bfa623f8a5", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull UUID skillId,
        @Schema(description = "Years the candidate has used this skill; must be zero or greater.", example = "3", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull @PositiveOrZero Integer yearsUsed,
        @Schema(description = "Candidate's proficiency level.", example = "ADVANCED", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank String proficiency
) {
}