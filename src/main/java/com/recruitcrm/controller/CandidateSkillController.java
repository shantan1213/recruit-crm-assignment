package com.recruitcrm.controller;

import com.recruitcrm.dto.CandidateSkillRequest;
import com.recruitcrm.dto.CandidateSkillResponse;
import com.recruitcrm.service.CandidateSkillService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/candidates/{candidateId}/skills")
@Tag(name = "Candidate Skills", description = "Manage skills assigned to candidates.")
public class CandidateSkillController {

    @Autowired
    private CandidateSkillService candidateSkillService;

    @Operation(summary = "Assign a skill", description = "Assigns an existing skill to a candidate.")
    @ApiResponse(responseCode = "201", description = "Skill assigned")
    @ApiResponse(responseCode = "400", description = "Request validation failed or candidate ID is not a valid UUID")
    @ApiResponse(responseCode = "404", description = "Candidate or skill not found")
    @ApiResponse(responseCode = "409", description = "Skill is already assigned to this candidate")
    @PostMapping
    public ResponseEntity<CandidateSkillResponse> addSkillToCandidate(
            @PathVariable("candidateId") UUID candidateId,
            @Valid @RequestBody CandidateSkillRequest request
    ) {
        CandidateSkillResponse added = candidateSkillService.addSkill(candidateId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(added);
    }

    @Operation(summary = "List candidate skills", description = "Returns the skills assigned to a candidate.")
    @ApiResponse(responseCode = "200", description = "Candidate skills returned")
    @ApiResponse(responseCode = "400", description = "Candidate ID is not a valid UUID")
    @ApiResponse(responseCode = "404", description = "Candidate not found")
    @GetMapping
    public ResponseEntity<List<CandidateSkillResponse>> getCandidateSkills(
            @PathVariable("candidateId") UUID candidateId
    ) {
        List<CandidateSkillResponse> skills = candidateSkillService.getSkillsForCandidate(candidateId);
        return ResponseEntity.ok(skills);
    }

    @Operation(summary = "Remove all candidate skills", description = "Removes every skill assignment for a candidate.")
    @ApiResponse(responseCode = "204", description = "Candidate skill assignments deleted")
    @ApiResponse(responseCode = "400", description = "Candidate ID is not a valid UUID")
    @ApiResponse(responseCode = "404", description = "Candidate not found")
    @DeleteMapping
    public ResponseEntity<Void> deleteCandidateSkills(
            @PathVariable("candidateId") UUID candidateId
    ) {
        candidateSkillService.deleteSkillsForCandidate(candidateId);
        return ResponseEntity.noContent().build();
    }
}