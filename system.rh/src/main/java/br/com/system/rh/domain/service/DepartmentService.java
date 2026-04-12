package br.com.system.rh.domain.service;

import br.com.system.rh.application.controller.request.DepartmentRequest;
import br.com.system.rh.application.controller.response.DepartmentResponse;

import java.util.List;

public interface DepartmentService {
    DepartmentResponse createDepartment(DepartmentRequest request);
    DepartmentResponse getDepartmentById(String id);
    List<DepartmentResponse> getAllDepartments();
    DepartmentResponse updateDepartment(String id, DepartmentRequest request);
    void deleteDepartment(String id);
}