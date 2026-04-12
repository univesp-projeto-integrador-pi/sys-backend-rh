package br.com.system.rh.domain.service;

import br.com.system.rh.application.controller.request.CandidateRequest;
import br.com.system.rh.application.controller.request.CandidateUpdateRequest;
import br.com.system.rh.application.controller.response.CandidateResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CandidateService {

    CandidateResponse createCandidate(CandidateRequest request);

    CandidateResponse getCandidateById(String candidateId);

    Page<CandidateResponse> getAllCandidates(Pageable pageable);

    CandidateResponse updateCandidate(String candidateId, CandidateUpdateRequest request);

    void deleteCandidate(String candidateId);
}