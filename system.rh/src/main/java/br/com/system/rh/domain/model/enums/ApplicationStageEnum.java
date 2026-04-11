package br.com.system.rh.domain.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApplicationStageEnum {

    APPLIED(1L, "APPLIED"),
    SCREENING(2L, "SCREENING"),
    INTERVIEW(3L, "INTERVIEW"),
    OFFER(4L, "OFFER"),
    HIRED(5L, "HIRED"),
    REJECTED(6L, "REJECTED");

    private final Long applicationStageEnumId;
    private final String applicationStageDescription;

}
