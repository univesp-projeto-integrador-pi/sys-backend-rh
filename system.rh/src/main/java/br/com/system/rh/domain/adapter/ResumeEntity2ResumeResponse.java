package br.com.system.rh.domain.adapter;

import br.com.system.rh.application.controller.response.EducationResponse;
import br.com.system.rh.application.controller.response.ExperienceResponse;
import br.com.system.rh.application.controller.response.ResumeResponse;
import br.com.system.rh.application.controller.response.SkillResponse;
import br.com.system.rh.domain.model.ResumeEntity;

public class ResumeEntity2ResumeResponse {

    private ResumeEntity2ResumeResponse(){
        throw new UnsupportedOperationException("Erro. Classe utilitária, não permite instanciação");
    }

    public static ResumeResponse convert(ResumeEntity resumeEntity){
        return ResumeResponse.builder()
                .resumeId(resumeEntity.getResumeId())
                .summary(resumeEntity.getSummary())
                .educations(resumeEntity.getEducations() == null ? null : resumeEntity.getEducations().stream()
                                                                    .map(e -> EducationResponse.builder()
                                                                              .educationId(e.getEducationId())
                                                                              .institution(e.getInstitution())
                                                                              .degree(e.getDegree())
                                                                              .fieldOfStudy(e.getFieldOfStudy())
                                                                              .startDate(e.getStartDate())
                                                                              .endDate(e.getEndDate())
                                                                              .build())
                                                                    .toList())
                .experiences(resumeEntity.getExperiences() == null ? null : resumeEntity.getExperiences().stream()
                                                                      .map(exp -> ExperienceResponse.builder()
                                                                                  .professionalExperienceId(exp.getProfessionalExperienceId())
                                                                                  .companyName(exp.getCompanyName())
                                                                                  .jobTitle(exp.getJobTitle())
                                                                                  .startDate(exp.getStartDate())
                                                                                  .endDate(exp.getEndDate())
                                                                                  .isCurrent(exp.getIsCurrent())
                                                                                  .description(exp.getDescription())
                                                                                  .build())
                                                                      .toList())
                .skills(resumeEntity.getSkills() == null ? null : resumeEntity.getSkills().stream()
                                                            .map(rs -> SkillResponse.builder()
                                                                       .skillId(rs.getSkillEntity().getSkillId())
                                                                       .skillName(rs.getSkillEntity().getSkillName())
                                                                       .build())
                                                            .toList())
                .build();
    }
}
