package com.recruitcrm.mapper;

import com.recruitcrm.dto.CandidateRequest;
import com.recruitcrm.entity.Candidate;
import org.springframework.stereotype.Component;

@Component
public class CandidateMapper {

    public Candidate toEntity(CandidateRequest request) {
        return Candidate.builder()
                .firstName(request.firstName().trim())
                .lastName(request.lastName().trim())
                .phone(request.phone())
                .email(request.email().trim().toLowerCase())
                .location(request.location())
                .yoe(request.yoe())
                .currentTitle(request.currentTitle())
                .currentCompany(request.currentCompany())
                .noticePeriod(request.noticePeriod())
                .status(request.status())
                .build();
    }

    public void updateEntity(Candidate candidate, CandidateRequest request) {
        candidate.setFirstName(request.firstName().trim());
        candidate.setLastName(request.lastName().trim());
        candidate.setPhone(request.phone());
        candidate.setEmail(request.email().trim().toLowerCase());
        candidate.setLocation(request.location());
        candidate.setYoe(request.yoe());
        candidate.setCurrentTitle(request.currentTitle());
        candidate.setCurrentCompany(request.currentCompany());
        candidate.setNoticePeriod(request.noticePeriod());
        candidate.setStatus(request.status());
    }
}