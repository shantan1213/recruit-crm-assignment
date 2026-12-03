package com.recruitcrm.service;

import com.recruitcrm.dto.SkillRequest;
import com.recruitcrm.dto.SkillResponse;
import com.recruitcrm.entity.Skill;
import com.recruitcrm.exception.BusinessException;
import com.recruitcrm.exception.ErrorCodes;
import com.recruitcrm.mapper.SkillMapper;
import com.recruitcrm.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private SkillMapper skillMapper;

    public SkillResponse create(SkillRequest request) {
        if (skillRepository.findByNameIgnoreCase(request.name()).isPresent()) {
            throw new BusinessException(
                    ErrorCodes.DATA_CONFLICT,
                    "Skill already exists: " + request.name(),
                    HttpStatus.CONFLICT
            );
        }

        Skill saved = skillRepository.save(skillMapper.toEntity(request));
        return skillMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<SkillResponse> getAll() {
        List<SkillResponse> list = new ArrayList<>();
        for (Skill skill : skillRepository.findAll()) {
            list.add(skillMapper.toResponse(skill));
        }
        return list;
    }

    @Transactional(readOnly = true)
    public Skill findById(UUID id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        ErrorCodes.SKILL_NOT_FOUND,
                        "Skill not found: " + id,
                        HttpStatus.NOT_FOUND
                ));
    }
}