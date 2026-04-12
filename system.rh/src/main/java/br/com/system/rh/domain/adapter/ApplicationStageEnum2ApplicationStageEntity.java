package br.com.system.rh.domain.adapter;

import br.com.system.rh.domain.model.enums.ApplicationStageEnum;
import br.com.system.rh.domain.model.status.ApplicationStageEntity;

public class ApplicationStageEnum2ApplicationStageEntity {

    private ApplicationStageEnum2ApplicationStageEntity(){
        throw new UnsupportedOperationException("Erro. Classe utilitária, não permite instanciação");
    }

    public static ApplicationStageEntity convert(ApplicationStageEnum applicationStageEnum){
        return ApplicationStageEntity.builder()
                .applicationStageId(applicationStageEnum.getApplicationStageEnumId())
                .applicationStageDescription(applicationStageEnum.getApplicationStageDescription())
                .build();
    }

}
