package br.com.system.rh.application.controller.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobPositionDetailedResponse {
    private String jobPositionId;
    private String title;
    private String description;
    private String departmentId;
    private String departmentName;
    private Long statusId;
    private String statusDescription;
    private Integer totalApplications;
}