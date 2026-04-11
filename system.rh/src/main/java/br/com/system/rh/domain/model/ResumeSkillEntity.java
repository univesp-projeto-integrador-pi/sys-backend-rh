package br.com.system.rh.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "resume_skills")
@Getter
@Setter
@NoArgsConstructor
@IdClass(ResumeSkillId.class)
public class ResumeSkillEntity implements Serializable {

    @Id
    private String resumeId;
    @Id 
    private String skillId;

    @ManyToOne
    @MapsId("resumeId") @JoinColumn(name = "resume_id")
    private ResumeEntity resumeEntity;

    @ManyToOne @MapsId("skillId") @JoinColumn(name = "skill_id")
    private SkillEntity skillEntity;
}
