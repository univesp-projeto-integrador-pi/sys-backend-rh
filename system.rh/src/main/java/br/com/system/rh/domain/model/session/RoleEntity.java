package br.com.system.rh.domain.model.session;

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
@Table(name = "tb_role")
public class RoleEntity implements Serializable {

    @Id
    @Column(name = "role_id")
    private Long roleId;

    @Column(name = "role_granted_authority")
    private String roleGrantedAuthority;
}
