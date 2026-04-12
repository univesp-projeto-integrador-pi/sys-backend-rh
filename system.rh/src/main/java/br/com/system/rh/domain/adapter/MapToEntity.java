package br.com.system.rh.domain.adapter;

import br.com.system.rh.application.controller.request.EducationRequest;
import br.com.system.rh.application.controller.request.ExperienceRequest;
import br.com.system.rh.domain.model.EducationEntity;
import br.com.system.rh.domain.model.ProfessionalExperienceEntity;
import br.com.system.rh.domain.model.ResumeEntity;

public class MapToEntity {

    private MapToEntity(){
        throw new UnsupportedOperationException("Erro. Classe utilitária, não permite instanciação");
    }

    public static EducationEntity convert(EducationRequest dto, ResumeEntity resume){
        return EducationEntity.builder()
                .institution(dto.getInstitution())
                .degree(dto.getDegree())
                .fieldOfStudy(dto.getFieldOfStudy())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .resumeEntity(resume)
                .build();
    }

    public static ProfessionalExperienceEntity convert(ExperienceRequest dto, ResumeEntity resume) {
        return ProfessionalExperienceEntity.builder()
                .companyName(dto.getCompanyName())
                .jobTitle(dto.getJobTitle())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .isCurrent(dto.getIsCurrent())
                .description(dto.getDescription())
                .resumeEntity(resume)
                .build();
    }

}
