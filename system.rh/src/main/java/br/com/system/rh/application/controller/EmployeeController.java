package br.com.system.rh.application.controller;

import br.com.system.rh.application.controller.request.ChangeManagerRequest;
import br.com.system.rh.application.controller.request.HireEmployeeRequest;
import br.com.system.rh.application.controller.request.UpdateEmployeeJobRequest;
import br.com.system.rh.application.controller.response.EmployeeResponse;
import br.com.system.rh.domain.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/hire")
    public ResponseEntity<EmployeeResponse> hireCandidate(@RequestBody @Valid HireEmployeeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.hireCandidate(request));
    }

    @GetMapping
    public ResponseEntity<Page<EmployeeResponse>> getAll(Pageable pageable) {
        return ResponseEntity.ok(employeeService.getAllEmployees(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getById(@PathVariable String id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @GetMapping("/{managerId}/subordinates")
    public ResponseEntity<List<EmployeeResponse>> getSubordinates(@PathVariable String managerId) {
        return ResponseEntity.ok(employeeService.getSubordinates(managerId));
    }

    @PatchMapping("/{id}/job-details")
    public ResponseEntity<EmployeeResponse> updateJobDetails(
            @PathVariable String id,
            @RequestBody @Valid UpdateEmployeeJobRequest request) {
        return ResponseEntity.ok(employeeService.updateJobDetails(id, request));
    }

    @PatchMapping("/{id}/manager")
    public ResponseEntity<EmployeeResponse> changeManager(
            @PathVariable String id,
            @RequestBody @Valid ChangeManagerRequest request) {
        return ResponseEntity.ok(employeeService.changeManager(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> terminateEmployee(@PathVariable String id) {
        employeeService.terminateEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
