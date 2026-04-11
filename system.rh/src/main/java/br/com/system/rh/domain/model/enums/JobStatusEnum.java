package br.com.system.rh.domain.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum JobStatusEnum {

    OPEN(1L, "OPEN"),
    CLOSED(2L, "CLOSED"),
    PAUSED(3L, "PAUSED");

    private final Long jobStatusEnumId;
    private final String jobStatusDescription;
}
