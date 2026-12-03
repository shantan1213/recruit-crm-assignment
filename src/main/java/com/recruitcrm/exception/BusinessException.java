package com.recruitcrm.exception;

import org.springframework.http.HttpStatus;

public class BusinessException extends RuntimeException {

    private final String errorCode;
    private final HttpStatus status;

    public BusinessException(String errorCode, String message, HttpStatus status) {
        super(message);
        this.errorCode = errorCode;
        this.status = status;
    }

    public BusinessException(String errorCode, String message, HttpStatus status, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.status = status;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public HttpStatus getStatus() {
        return status;
    }

    // Convenient factory methods for common domain cases
    public static BusinessException candidateNotFound(String candId) {
        return new BusinessException(
                ErrorCodes.CANDIDATE_NOT_FOUND,
                "Candidate not found with id: " + candId,
                HttpStatus.NOT_FOUND
        );
    }

    public static BusinessException duplicateEmail(String email) {
        return new BusinessException(
                ErrorCodes.DUPLICATE_CANDIDATE_EMAIL,
                "A candidate with email '" + email + "' already exists",
                HttpStatus.CONFLICT
        );
    }

    public static BusinessException skillNotFound(String identifier) {
        return new BusinessException(
                ErrorCodes.SKILL_NOT_FOUND,
                "Skill not found: " + identifier,
                HttpStatus.NOT_FOUND
        );
    }

    public static BusinessException duplicateCandidateSkill(String candidateId, String skillId) {
        return new BusinessException(
                ErrorCodes.DUPLICATE_CANDIDATE_SKILL,
                "Skill '" + skillId + "' is already assigned to candidate '" + candidateId + "'",
                HttpStatus.CONFLICT
        );
    }
}