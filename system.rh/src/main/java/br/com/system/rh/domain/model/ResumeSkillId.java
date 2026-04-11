package br.com.system.rh.domain.model;

import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResumeSkillId implements Serializable {

    private String resumeId;
    private String skillId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ResumeSkillId that = (ResumeSkillId) o;
        return Objects.equals(resumeId, that.resumeId) &&
                Objects.equals(skillId, that.skillId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resumeId, skillId);
    }
}