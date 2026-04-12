package br.com.system.rh.application.controller;

import br.com.system.rh.application.controller.request.ApplyToJobRequest;
import br.com.system.rh.application.controller.request.MoveStageRequest;
import br.com.system.rh.application.controller.response.JobApplicationResponse;
import br.com.system.rh.application.controller.response.KanbanColumnResponse;
import br.com.system.rh.domain.service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/applications")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @PostMapping("/apply")
    public ResponseEntity<JobApplicationResponse> apply(@RequestBody @Valid ApplyToJobRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobApplicationService.applyToJob(request));
    }

    @GetMapping("/candidate/{candidateId}")
    public ResponseEntity<List<JobApplicationResponse>> getMyApplications(@PathVariable String candidateId) {
        return ResponseEntity.ok(jobApplicationService.getMyApplications(candidateId));
    }

    @GetMapping("/position/{positionId}/kanban")
    public ResponseEntity<List<KanbanColumnResponse>> getKanbanBoard(@PathVariable String positionId) {
        return ResponseEntity.ok(jobApplicationService.getKanbanBoardByPosition(positionId));
    }

    @PatchMapping("/{id}/stage")
    public ResponseEntity<JobApplicationResponse> moveStage(
            @PathVariable String id,
            @RequestBody @Valid MoveStageRequest request) {
        return ResponseEntity.ok(jobApplicationService.moveCandidateStage(id, request));
    }

    @PatchMapping("/{id}/reject")
    public ResponseEntity<JobApplicationResponse> rejectCandidate(@PathVariable String id) {
        return ResponseEntity.ok(jobApplicationService.rejectCandidate(id));
    }

}