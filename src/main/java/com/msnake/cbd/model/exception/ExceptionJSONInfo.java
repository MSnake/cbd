package com.msnake.cbd.model.exception;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Представление исключения для передачи в UI
 */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об ошибке")
public class ExceptionJSONInfo {
    @Schema(
            description = "Название класса исключения",
            example = "com.msnake.cbd.exception.ImpossibleOperationException",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String exception;
    @Schema(
            description = "Системное сообщение об ошибке исключения",
            example = "Collect earning operation not available cause earning time has not been reached",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String message;
    @Schema(
            description = "Сообщение об ошибке для пользователя",
            example = "Сбор прибыли недоступен в связи с тем, что время сбора прибыли еще не наступило",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String userMessage;
    @ArraySchema(
            schema = @Schema(implementation = StackTraceElement.class),
            arraySchema = @Schema(description = "Сокращенный стек-трейс исключения. Заполняется в случае возникновения не предвиденной ошибки в процессе работы"),
            minItems = 0
    )
    private StackTraceElement[] stackTrace;

    /**
     * Представление исключения для передачи в UI.
     *
     * @param throwable исключение
     */
    public ExceptionJSONInfo(Throwable throwable) {
        this.message = throwable.getMessage();
        this.exception = throwable.getClass().getName();
        this.stackTrace = throwable.getStackTrace();
    }

    /**
     * Представление исключения для передачи в UI.
     *
     * @param throwable   исключение
     * @param userMessage сообщение для пользователя
     */
    public ExceptionJSONInfo(Throwable throwable, String userMessage) {
        this.message = throwable.getMessage();
        this.exception = throwable.getClass().getName();
        this.stackTrace = throwable.getStackTrace();
        this.userMessage = userMessage;
    }

    /**
     * Представление исключения для передачи в UI.
     *
     * @param throwable      исключение
     * @param userMessage    сообщение для пользователя
     * @param showStackTrace флаг для включения/отключения поля stackTrace
     */
    public ExceptionJSONInfo(Throwable throwable, String userMessage, boolean showStackTrace) {
        this.message = throwable.getMessage();
        this.exception = throwable.getClass().getName();
        if (showStackTrace) {
            this.stackTrace = throwable.getStackTrace();
        }
        this.userMessage = userMessage;
    }
}
