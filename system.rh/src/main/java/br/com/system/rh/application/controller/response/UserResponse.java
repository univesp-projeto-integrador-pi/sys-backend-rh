package br.com.system.rh.application.controller.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserResponse {

    private String userId;
    private String username;
    private String userEmail;
    private String token;
    private String messageDetail;
    private String roleGrantedAuthority;
    private String createdAt;
    private String updatedAt;

}
