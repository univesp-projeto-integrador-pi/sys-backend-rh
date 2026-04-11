package br.com.system.rh.application.controller.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobPositionRequest {

    private String title;
    private String description;
    private String statusId;
    private String departmentId;
}
