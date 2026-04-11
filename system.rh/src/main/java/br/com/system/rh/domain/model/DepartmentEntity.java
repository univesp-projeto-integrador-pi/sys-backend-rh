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
@Table(name = "tb_department")
public class DepartmentEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "department_id")
    private String departmentId;

    @Column(name = "department_name", unique = true)
    private String departmentName;

    @OneToMany(mappedBy = "departmentEntity")
    private List<InternalProfileEntity> internalProfiles;

    @OneToMany(mappedBy = "departmentEntity")
    private List<JobPositionEntity> positions;
}
