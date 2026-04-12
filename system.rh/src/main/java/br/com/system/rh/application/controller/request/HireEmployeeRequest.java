package br.com.system.rh.application.controller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HireEmployeeRequest {

    @NotBlank(message = "O ID do candidato é obrigatório")
    private String candidateId;

    @NotBlank(message = "O ID do departamento é obrigatório")
    private String departmentId;

    @NotBlank(message = "O cargo do funcionário é obrigatório")
    private String jobTitle;

    @NotBlank(message = "A matrícula (código) do funcionário é obrigatória")
    private String employeeCode; // Ex: MAT-2026-001

    private String managerId;
}