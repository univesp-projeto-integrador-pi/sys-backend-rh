package br.com.system.rh.domain.service;

import br.com.system.rh.application.exceptions.BusinessValidationException;
import br.com.system.rh.domain.model.request.UserRequest;
import br.com.system.rh.domain.model.response.UserResponse;

public interface UserAuthService {

    UserResponse register(UserRequest userRequest) throws BusinessValidationException;
    UserResponse authenticate(UserRequest userRequest) throws BusinessValidationException;
}