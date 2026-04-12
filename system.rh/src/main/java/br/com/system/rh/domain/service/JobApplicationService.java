package br.com.system.rh.domain.service;

import br.com.system.rh.application.controller.request.ApplyToJobRequest;
import br.com.system.rh.application.controller.request.MoveStageRequest;
import br.com.system.rh.application.controller.response.JobApplicationResponse;
import br.com.system.rh.application.controller.response.KanbanColumnResponse;

import java.util.List;

public interface JobApplicationService {

    JobApplicationResponse applyToJob(ApplyToJobRequest request);
    JobApplicationResponse moveCandidateStage(String applicationId, MoveStageRequest request);
    JobApplicationResponse rejectCandidate(String applicationId);
    List<KanbanColumnResponse> getKanbanBoardByPosition(String positionId);
    List<JobApplicationResponse> getMyApplications(String candidateId);
}
