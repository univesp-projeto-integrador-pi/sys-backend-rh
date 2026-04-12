package br.com.system.rh.domain.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

/**
 * Classe utilitária para formatação de LocalDateTime
 * Padrão: dia-mês-ano hora:minuto (dd-MM-yyyy HH:mm)
 */
public final class LocalDateTimeUtil {

    // Formato padrão: dia-mês-ano hora:minuto
    public static final String DEFAULT_PATTERN = "dd-MM-yyyy HH:mm";

    // Formato alternativo com segundos
    public static final String WITH_SECONDS_PATTERN = "dd-MM-yyyy HH:mm:ss";

    // Formato para arquivos/nomes (sem espaços)
    public static final String FILE_PATTERN = "dd-MM-yyyy_HH-mm";

    private static final DateTimeFormatter DEFAULT_FORMATTER =
            DateTimeFormatter.ofPattern(DEFAULT_PATTERN);

    private static final DateTimeFormatter WITH_SECONDS_FORMATTER =
            DateTimeFormatter.ofPattern(WITH_SECONDS_PATTERN);

    private static final DateTimeFormatter FILE_FORMATTER =
            DateTimeFormatter.ofPattern(FILE_PATTERN);

    // Construtor privado para evitar instanciação
    private LocalDateTimeUtil() {
        throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
    }

    /**
     * Formata LocalDateTime para string no padrão padrão (dd-MM-yyyy HH:mm)
     * @param dateTime LocalDateTime a ser formatado
     * @return String formatada ou null se dateTime for null
     */
    public static String format(LocalDateTime dateTime) {
        return Optional.ofNullable(dateTime)
                .map(DEFAULT_FORMATTER::format)
                .orElse(null);
    }

    /**
     * Formata LocalDateTime para string com padrão personalizado
     * @param dateTime LocalDateTime a ser formatado
     * @param pattern Padrão de formatação
     * @return String formatada ou null se dateTime for null
     */
    public static String format(LocalDateTime dateTime, String pattern) {
        if (dateTime == null || pattern == null || pattern.isEmpty()) {
            return null;
        }
        try {
            return dateTime.format(DateTimeFormatter.ofPattern(pattern));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Padrão de formatação inválido: " + pattern, e);
        }
    }

    /**
     * Formata LocalDateTime para string com segundos (dd-MM-yyyy HH:mm:ss)
     * @param dateTime LocalDateTime a ser formatado
     * @return String formatada ou null se dateTime for null
     */
    public static String formatWithSeconds(LocalDateTime dateTime) {
        return Optional.ofNullable(dateTime)
                .map(WITH_SECONDS_FORMATTER::format)
                .orElse(null);
    }

    /**
     * Formata LocalDateTime para string para uso em nomes de arquivo
     * @param dateTime LocalDateTime a ser formatado
     * @return String formatada ou null se dateTime for null
     */
    public static String formatForFile(LocalDateTime dateTime) {
        return Optional.ofNullable(dateTime)
                .map(FILE_FORMATTER::format)
                .orElse(null);
    }

    /**
     * Converte string para LocalDateTime usando o padrão padrão
     * @param dateTimeStr String no formato dd-MM-yyyy HH:mm
     * @return LocalDateTime ou null se string for null ou vazia
     * @throws DateTimeParseException se formato for inválido
     */
    public static LocalDateTime parse(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDateTime.parse(dateTimeStr, DEFAULT_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new DateTimeParseException(
                    "Formato inválido. Use o padrão: " + DEFAULT_PATTERN,
                    dateTimeStr,
                    e.getErrorIndex(),
                    e
            );
        }
    }

    /**
     * Converte string para LocalDateTime usando padrão personalizado
     * @param dateTimeStr String a ser convertida
     * @param pattern Padrão de formatação
     * @return LocalDateTime ou null se string for null ou vazia
     */
    public static LocalDateTime parse(String dateTimeStr, String pattern) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty() || pattern == null) {
            return null;
        }
        try {
            return LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ofPattern(pattern));
        } catch (DateTimeParseException e) {
            throw new DateTimeParseException(
                    "Formato inválido. Use o padrão: " + pattern,
                    dateTimeStr,
                    e.getErrorIndex(),
                    e
            );
        }
    }

    /**
     * Verifica se uma string está no formato padrão válido
     * @param dateTimeStr String a ser validada
     * @return true se válida, false caso contrário
     */
    public static boolean isValid(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty()) {
            return false;
        }
        try {
            LocalDateTime.parse(dateTimeStr, DEFAULT_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Obtém o formatador padrão
     * @return DateTimeFormatter padrão
     */
    public static DateTimeFormatter getDefaultFormatter() {
        return DEFAULT_FORMATTER;
    }
}