package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.status.JobStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobStatusRepository extends JpaRepository<JobStatusEntity, Long> {
}
