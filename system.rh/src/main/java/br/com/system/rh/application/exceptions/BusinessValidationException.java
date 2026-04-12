package br.com.system.rh.application.exceptions;

import br.com.system.rh.application.controller.response.StandardErrorResponse;

public class BusinessValidationException extends RuntimeException {

    private transient StandardErrorResponse errorResponse;

    public BusinessValidationException(String message) {
        super(message);
    }

    public BusinessValidationException(StandardErrorResponse standardErrorResponse) {
        super(standardErrorResponse.getDetail());
        this.errorResponse = standardErrorResponse;
    }

    public StandardErrorResponse getErrorResponse() {
        return errorResponse;
    }
}
