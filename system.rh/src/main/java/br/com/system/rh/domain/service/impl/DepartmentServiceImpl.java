package br.com.system.rh.domain.service.impl;

import br.com.system.rh.application.controller.request.DepartmentRequest;
import br.com.system.rh.application.controller.response.DepartmentResponse;
import br.com.system.rh.domain.model.DepartmentEntity;
import br.com.system.rh.domain.repository.DepartmentRepository;
import br.com.system.rh.domain.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional
    public DepartmentResponse createDepartment(DepartmentRequest request) {
        DepartmentEntity entity = DepartmentEntity.builder()
                .departmentName(request.getDepartmentName())
                .build();

        DepartmentEntity savedEntity = departmentRepository.save(entity);
        return mapToResponse(savedEntity);
    }

    @Override
    public DepartmentResponse getDepartmentById(String id) {
        DepartmentEntity entity = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));
        return mapToResponse(entity);
    }

    @Override
    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public DepartmentResponse updateDepartment(String id, DepartmentRequest request) {
        DepartmentEntity entity = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));

        entity.setDepartmentName(request.getDepartmentName());
        DepartmentEntity updatedEntity = departmentRepository.save(entity);

        return mapToResponse(updatedEntity);
    }

    @Override
    @Transactional
    public void deleteDepartment(String id) {
        DepartmentEntity entity = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));

        departmentRepository.delete(entity);
    }

    private DepartmentResponse mapToResponse(DepartmentEntity entity) {
        return DepartmentResponse.builder()
                .departmentId(entity.getDepartmentId())
                .departmentName(entity.getDepartmentName())
                .build();
    }
}
