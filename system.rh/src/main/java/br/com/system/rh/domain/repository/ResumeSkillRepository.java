package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.ResumeSkillEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResumeSkillRepository extends JpaRepository<ResumeSkillEntity, String> {
}
