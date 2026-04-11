package br.com.system.rh.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_skills")
public class SkillEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "skill_id")
    private String skillId;

    @Column(name = "skill_name", unique = true)
    private String skillName;

    @OneToMany(mappedBy = "skillEntity")
    private List<ResumeSkillEntity> resumes;
}