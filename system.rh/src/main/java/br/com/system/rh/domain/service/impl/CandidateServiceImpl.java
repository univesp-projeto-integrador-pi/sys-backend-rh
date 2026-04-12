package br.com.system.rh.domain.service.impl;

import br.com.system.rh.application.controller.request.CandidateRequest;
import br.com.system.rh.application.controller.request.ResumeRequest;
import br.com.system.rh.application.controller.request.CandidateUpdateRequest;
import br.com.system.rh.application.controller.response.*;
import br.com.system.rh.application.exceptions.BusinessValidationException;
import br.com.system.rh.domain.adapter.CandidateEntity2CandidateResponse;
import br.com.system.rh.domain.adapter.MapToEntity;
import br.com.system.rh.domain.adapter.ResumeEntity2ResumeResponse;
import br.com.system.rh.domain.model.*;
import br.com.system.rh.domain.repository.CandidateRepository;
import br.com.system.rh.domain.repository.ResumeRepository;
import br.com.system.rh.domain.repository.SkillRepository;
import br.com.system.rh.domain.service.CandidateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {

    private final SkillRepository skillRepository;
    private final ResumeRepository resumeRepository;
    private final CandidateRepository candidateRepository;

    private static final String CANDIDATE_NOT_FOUND = "Candidato não encontrado ou já excluído";

    private static final StandardErrorResponse STANDARD_ERROR_RESPONSE =
            StandardErrorResponse.builder()
            .detail(CANDIDATE_NOT_FOUND)
            .httpStatus(HttpStatus.NOT_FOUND)
            .build();

    @Override
    @Transactional
    public CandidateResponse createCandidate(CandidateRequest request) {

        // 1. Cria e salva o Candidato
        CandidateEntity candidate = CandidateEntity.builder()
                .fullName(request.getFullName())
                .candidateEmail(request.getCandidateEmail())
                .candidatePhone(request.getCandidatePhone())
                .build();

        CandidateEntity savedCandidate = candidateRepository.saveAndFlush(candidate);

        ResumeResponse resumeResponse = null;

        // 2. Se houver currículo no request, nós o processamos
        if (request.getResume() != null) {
            ResumeRequest resumeReq = request.getResume();

            ResumeEntity resume = new ResumeEntity();
            resume.setSummary(resumeReq.getSummary());
            resume.setCandidateEntity(savedCandidate);

            // Converte e vincula as Educações
            if (resumeReq.getEducations() != null) {
                List<EducationEntity> educations = resumeReq.getEducations().stream()
                        .map(dto -> MapToEntity.convert(dto, resume))
                        .toList();
                resume.setEducations(educations);
            }

            // Converte e vincula as Experiências
            if (resumeReq.getExperiences() != null) {
                List<ProfessionalExperienceEntity> experiences = resumeReq.getExperiences().stream()
                        .map(dto -> MapToEntity.convert(dto, resume))
                        .toList();
                resume.setExperiences(experiences);
            }

            // Busca as Skills no banco e cria a tabela associativa
            if (resumeReq.getSkillIds() != null && !resumeReq.getSkillIds().isEmpty()) {
                List<SkillEntity> foundSkills = skillRepository.findAllById(resumeReq.getSkillIds());

                List<ResumeSkillEntity> resumeSkills = foundSkills.stream()
                        .map(skill -> {
                            ResumeSkillEntity rs = new ResumeSkillEntity();
                            rs.setResumeEntity(resume);
                            rs.setSkillEntity(skill);
                            return rs;
                        }).toList();

                resume.setSkills(resumeSkills);
            }

            // 3. Salva o Currículo (O JPA vai fazer cascade de educations, experiences e skills)
            ResumeEntity savedResume = resumeRepository.saveAndFlush(resume);

            // Mapeia o currículo salvo para Response
            resumeResponse = ResumeEntity2ResumeResponse.convert(savedResume);
        }

        // 4. Monta o Response final e devolve para o Controller
        return CandidateEntity2CandidateResponse.convert(savedCandidate, resumeResponse);
    }

    @Override
    public CandidateResponse getCandidateById(String candidateId) {
        CandidateEntity entity = candidateRepository.findByCandidateIdAndDeletedAtIsNull(candidateId)
                .orElseThrow(() -> new BusinessValidationException(STANDARD_ERROR_RESPONSE));

        return CandidateEntity2CandidateResponse.convert(entity);
    }

    @Override
    public Page<CandidateResponse> getAllCandidates(Pageable pageable) {
        return candidateRepository.findAllByDeletedAtIsNull(pageable)
                .map(CandidateEntity2CandidateResponse::convert);
    }

    @Override
    @Transactional
    public CandidateResponse updateCandidate(String candidateId, CandidateUpdateRequest request) {
        CandidateEntity entity = candidateRepository.findByCandidateIdAndDeletedAtIsNull(candidateId)
                .orElseThrow(() -> new BusinessValidationException(STANDARD_ERROR_RESPONSE));

        if (request.getFullName() != null) entity.setFullName(request.getFullName());
        if (request.getCandidateEmail() != null) entity.setCandidateEmail(request.getCandidateEmail());
        if (request.getCandidatePhone() != null) entity.setCandidatePhone(request.getCandidatePhone());

        CandidateEntity updatedEntity = candidateRepository.save(entity);
        return CandidateEntity2CandidateResponse.convert(updatedEntity);
    }

    @Override
    @Transactional
    public void deleteCandidate(String candidateId) {
        CandidateEntity entity = candidateRepository.findByCandidateIdAndDeletedAtIsNull(candidateId)
                .orElseThrow(() -> new BusinessValidationException(STANDARD_ERROR_RESPONSE));

        entity.setDeletedAt(LocalDateTime.now());
        candidateRepository.save(entity);
    }

}