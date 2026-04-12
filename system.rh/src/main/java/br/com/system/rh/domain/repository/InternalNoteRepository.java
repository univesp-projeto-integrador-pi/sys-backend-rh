package br.com.system.rh.domain.repository;

import br.com.system.rh.domain.model.InternalNoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InternalNoteRepository extends JpaRepository<InternalNoteEntity, String> {
}
