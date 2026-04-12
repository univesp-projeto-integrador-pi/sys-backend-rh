package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.ProfessionalExperienceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessionalExperienceRepository extends JpaRepository<ProfessionalExperienceEntity, String> {
}
