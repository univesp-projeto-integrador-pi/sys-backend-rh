package br.com.system.rh.domain.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_candidate")
public class CandidateEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "candidate_id", nullable = false, updatable = false)
    private String candidateId;

    @Column(name = "full_name", nullable = false, updatable = false)
    private String fullName;

    @Column(name = "candidate_email", nullable = false, updatable = false)
    private String candidateEmail;

    @Column(name = "candidate_phone", nullable = false, updatable = false)
    private String candidatePhone;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false, updatable = false)
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at", nullable = false, updatable = false)
    private LocalDateTime deletedAt;

    @OneToOne(mappedBy = "candidateEntity")
    private ResumeEntity resumeEntity;

    @OneToMany(mappedBy = "candidateEntity")
    private List<JobApplicationEntity> applications;

    @OneToOne(mappedBy = "candidateEntity")
    private InternalProfileEntity internalProfileEntity;
}