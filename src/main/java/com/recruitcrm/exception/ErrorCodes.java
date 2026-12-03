package com.recruitcrm.exception;

public final class ErrorCodes {

    private ErrorCodes() {
    }

    // Candidate errors
    public static final String CANDIDATE_NOT_FOUND = "CANDIDATE_NOT_FOUND";
    public static final String DUPLICATE_CANDIDATE_EMAIL = "DUPLICATE_CANDIDATE_EMAIL";

    // Skill & CandidateSkill errors
    public static final String SKILL_NOT_FOUND = "SKILL_NOT_FOUND";
    public static final String DUPLICATE_CANDIDATE_SKILL = "DUPLICATE_CANDIDATE_SKILL";

    // Request / Data / System errors
    public static final String VALIDATION_ERROR = "VALIDATION_ERROR";
    public static final String MALFORMED_REQUEST = "MALFORMED_REQUEST";
    public static final String DATA_CONFLICT = "DATA_CONFLICT";
    public static final String INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
}