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
@Table(name = "internal_profiles")
public class InternalProfileEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "internal_profile_id", nullable = false)
    private String internalProfileId;

    @Column(name = "employee_code", unique = true)
    private String employeeCode;

    @Column(name = "current_job_title")
    private String currentJobTitle;

    @OneToOne
    @JoinColumn(name = "candidate_id", unique = true)
    private CandidateEntity candidateEntity;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private DepartmentEntity departmentEntity;

    // Autorrelacionamento: Gerente
    @ManyToOne
    @JoinColumn(name = "manager_id")
    private InternalProfileEntity manager;

    // Autorrelacionamento: Subordinados
    @OneToMany(mappedBy = "manager_id")
    private List<InternalProfileEntity> subordinates;
}