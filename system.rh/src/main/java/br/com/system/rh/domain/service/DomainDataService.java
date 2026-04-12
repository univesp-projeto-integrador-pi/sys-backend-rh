package br.com.system.rh.domain.service;

import br.com.system.rh.application.controller.response.LookupResponse;

import java.util.List;

public interface DomainDataService {
    List<LookupResponse> getAllApplicationStages();
    List<LookupResponse> getAllJobStatuses();
    List<LookupResponse> getAllRoles();
}