package br.com.system.rh.application.controller.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CandidateResponse {

    private String candidateId;
    private String fullName;
    private String candidateEmail;
    private String candidatePhone;
    private LocalDateTime createdAt;
    private ResumeResponse resume;
}