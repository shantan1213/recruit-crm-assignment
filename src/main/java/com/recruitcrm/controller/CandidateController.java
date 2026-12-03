package com.recruitcrm.controller;

import com.recruitcrm.dto.CandidateRequest;
import com.recruitcrm.entity.Candidate;
import com.recruitcrm.service.CandidateService;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/candidates")
@Tag(name = "Candidates", description = "Manage candidate profiles.")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @Operation(summary = "Create a candidate", description = "Creates a candidate profile.")
    @ApiResponse(responseCode = "201", description = "Candidate created")
    @ApiResponse(responseCode = "400", description = "Request validation failed")
    @ApiResponse(responseCode = "409", description = "A candidate with this email already exists")
    @PostMapping
    public ResponseEntity<Candidate> createCandidate(@Valid @RequestBody CandidateRequest request) {
        Candidate created = candidateService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "List candidates", description = "Returns all candidate profiles.")
    @ApiResponse(responseCode = "200", description = "Candidates returned")
    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        List<Candidate> candidates = candidateService.getAll();
        return ResponseEntity.ok(candidates);
    }

    @Operation(summary = "Get a candidate", description = "Returns a candidate profile by ID.")
    @ApiResponse(responseCode = "200", description = "Candidate returned")
    @ApiResponse(responseCode = "400", description = "Candidate ID is not a valid UUID")
    @ApiResponse(responseCode = "404", description = "Candidate not found")
    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable("id") UUID id) {
        Candidate candidate = candidateService.getById(id);
        return ResponseEntity.ok(candidate);
    }

    @Operation(summary = "Update a candidate", description = "Replaces the details of an existing candidate.")
    @ApiResponse(responseCode = "200", description = "Candidate updated")
    @ApiResponse(responseCode = "400", description = "Request validation failed or candidate ID is not a valid UUID")
    @ApiResponse(responseCode = "404", description = "Candidate not found")
    @ApiResponse(responseCode = "409", description = "Another candidate already uses this email")
    @PutMapping("/{id}")
    public ResponseEntity<Candidate> updateCandidate(
            @PathVariable("id") UUID id,
            @Valid @RequestBody CandidateRequest request
    ) {
        Candidate updated = candidateService.update(id, request);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Delete a candidate", description = "Deletes a candidate profile by ID.")
    @ApiResponse(responseCode = "204", description = "Candidate deleted")
    @ApiResponse(responseCode = "400", description = "Candidate ID is not a valid UUID")
    @ApiResponse(responseCode = "404", description = "Candidate not found")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable("id") UUID id) {
        candidateService.delete(id);
        return ResponseEntity.noContent().build();
    }
}