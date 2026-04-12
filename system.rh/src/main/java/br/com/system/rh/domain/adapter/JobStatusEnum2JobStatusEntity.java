package br.com.system.rh.domain.adapter;

import br.com.system.rh.domain.model.enums.JobStatusEnum;
import br.com.system.rh.domain.model.status.JobStatusEntity;

public class JobStatusEnum2JobStatusEntity {

    private JobStatusEnum2JobStatusEntity(){
        throw new UnsupportedOperationException("Erro. Classe utilitária, não permite instanciação");
    }

    public static JobStatusEntity convert(JobStatusEnum jobStatusEnum){
        return JobStatusEntity.builder()
                .jobStatusId(jobStatusEnum.getJobStatusEnumId())
                .jobStatusDescription(jobStatusEnum.getJobStatusDescription())
                .build();
    }

}
