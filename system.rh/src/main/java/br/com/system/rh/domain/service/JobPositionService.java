package br.com.system.rh.domain.service;

import br.com.system.rh.domain.model.request.JobPositionRequest;
import br.com.system.rh.domain.model.response.JobPositionResponse;

import java.util.List;

public interface JobPositionService {

    JobPositionResponse create(JobPositionRequest request);

    JobPositionResponse findById(String id);

    List<JobPositionResponse> findAll();

    JobPositionResponse update(String id, JobPositionRequest request);

    void delete(String id);
}