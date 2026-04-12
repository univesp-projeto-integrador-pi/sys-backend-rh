package br.com.system.rh.domain.service.impl;

import br.com.system.rh.application.controller.response.LookupResponse;
import br.com.system.rh.domain.repository.ApplicationStageRepository;
import br.com.system.rh.domain.repository.JobStatusRepository;
import br.com.system.rh.domain.repository.RoleRepository;
import br.com.system.rh.domain.service.DomainDataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Essa classe tem o papel de facilitar trazer status disponíveis,
 * mas como a proposta é ter um Enum que mapeia os status,
 * o ideal para padronizar, é fazer no enum, depois colocar no banco,
 * dessa forma, a aplicação sempre tem o que o banco tem, ficando fácil para a aplicação usar sem ficar consultando o banco
 * e também mantém um padrão bem enumerado
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class DomainDataServiceImpl implements DomainDataService {

    private final RoleRepository roleRepository;
    private final JobStatusRepository statusRepository;
    private final ApplicationStageRepository stageRepository;

    @Override
    public List<LookupResponse> getAllApplicationStages() {
        return stageRepository.findAll().stream()
                .map(stage -> LookupResponse.builder()
                        .id(stage.getApplicationStageId())
                        .description(stage.getApplicationStageDescription())
                        .build())
                .toList();
    }

    @Override
    public List<LookupResponse> getAllJobStatuses() {
        return statusRepository.findAll().stream()
                .map(status -> LookupResponse.builder()
                        .id(status.getJobStatusId())
                        .description(status.getJobStatusDescription())
                        .build())
                .toList();
    }

    @Override
    public List<LookupResponse> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(role -> LookupResponse.builder()
                        .id(role.getRoleId())
                        .description(role.getRoleGrantedAuthority())
                        .build())
                .toList();
    }

}