package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.EducationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EducationRepository extends JpaRepository<EducationEntity, String> {
}
