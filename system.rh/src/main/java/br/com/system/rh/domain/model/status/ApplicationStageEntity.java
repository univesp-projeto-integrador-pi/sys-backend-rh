package br.com.system.rh.domain.model.status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.io.Serializable;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_application")
public class ApplicationStageEntity implements Serializable {

    @Id
    @Column(name = "application_stage_id", nullable = false)
    private Long applicationStageId;

    @Column(name = "application_stage_description")
    private String applicationStageDescription;
}
