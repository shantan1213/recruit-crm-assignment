package com.recruitcrm.repository;

import com.recruitcrm.entity.CandidateSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CandidateSkillRepository extends JpaRepository<CandidateSkill, Integer> {

    List<CandidateSkill> findByCandidate_CandId(UUID candidateId);

    void deleteByCandidate_CandId(UUID candidateId);
}