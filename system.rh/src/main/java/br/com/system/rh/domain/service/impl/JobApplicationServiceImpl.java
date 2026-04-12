package br.com.system.rh.domain.service.impl;

import br.com.system.rh.application.controller.request.ApplyToJobRequest;
import br.com.system.rh.application.controller.request.MoveStageRequest;
import br.com.system.rh.application.controller.response.JobApplicationResponse;
import br.com.system.rh.application.controller.response.KanbanColumnResponse;
import br.com.system.rh.domain.model.CandidateEntity;
import br.com.system.rh.domain.model.JobApplicationEntity;
import br.com.system.rh.domain.model.JobPositionEntity;
import br.com.system.rh.domain.model.status.ApplicationStageEntity;
import br.com.system.rh.domain.repository.ApplicationStageRepository;
import br.com.system.rh.domain.repository.CandidateRepository;
import br.com.system.rh.domain.repository.JobApplicationRepository;
import br.com.system.rh.domain.repository.JobPositionRepository;
import br.com.system.rh.domain.service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationServiceImpl implements JobApplicationService {

    private final CandidateRepository candidateRepository;
    private final JobPositionRepository jobPositionRepository;
    private final JobApplicationRepository jobApplicationRepository;
    private final ApplicationStageRepository applicationStageRepository;

    private static final Long INITIAL_STAGE_ID = 1L; // APPLIED
    private static final Long REJECTED_STAGE_ID = 6L; // REJECTED

    @Override
    @Transactional
    public JobApplicationResponse applyToJob(ApplyToJobRequest request) {
        CandidateEntity candidate = candidateRepository.findById(request.getCandidateId())
                .orElseThrow(() -> new RuntimeException("Candidato não encontrado"));

        JobPositionEntity position = jobPositionRepository.findById(request.getPositionId())
                .orElseThrow(() -> new RuntimeException("Vaga não encontrada"));

        boolean alreadyApplied = jobApplicationRepository
                .existsByCandidateEntityCandidateIdAndPositionJobPositionId(
                        candidate.getCandidateId(), position.getJobPositionId());

        if (alreadyApplied) {
            throw new RuntimeException("Candidato já está inscrito nesta vaga");
        }

        ApplicationStageEntity initialStage = applicationStageRepository.findById(INITIAL_STAGE_ID)
                .orElseThrow(() -> new RuntimeException("Etapa inicial não configurada no sistema"));

        JobApplicationEntity application = JobApplicationEntity.builder()
                .candidateEntity(candidate)
                .position(position)
                .currentStage(initialStage)
                .build();

        return mapToResponse(jobApplicationRepository.save(application));
    }

    @Override
    @Transactional
    public JobApplicationResponse moveCandidateStage(String applicationId, MoveStageRequest request) {
        JobApplicationEntity application = jobApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Candidatura não encontrada"));

        ApplicationStageEntity newStage = applicationStageRepository.findById(request.getNewStageId())
                .orElseThrow(() -> new RuntimeException("Nova etapa não encontrada"));

        application.setCurrentStage(newStage);

        return mapToResponse(jobApplicationRepository.save(application));
    }

    @Override
    @Transactional
    public JobApplicationResponse rejectCandidate(String applicationId) {
        JobApplicationEntity application = jobApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Candidatura não encontrada"));

        ApplicationStageEntity rejectedStage = applicationStageRepository.findById(REJECTED_STAGE_ID)
                .orElseThrow(() -> new RuntimeException("Etapa de reprovação não configurada no sistema"));

        application.setCurrentStage(rejectedStage);
        return mapToResponse(jobApplicationRepository.save(application));
    }

    @Override
    public List<KanbanColumnResponse> getKanbanBoardByPosition(String positionId) {
        // 1. Busca todas as etapas possíveis para desenhar as colunas
        List<ApplicationStageEntity> allStages = applicationStageRepository.findAll();

        // 2. Busca todos os candidatos daquela vaga específica
        List<JobApplicationEntity> applicationsForPosition = jobApplicationRepository
                .findByPositionJobPositionId(positionId);

        List<KanbanColumnResponse> kanbanBoard = new ArrayList<>();

        // 3. Agrupa os candidatos dentro de suas respectivas colunas (etapas)
        for (ApplicationStageEntity stage : allStages) {
            List<JobApplicationResponse> candidatesInThisStage = applicationsForPosition.stream()
                    .filter(app -> app.getCurrentStage().getApplicationStageId().equals(stage.getApplicationStageId()))
                    .map(this::mapToResponse)
                    .toList();

            KanbanColumnResponse column = KanbanColumnResponse.builder()
                    .stageId(stage.getApplicationStageId())
                    .stageName(stage.getApplicationStageDescription())
                    .totalCandidates(candidatesInThisStage.size())
                    .applications(candidatesInThisStage)
                    .build();

            kanbanBoard.add(column);
        }

        return kanbanBoard;
    }

    @Override
    public List<JobApplicationResponse> getMyApplications(String candidateId) {
        return jobApplicationRepository.findByCandidateEntityCandidateId(candidateId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private JobApplicationResponse mapToResponse(JobApplicationEntity entity) {
        return JobApplicationResponse.builder()
                .applicationId(entity.getJobApplicationId())
                .candidateId(entity.getCandidateEntity().getCandidateId())
                .candidateName(entity.getCandidateEntity().getFullName())
                .positionTitle(entity.getPosition().getTitle())
                .currentStageId(entity.getCurrentStage().getApplicationStageId())
                .currentStageDescription(entity.getCurrentStage().getApplicationStageDescription())
                .appliedAt(entity.getAppliedAt())
                .build();
    }
}