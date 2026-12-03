package com.recruitcrm.mapper;

import com.recruitcrm.dto.CandidateSkillResponse;
import com.recruitcrm.entity.CandidateSkill;
import com.recruitcrm.entity.Skill;
import org.springframework.stereotype.Component;

@Component
public class CandidateSkillMapper {

    public CandidateSkillResponse toResponse(CandidateSkill candidateSkill) {
        Skill skill = candidateSkill.getSkill();
        return new CandidateSkillResponse(
                candidateSkill.getCandidateSkillId(),
                skill.getId(),
                skill.getName(),
                skill.getDisplayName(),
                candidateSkill.getYearsUsed(),
                candidateSkill.getProficiency()
        );
    }
}