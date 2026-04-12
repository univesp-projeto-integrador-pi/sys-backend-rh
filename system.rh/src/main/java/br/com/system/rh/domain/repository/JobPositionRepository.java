package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.JobPositionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobPositionRepository extends JpaRepository<JobPositionEntity, String> {

    Page<JobPositionEntity> findByDepartmentEntityDepartmentId(String departmentId, Pageable pageable);
}
