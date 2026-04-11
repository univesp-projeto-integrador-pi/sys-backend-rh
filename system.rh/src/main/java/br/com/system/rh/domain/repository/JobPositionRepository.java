package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.JobPositionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobPositionRepository extends JpaRepository<JobPositionEntity, String> {
}
