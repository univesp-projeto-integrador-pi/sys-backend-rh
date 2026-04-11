package br.com.system.rh.application.controller.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResumeRequest {

    private String summary;
    private List<EducationRequest> educations;
    private List<ExperienceRequest> experiences;
    private List<String> skillIds;
}
