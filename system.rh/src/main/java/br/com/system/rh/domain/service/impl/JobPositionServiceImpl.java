package br.com.system.rh.domain.service.impl;

import br.com.system.rh.application.controller.request.JobPositionRequest;
import br.com.system.rh.application.controller.response.JobPositionDetailedResponse;
import br.com.system.rh.application.controller.response.JobPositionResponse;
import br.com.system.rh.domain.model.DepartmentEntity;
import br.com.system.rh.domain.model.JobPositionEntity;
import br.com.system.rh.domain.model.status.JobStatusEntity;
import br.com.system.rh.domain.repository.DepartmentRepository;
import br.com.system.rh.domain.repository.JobPositionRepository;
import br.com.system.rh.domain.repository.JobStatusRepository;
import br.com.system.rh.domain.service.JobPositionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class JobPositionServiceImpl implements JobPositionService {

    private final JobStatusRepository jobStatusRepository;
    private final DepartmentRepository departmentRepository;
    private final JobPositionRepository jobPositionRepository;

    @Override
    @Transactional
    public JobPositionDetailedResponse createPosition(JobPositionRequest request) {
        DepartmentEntity department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));

        JobStatusEntity status = jobStatusRepository.findById(request.getStatusId())
                .orElseThrow(() -> new RuntimeException("Status de vaga não encontrado"));

        JobPositionEntity entity = JobPositionEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .departmentEntity(department)
                .status(status)
                .build();

        return mapToDetailedResponse(jobPositionRepository.save(entity));
    }

    @Override
    public JobPositionDetailedResponse getPositionById(String id) {
        JobPositionEntity entity = jobPositionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaga não encontrada"));
        return mapToDetailedResponse(entity);
    }

    @Override
    public Page<JobPositionResponse> getAllPositions(Pageable pageable) {
        return jobPositionRepository.findAll(pageable).map(this::mapToSummaryResponse);
    }

    @Override
    public Page<JobPositionResponse> getPositionsByDepartment(String departmentId, Pageable pageable) {
        return jobPositionRepository.findByDepartmentEntityDepartmentId(departmentId, pageable)
                .map(this::mapToSummaryResponse);
    }

    @Override
    @Transactional
    public JobPositionDetailedResponse updatePosition(String id, JobPositionRequest request) {
        JobPositionEntity entity = jobPositionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaga não encontrada"));

        DepartmentEntity department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));

        JobStatusEntity status = jobStatusRepository.findById(request.getStatusId())
                .orElseThrow(() -> new RuntimeException("Status de vaga não encontrado"));

        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setDepartmentEntity(department);
        entity.setStatus(status);

        return mapToDetailedResponse(jobPositionRepository.save(entity));
    }

    @Override
    @Transactional
    public void changePositionStatus(String id, Long newStatusId) {
        JobPositionEntity entity = jobPositionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaga não encontrada"));

        JobStatusEntity status = jobStatusRepository.findById(newStatusId)
                .orElseThrow(() -> new RuntimeException("Status não encontrado"));

        entity.setStatus(status);
        jobPositionRepository.save(entity);
    }

    @Override
    @Transactional
    public void deletePosition(String id) {
        if (!jobPositionRepository.existsById(id)) {
            throw new RuntimeException("Vaga não encontrada");
        }
        jobPositionRepository.deleteById(id);
    }

    private JobPositionResponse mapToSummaryResponse(JobPositionEntity entity) {
        return JobPositionResponse.builder()
                .jobPositionId(entity.getJobPositionId())
                .title(entity.getTitle())
                .departmentName(entity.getDepartmentEntity().getDepartmentName())
                .statusName(entity.getStatus().getJobStatusDescription())
                .build();
    }

    private JobPositionDetailedResponse mapToDetailedResponse(JobPositionEntity entity) {
        return JobPositionDetailedResponse.builder()
                .jobPositionId(entity.getJobPositionId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .departmentId(entity.getDepartmentEntity().getDepartmentId())
                .departmentName(entity.getDepartmentEntity().getDepartmentName())
                .statusId(entity.getStatus().getJobStatusId())
                .statusDescription(entity.getStatus().getJobStatusDescription())
                .totalApplications(entity.getApplications() != null ? entity.getApplications().size() : 0)
                .build();
    }
}