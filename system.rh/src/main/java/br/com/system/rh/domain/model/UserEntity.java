package br.com.system.rh.domain.model;

import br.com.system.rh.domain.model.session.RefreshTokenEntity;
import br.com.system.rh.domain.model.session.RoleEntity;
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
@Table(name = "tb_user")
public class UserEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id")
    private String userId;

    @Column(name = "username")
    private String username;

    @Column(name = "user_email", unique = true)
    private String userEmail;

    @Column(name = "hash_password")
    private String hashPassword;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private RoleEntity role;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "author")
    private List<InternalNoteEntity> notes;

    @OneToMany(mappedBy = "userEntity", cascade = CascadeType.ALL)
    private List<RefreshTokenEntity> refreshToken;
}