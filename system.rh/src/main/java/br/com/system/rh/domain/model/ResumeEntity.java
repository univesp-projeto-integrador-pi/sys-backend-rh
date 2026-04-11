package br.com.system.rh.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "resumes")
@Getter
@Setter
@NoArgsConstructor
public class ResumeEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "resume_id", nullable = false, updatable = false)
    private String resumeId;

    @Column(name = "summary")
    private String summary;

    @Column(name = "file_url")
    private String fileUrl;

    @Column(name = "raw_text")
    private String rawText;

    @OneToOne
    @JoinColumn(name = "candidate_id", unique = true)
    private CandidateEntity candidateEntity;

    @OneToMany(mappedBy = "resumeEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EducationEntity> educations;

    @OneToMany(mappedBy = "resumeEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProfessionalExperienceEntity> experiences;

    @OneToMany(mappedBy = "resumeEntity", cascade = CascadeType.ALL)
    private List<ResumeSkillEntity> skills;
}
