package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.JobApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplicationEntity, String> {

    boolean existsByCandidateEntityCandidateIdAndPositionJobPositionId(String candidateId, String positionId);
    List<JobApplicationEntity> findByPositionJobPositionId(String positionId);
    List<JobApplicationEntity> findByCandidateEntityCandidateId(String candidateId);
}
