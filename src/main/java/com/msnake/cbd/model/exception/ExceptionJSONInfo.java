package com.msnake.cbd.model.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Представление исключения для передачи в UI.
 */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об ошибке")
public class ExceptionJSONInfo {
    /**
     * Класс исключения.
     */
    private String exception;
    /**
     * Сообщение об ошибке исключения.
     */
    private String message;
    /**
     * Сообщение об ошибке для пользователя.
     */
    private String userMessage;
    /**
     * Сокращенный стек исключения
     */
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
