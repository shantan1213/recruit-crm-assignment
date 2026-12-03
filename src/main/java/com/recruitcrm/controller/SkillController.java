package com.recruitcrm.controller;

import com.recruitcrm.dto.SkillRequest;
import com.recruitcrm.dto.SkillResponse;
import com.recruitcrm.service.SkillService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@Tag(name = "Skills", description = "Manage the skill catalog.")
public class SkillController {

    @Autowired
    private SkillService skillService;

    @Operation(summary = "Create a skill", description = "Adds a skill to the catalog.")
    @ApiResponse(responseCode = "201", description = "Skill created")
    @ApiResponse(responseCode = "400", description = "Request validation failed")
    @ApiResponse(responseCode = "409", description = "A skill with this name already exists")
    @PostMapping
    public ResponseEntity<SkillResponse> createSkill(@Valid @RequestBody SkillRequest request) {
        SkillResponse created = skillService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "List skills", description = "Returns all skills in the catalog.")
    @ApiResponse(responseCode = "200", description = "Skills returned")
    @GetMapping
    public ResponseEntity<List<SkillResponse>> getAllSkills() {
        List<SkillResponse> skills = skillService.getAll();
        return ResponseEntity.ok(skills);
    }
}