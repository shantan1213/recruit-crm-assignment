package com.recruitcrm.service;

import com.recruitcrm.dto.CandidateSkillResponse;
import com.recruitcrm.dto.CandidateSkillRequest;
import com.recruitcrm.entity.Candidate;
import com.recruitcrm.entity.CandidateSkill;
import com.recruitcrm.entity.Skill;
import com.recruitcrm.exception.BusinessException;
import com.recruitcrm.exception.ErrorCodes;
import com.recruitcrm.mapper.CandidateSkillMapper;
import com.recruitcrm.repository.CandidateSkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class CandidateSkillService {

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private SkillService skillService;

    @Autowired
    private CandidateSkillRepository candidateSkillRepository;

    @Autowired
    private CandidateSkillMapper candidateSkillMapper;

    public CandidateSkillResponse addSkill(UUID candidateId, CandidateSkillRequest request) {
        Candidate candidate = candidateService.getById(candidateId);
        Skill skill = skillService.findById(request.skillId());

        List<CandidateSkill> existingSkills = candidateSkillRepository.findByCandidate_CandId(candidateId);
        for (CandidateSkill item : existingSkills) {
            if (item.getSkill().getId().equals(request.skillId())) {
                throw new BusinessException(
                        ErrorCodes.DUPLICATE_CANDIDATE_SKILL,
                        "Skill is already assigned to this candidate",
                        HttpStatus.CONFLICT
                );
            }
        }

        CandidateSkill candidateSkill = CandidateSkill.builder()
                .candidate(candidate)
                .skill(skill)
                .yearsUsed(request.yearsUsed())
                .proficiency(request.proficiency())
                .build();

        CandidateSkill saved = candidateSkillRepository.save(candidateSkill);
        return candidateSkillMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<CandidateSkillResponse> getSkillsForCandidate(UUID candidateId) {
        candidateService.getById(candidateId);
        List<CandidateSkill> skills = candidateSkillRepository.findByCandidate_CandId(candidateId);

        List<CandidateSkillResponse> result = new ArrayList<>();
        for (CandidateSkill item : skills) {
            result.add(candidateSkillMapper.toResponse(item));
        }
        return result;
    }

    public void deleteSkillsForCandidate(UUID candidateId) {
        candidateService.getById(candidateId);
        candidateSkillRepository.deleteByCandidate_CandId(candidateId);
    }
}