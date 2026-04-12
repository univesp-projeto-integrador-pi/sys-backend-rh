package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.CandidateEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CandidateRepository extends JpaRepository<CandidateEntity, String> {

    Optional<CandidateEntity> findByCandidateIdAndDeletedAtIsNull(String candidateId);

    Page<CandidateEntity> findAllByDeletedAtIsNull(Pageable pageable);
}
