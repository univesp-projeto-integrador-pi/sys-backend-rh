package br.com.system.rh.domain.service;

import br.com.system.rh.application.controller.request.JobPositionRequest;
import br.com.system.rh.application.controller.response.JobPositionDetailedResponse;
import br.com.system.rh.application.controller.response.JobPositionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface JobPositionService {

    JobPositionDetailedResponse createPosition(JobPositionRequest request);
    JobPositionDetailedResponse getPositionById(String id);
    Page<JobPositionResponse> getAllPositions(Pageable pageable);
    Page<JobPositionResponse> getPositionsByDepartment(String departmentId, Pageable pageable);
    JobPositionDetailedResponse updatePosition(String id, JobPositionRequest request);
    void changePositionStatus(String id, Long newStatusId);
    void deletePosition(String id);
}