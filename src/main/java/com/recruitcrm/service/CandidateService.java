package com.recruitcrm.service;

import com.recruitcrm.dto.CandidateRequest;
import com.recruitcrm.entity.Candidate;
import com.recruitcrm.exception.BusinessException;
import com.recruitcrm.exception.ErrorCodes;
import com.recruitcrm.mapper.CandidateMapper;
import com.recruitcrm.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private CandidateMapper candidateMapper;

    public Candidate create(CandidateRequest request) {
        if (candidateRepository.existsByEmailIgnoreCase(request.email())) {
            throw new BusinessException(
                    ErrorCodes.DUPLICATE_CANDIDATE_EMAIL,
                    "Email already exists: " + request.email(),
                    HttpStatus.CONFLICT
            );
        }

        Candidate candidate = candidateMapper.toEntity(request);
        return candidateRepository.save(candidate);
    }

    @Transactional(readOnly = true)
    public List<Candidate> getAll() {
        return candidateRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Candidate getById(UUID candId) {
        return candidateRepository.findById(candId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCodes.CANDIDATE_NOT_FOUND,
                        "Candidate not found: " + candId,
                        HttpStatus.NOT_FOUND
                ));
    }

    public Candidate update(UUID candId, CandidateRequest request) {
        Candidate candidate = getById(candId);

        if (candidateRepository.existsByEmailIgnoreCaseAndCandIdNot(request.email(), candId)) {
            throw new BusinessException(
                    ErrorCodes.DUPLICATE_CANDIDATE_EMAIL,
                    "Email already exists: " + request.email(),
                    HttpStatus.CONFLICT
            );
        }

        candidateMapper.updateEntity(candidate, request);
        return candidateRepository.save(candidate);
    }

    public void delete(UUID candId) {
        Candidate candidate = getById(candId);
        candidateRepository.delete(candidate);
    }
}