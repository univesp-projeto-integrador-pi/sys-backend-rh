package br.com.system.rh.application.controller.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class JobPositionResponse {

    private String jobPositionId;
    private String title;
    private String description;
    private Long statusId;
    private String statusName;
    private String departmentId;
    private String departmentName;
    private String createdAt;
    private String updatedAt;
}