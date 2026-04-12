package br.com.system.rh.application.controller;

import br.com.system.rh.application.controller.request.JobPositionRequest;
import br.com.system.rh.application.controller.response.JobPositionDetailedResponse;
import br.com.system.rh.application.controller.response.JobPositionResponse;
import br.com.system.rh.domain.service.JobPositionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/job-positions")
public class JobPositionController {

    private final JobPositionService jobPositionService;

    @PostMapping
    public ResponseEntity<JobPositionDetailedResponse> create(@RequestBody @Valid JobPositionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobPositionService.createPosition(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPositionDetailedResponse> getById(@PathVariable String id) {
        return ResponseEntity.ok(jobPositionService.getPositionById(id));
    }

    @GetMapping
    public ResponseEntity<Page<JobPositionResponse>> getAll(Pageable pageable) {
        return ResponseEntity.ok(jobPositionService.getAllPositions(pageable));
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<Page<JobPositionResponse>> getByDepartment(@PathVariable String departmentId, Pageable pageable) {
        return ResponseEntity.ok(jobPositionService.getPositionsByDepartment(departmentId, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobPositionDetailedResponse> update(@PathVariable String id, @RequestBody @Valid JobPositionRequest request) {
        return ResponseEntity.ok(jobPositionService.updatePosition(id, request));
    }

    @PatchMapping("/{id}/status/{statusId}")
    public ResponseEntity<Void> changeStatus(@PathVariable String id, @PathVariable Long statusId) {
        jobPositionService.changePositionStatus(id, statusId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        jobPositionService.deletePosition(id);
        return ResponseEntity.noContent().build();
    }

}
