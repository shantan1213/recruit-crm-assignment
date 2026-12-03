package com.recruitcrm.mapper;

import com.recruitcrm.dto.SkillRequest;
import com.recruitcrm.dto.SkillResponse;
import com.recruitcrm.entity.Skill;
import org.springframework.stereotype.Component;

@Component
public class SkillMapper {

    public Skill toEntity(SkillRequest request) {
        return Skill.builder()
                .name(request.name().trim())
                .displayName(request.displayName().trim())
                .category(request.category())
                .build();
    }

    public SkillResponse toResponse(Skill skill) {
        return new SkillResponse(
                skill.getId(),
                skill.getName(),
                skill.getDisplayName(),
                skill.getCategory()
        );
    }
}