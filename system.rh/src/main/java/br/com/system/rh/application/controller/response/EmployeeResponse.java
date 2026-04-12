package br.com.system.rh.application.controller.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {

    private String internalProfileId;
    private String employeeCode;
    private String candidateId;
    private String fullName;
    private String email;
    private String currentJobTitle;
    private String departmentName;
    private String managerId;
    private String managerName;
}