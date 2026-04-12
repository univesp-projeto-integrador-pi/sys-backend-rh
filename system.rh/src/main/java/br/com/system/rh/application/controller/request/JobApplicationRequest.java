package br.com.system.rh.application.controller.request;

import br.com.system.rh.domain.model.status.ApplicationStageEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationRequest {

    private ApplicationStageEntity applicationStageEntity;
}
