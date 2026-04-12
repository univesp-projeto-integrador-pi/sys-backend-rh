package br.com.system.rh.domain.adapter;

import br.com.system.rh.application.controller.response.CandidateResponse;
import br.com.system.rh.application.controller.response.ResumeResponse;
import br.com.system.rh.domain.model.CandidateEntity;

public class CandidateEntity2CandidateResponse {

    private CandidateEntity2CandidateResponse(){
        throw new UnsupportedOperationException("Erro. Classe utilitária, não permite instanciação");
    }

    public static CandidateResponse convert(CandidateEntity candidateEntity, ResumeResponse resumeResponse){
        return CandidateResponse.builder()
                .candidateId(candidateEntity.getCandidateId())
                .fullName(candidateEntity.getFullName())
                .candidateEmail(candidateEntity.getCandidateEmail())
                .candidatePhone(candidateEntity.getCandidatePhone())
                .createdAt(candidateEntity.getCreatedAt())
                .resume(resumeResponse)
                .build();
    }

    public static CandidateResponse convert(CandidateEntity entity) {
        return CandidateResponse.builder()
                .candidateId(entity.getCandidateId())
                .fullName(entity.getFullName())
                .candidateEmail(entity.getCandidateEmail())
                .candidatePhone(entity.getCandidatePhone())
                .createdAt(entity.getCreatedAt())
                .resume(entity.getResumeEntity() != null ? ResumeEntity2ResumeResponse.convert(entity.getResumeEntity()) : null)
                .build();
    }

}
