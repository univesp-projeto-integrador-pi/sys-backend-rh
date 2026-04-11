package br.com.system.rh.domain.model;

import br.com.system.rh.domain.model.status.ApplicationStageEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_job_applications")
public class JobApplicationEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "job_application_id")
    private String jobApplicationId;

    @ManyToOne
    @JoinColumn(name = "current_stage_id")
    private ApplicationStageEntity currentStage;

    @CreationTimestamp
    @Column(name = "applied_at")
    private LocalDateTime appliedAt;

    @ManyToOne
    @JoinColumn(name = "candidate_id")
    private CandidateEntity candidateEntity;

    @ManyToOne
    @JoinColumn(name = "position_id")
    private JobPositionEntity position;

}