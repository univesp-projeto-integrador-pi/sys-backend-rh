package br.com.system.rh.application.exceptions;

import br.com.system.rh.domain.model.response.StandardErrorResponse;

public class BusinessValidationException extends RuntimeException {

    public BusinessValidationException(String message) {
        super(message);
    }

    public BusinessValidationException(StandardErrorResponse standardErrorResponse) {
    }
}
