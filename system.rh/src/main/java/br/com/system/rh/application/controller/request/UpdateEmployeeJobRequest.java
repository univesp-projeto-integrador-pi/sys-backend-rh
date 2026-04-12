package br.com.system.rh.application.controller.request;

import lombok.Data;

@Data
public class UpdateEmployeeJobRequest {

    private String newJobTitle;
    private String newDepartmentId;
}