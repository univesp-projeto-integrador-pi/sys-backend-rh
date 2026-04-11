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
@Table(name = "tb_status")
public class JobStatusEntity implements Serializable {

    @Id
    @Column(name = "job_status_id")
    private Long jobStatusId;

    @Column(name = "job_status_description")
    private String jobStatusDescription;

}
