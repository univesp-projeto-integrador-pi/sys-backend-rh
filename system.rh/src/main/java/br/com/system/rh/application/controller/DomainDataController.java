package br.com.system.rh.application.controller;

import br.com.system.rh.application.controller.response.LookupResponse;
import br.com.system.rh.domain.service.DomainDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/domain-data")
public class DomainDataController {

    private final DomainDataService domainDataService;

    @GetMapping("/application-stages")
    public ResponseEntity<List<LookupResponse>> getStages() {
        return ResponseEntity.ok(domainDataService.getAllApplicationStages());
    }

    @GetMapping("/job-status")
    public ResponseEntity<List<LookupResponse>> getStatuses() {
        return ResponseEntity.ok(domainDataService.getAllJobStatuses());
    }

    @GetMapping("/roles")
    public ResponseEntity<List<LookupResponse>> getRoles() {
        return ResponseEntity.ok(domainDataService.getAllRoles());
    }
}