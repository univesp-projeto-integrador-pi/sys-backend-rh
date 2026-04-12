package br.com.system.rh.domain.adapter;

import br.com.system.rh.domain.model.JobPositionEntity;
import br.com.system.rh.application.controller.response.JobPositionResponse;

public class JobPositionEntity2JobPositionResponse {

    private JobPositionEntity2JobPositionResponse(){
        throw new UnsupportedOperationException("Erro. Classe utilitária, não permite instanciação");
    }

    public static JobPositionResponse convert(JobPositionEntity entity) {
        return JobPositionResponse.builder()
                .jobPositionId(entity.getJobPositionId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .statusId(entity.getStatus() != null ? entity.getStatus().getJobStatusId() : null)
                .statusName(entity.getStatus() != null ? entity.getStatus().getJobStatusDescription() : null)
                .departmentId(entity.getDepartmentEntity() != null ? entity.getDepartmentEntity().getDepartmentId() : null)
                .departmentName(entity.getDepartmentEntity() != null ? entity.getDepartmentEntity().getDepartmentName() : null)
                .build();
    }

}
