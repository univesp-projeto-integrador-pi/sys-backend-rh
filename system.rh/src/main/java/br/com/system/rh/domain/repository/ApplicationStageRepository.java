package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.status.ApplicationStageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationStageRepository extends JpaRepository<ApplicationStageEntity, Long> {
}
