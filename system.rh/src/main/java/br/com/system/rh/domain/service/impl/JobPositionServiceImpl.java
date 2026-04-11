//package br.com.system.rh.domain.service.impl;
//
//import br.com.system.rh.application.exceptions.BusinessValidationException;
//import br.com.system.rh.domain.adapter.JobPositionEntity2JobPositionResponse;
//import br.com.system.rh.domain.model.JobPositionEntity;
//import br.com.system.rh.domain.model.DepartmentEntity;
//import br.com.system.rh.domain.model.status.JobStatusEntity;
//import br.com.system.rh.application.controller.request.JobPositionRequest;
//import br.com.system.rh.domain.model.response.JobPositionResponse;
//import br.com.system.rh.domain.repository.JobPositionRepository;
//import br.com.system.rh.domain.service.DepartmentService;
//import br.com.system.rh.domain.service.JobPositionService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Slf4j
//@Service
//@RequiredArgsConstructor
//@Transactional
//public class JobPositionServiceImpl implements JobPositionService {
//
//    private final JobPositionRepository jobPositionRepository;
//    private final DepartmentService departmentService;
//
//    @Override
//    @Transactional
//    public JobPositionResponse create(JobPositionRequest request) {
//        log.info("Creating new job position with title: {}", request.getTitle());
//
//        validateRequest(request);
//
//        //JobStatusEntity status = jobStatusService.findById(request.getStatusId());
//        DepartmentEntity department = departmentService.findById(request.getDepartmentId());
//
//        JobPositionEntity entity = JobPositionEntity.builder()
//                .title(request.getTitle())
//                .description(request.getDescription())
//                .status(status)
//                .departmentEntity(department)
//                .build();
//
//        JobPositionEntity savedEntity = jobPositionRepository.save(entity);
//        log.info("Job position created successfully with ID: {}", savedEntity.getJobPositionId());
//
//        return JobPositionEntity2JobPositionResponse.convert(savedEntity);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public JobPositionResponse findById(String id) {
//        log.info("Finding job position by ID: {}", id);
//
//        JobPositionEntity entity = jobPositionRepository.findById(id)
//                .orElseThrow(() -> new BusinessValidationException("Job position not found with ID: " + id));
//
//        return JobPositionEntity2JobPositionResponse.convert(entity);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public List<JobPositionResponse> findAll() {
//        log.info("Finding all job positions");
//
//        return jobPositionRepository.findAll()
//                .stream()
//                .map(JobPositionEntity2JobPositionResponse::convert)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    @Transactional
//    public JobPositionResponse update(String id, JobPositionRequest request) {
//        log.info("Updating job position with ID: {}", id);
//
//        validateRequest(request);
//
//        JobPositionEntity entity = jobPositionRepository.findById(id)
//                .orElseThrow(() -> new BusinessValidationException("Job position not found with ID: " + id));
//
//        //JobStatusEntity status = jobStatusService.findById(request.getStatusId());
//        DepartmentEntity department = departmentService.findById(request.getDepartmentId());
//
//        entity.setTitle(request.getTitle());
//        entity.setDescription(request.getDescription());
//        entity.setStatus(status);
//        entity.setDepartmentEntity(department);
//
//        JobPositionEntity updatedEntity = jobPositionRepository.save(entity);
//        log.info("Job position updated successfully with ID: {}", updatedEntity.getJobPositionId());
//
//        return JobPositionEntity2JobPositionResponse.convert(updatedEntity);
//    }
//
//    @Override
//    @Transactional
//    public void delete(String id) {
//        log.info("Deleting job position with ID: {}", id);
//
//        if (!jobPositionRepository.existsById(id)) {
//            throw new BusinessValidationException("Job position not found with ID: " + id);
//        }
//
//        jobPositionRepository.deleteById(id);
//        log.info("Job position deleted successfully with ID: {}", id);
//    }
//
//    private void validateRequest(JobPositionRequest request) {
//        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
//            throw new BusinessValidationException("Job position title is required");
//        }
//
//        if (request.getStatusId() == null || request.getStatusId().trim().isEmpty()) {
//            throw new BusinessValidationException("Status ID is required");
//        }
//
//        if (request.getDepartmentId() == null || request.getDepartmentId().trim().isEmpty()) {
//            throw new BusinessValidationException("Department ID is required");
//        }
//    }
//
//}
