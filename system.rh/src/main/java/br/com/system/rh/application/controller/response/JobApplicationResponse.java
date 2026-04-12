package br.com.system.rh.application.controller.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationResponse {
    private String applicationId;
    private String candidateId;
    private String candidateName;
    private String positionTitle;
    private Long currentStageId;
    private String currentStageDescription;
    private LocalDateTime appliedAt;
}