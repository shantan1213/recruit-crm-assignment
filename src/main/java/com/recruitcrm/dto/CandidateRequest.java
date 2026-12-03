package com.recruitcrm.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CandidateRequest(
        @Schema(description = "Candidate's first name.", example = "Avery", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank String firstName,
        @Schema(description = "Candidate's last name.", example = "Morgan", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank String lastName,
        @Schema(description = "Candidate's contact phone number.", example = "+1-555-0100")
        String phone,
        @Schema(description = "Candidate's email address.", example = "avery.morgan@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Email String email,
        @Schema(description = "Candidate's location as free-text city or region.", example = "Toronto")
        String location,
        @Schema(description = "Years of professional experience; must be zero or greater.", example = "5", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull @PositiveOrZero Integer yoe,
        @Schema(description = "Candidate's current job title.", example = "Senior Recruiter")
        String currentTitle,
        @Schema(description = "Candidate's current employer.", example = "Northstar Talent")
        String currentCompany,
        @Schema(description = "Notice period in days.", example = "30")
        Integer noticePeriod,
        @Schema(description = "Candidate status.", example = "ACTIVE", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank String status
) {
}