package br.com.system.rh.domain.validation;

import br.com.system.rh.application.exceptions.BusinessValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Slf4j
@Component
public class EmailValidator {

    private static final String ERROR_EMAIL = "Erro. Email inválido";
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^-]+(?:\\.[a-zA-Z0-9_!#$%&'*+/=?`{|}~^-]+)*@" + "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$";

    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public void validate(String email) {
        if (isNullOrEmpty(email)) {
            log.error(ERROR_EMAIL);
            throw new BusinessValidationException(email);
        }

        String trimmedEmail = email.trim();

        if (hasInvalidStructure(trimmedEmail)) {
            log.error(ERROR_EMAIL);
            throw new BusinessValidationException(email);
        }

        if (!matchesPattern(trimmedEmail)) {
            log.error(ERROR_EMAIL);
            throw new BusinessValidationException(email);
        }
    }

    private boolean isNullOrEmpty(String email) {
        return email == null || email.trim().isEmpty();
    }

    private boolean hasInvalidStructure(String email) {
        return email.contains("@.") ||
                email.endsWith(".") ||
                email.startsWith(".") ||
                email.indexOf('@') < 1;
    }

    private boolean matchesPattern(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }
}
