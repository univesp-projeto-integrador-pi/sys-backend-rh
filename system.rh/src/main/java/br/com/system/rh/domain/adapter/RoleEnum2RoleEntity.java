package br.com.system.rh.domain.adapter;

import br.com.system.rh.domain.model.session.RoleEntity;
import br.com.system.rh.domain.model.enums.RoleEnum;

public class RoleEnum2RoleEntity {

    private RoleEnum2RoleEntity(){
        throw new UnsupportedOperationException("Erro. Classe utilitária, não permite instanciação");
    }

    public static RoleEntity convert(RoleEnum roleEnum){
        return RoleEntity.builder()
                .roleId(roleEnum.getRoleEnumId())
                .roleGrantedAuthority(roleEnum.getRoleGrantedAuthority())
                .build();
    }

}
