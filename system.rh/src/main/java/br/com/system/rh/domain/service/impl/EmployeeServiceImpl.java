package br.com.system.rh.domain.service.impl;

import br.com.system.rh.application.controller.request.ChangeManagerRequest;
import br.com.system.rh.application.controller.request.HireEmployeeRequest;
import br.com.system.rh.application.controller.request.UpdateEmployeeJobRequest;
import br.com.system.rh.application.controller.response.EmployeeResponse;
import br.com.system.rh.domain.model.CandidateEntity;
import br.com.system.rh.domain.model.DepartmentEntity;
import br.com.system.rh.domain.model.InternalProfileEntity;
import br.com.system.rh.domain.repository.CandidateRepository;
import br.com.system.rh.domain.repository.DepartmentRepository;
import br.com.system.rh.domain.repository.InternalProfileRepository;
import br.com.system.rh.domain.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final CandidateRepository candidateRepository;
    private final DepartmentRepository departmentRepository;
    private final InternalProfileRepository internalProfileRepository;

    @Override
    @Transactional
    public EmployeeResponse hireCandidate(HireEmployeeRequest request) {
        CandidateEntity candidate = candidateRepository.findById(request.getCandidateId())
                .orElseThrow(() -> new RuntimeException("Candidato não encontrado"));

        if (candidate.getInternalProfileEntity() != null) {
            throw new RuntimeException("Este candidato já foi efetivado e possui um crachá ativo.");
        }

        DepartmentEntity department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));

        InternalProfileEntity manager = null;
        if (request.getManagerId() != null) {
            manager = internalProfileRepository.findById(request.getManagerId())
                    .orElseThrow(() -> new RuntimeException("Gestor não encontrado"));
        }

        InternalProfileEntity newEmployee = InternalProfileEntity.builder()
                .employeeCode(request.getEmployeeCode())
                .currentJobTitle(request.getJobTitle())
                .candidateEntity(candidate)
                .departmentEntity(department)
                .manager(manager)
                .build();

        return mapToResponse(internalProfileRepository.save(newEmployee));
    }

    @Override
    public EmployeeResponse getEmployeeById(String id) {
        InternalProfileEntity employee = internalProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
        return mapToResponse(employee);
    }

    @Override
    public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {
        return internalProfileRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public List<EmployeeResponse> getSubordinates(String managerId) {
        return internalProfileRepository.findByManagerInternalProfileId(managerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public EmployeeResponse updateJobDetails(String id, UpdateEmployeeJobRequest request) {
        InternalProfileEntity employee = internalProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

        DepartmentEntity newDepartment = departmentRepository.findById(request.getNewDepartmentId())
                .orElseThrow(() -> new RuntimeException("Novo departamento não encontrado"));

        employee.setCurrentJobTitle(request.getNewJobTitle());
        employee.setDepartmentEntity(newDepartment);

        return mapToResponse(internalProfileRepository.save(employee));
    }

    @Override
    @Transactional
    public EmployeeResponse changeManager(String id, ChangeManagerRequest request) {
        InternalProfileEntity employee = internalProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

        InternalProfileEntity newManager = internalProfileRepository.findById(request.getNewManagerId())
                .orElseThrow(() -> new RuntimeException("Novo gestor não encontrado"));

        if (employee.getInternalProfileId().equals(newManager.getInternalProfileId())) {
            throw new RuntimeException("Um funcionário não pode ser gestor de si mesmo.");
        }

        employee.setManager(newManager);
        return mapToResponse(internalProfileRepository.save(employee));
    }

    @Override
    @Transactional
    public void terminateEmployee(String id) {
        InternalProfileEntity employee = internalProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

        internalProfileRepository.delete(employee);
    }

    private EmployeeResponse mapToResponse(InternalProfileEntity entity) {
        return EmployeeResponse.builder()
                .internalProfileId(entity.getInternalProfileId())
                .employeeCode(entity.getEmployeeCode())
                .candidateId(entity.getCandidateEntity().getCandidateId())
                .fullName(entity.getCandidateEntity().getFullName())
                .email(entity.getCandidateEntity().getCandidateEmail())
                .currentJobTitle(entity.getCurrentJobTitle())
                .departmentName(entity.getDepartmentEntity().getDepartmentName())
                .managerId(entity.getManager() != null ? entity.getManager().getInternalProfileId() : null)
                .managerName(entity.getManager() != null ? entity.getManager().getCandidateEntity().getFullName() : "Sem gestor")
                .build();
    }
}
