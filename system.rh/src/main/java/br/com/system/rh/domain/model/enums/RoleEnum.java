package br.com.system.rh.domain.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RoleEnum {

    ADMIN(1L, "ADMIN"),
    RECRUITER(2L, "RECRUITER"),
    VIEWER(3L, "VIEWER"),
    INTERMEDIATION(4L, "INTERMEDIATION");

    private final Long roleEnumId;
    private final String roleGrantedAuthority;
}
