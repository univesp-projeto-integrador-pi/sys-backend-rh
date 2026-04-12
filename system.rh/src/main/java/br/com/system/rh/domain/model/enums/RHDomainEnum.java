package br.com.system.rh.domain.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RHDomainEnum {

    CANDIDATE(1L, "CANDIDATE"),
    DEPARTMENT(2L, "DEPARTMENT"),
    EDUCATION(3L, ""),
    INTERNAL_NOTE(4L, ""),
    INTERNAL_PROFILE(5L, ""),
    EMPLOYEE(6L, "EMPLOYEE"),
    JOB_APPLICATION(7L, "JOB_APPLICATION"),
    JOB_POSITION(8L, "JOB_POSITION"),
    PROFESSIONAL_EXPERIENCE(9L, "PROFESSIONAL_EXPERIENCE"),
    RESUME(10L, "RESUME");

    private final Long rhDomainId;
    private final String rhDomainDescription;
}
