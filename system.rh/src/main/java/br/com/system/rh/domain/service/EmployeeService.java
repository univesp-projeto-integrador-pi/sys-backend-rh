package br.com.system.rh.domain.service;

import br.com.system.rh.application.controller.request.ChangeManagerRequest;
import br.com.system.rh.application.controller.request.HireEmployeeRequest;
import br.com.system.rh.application.controller.request.UpdateEmployeeJobRequest;
import br.com.system.rh.application.controller.response.EmployeeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse hireCandidate(HireEmployeeRequest request);
    EmployeeResponse getEmployeeById(String id);
    Page<EmployeeResponse> getAllEmployees(Pageable pageable);
    List<EmployeeResponse> getSubordinates(String managerId);
    EmployeeResponse updateJobDetails(String id, UpdateEmployeeJobRequest request);
    EmployeeResponse changeManager(String id, ChangeManagerRequest request);
    void terminateEmployee(String id);
}