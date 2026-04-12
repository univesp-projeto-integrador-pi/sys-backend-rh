package br.com.system.rh.application.controller.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KanbanColumnResponse {
    private Long stageId;
    private String stageName;
    private Integer totalCandidates;
    private List<JobApplicationResponse> applications;
}