package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.InternalProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternalProfileRepository extends JpaRepository<InternalProfileEntity, String> {

    List<InternalProfileEntity> findByManagerInternalProfileId(String managerId);
}
