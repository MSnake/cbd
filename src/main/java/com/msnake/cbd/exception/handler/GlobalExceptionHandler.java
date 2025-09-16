package com.msnake.cbd.exception.handler;

import com.msnake.cbd.model.exception.ExceptionJSONInfo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final static String DEFAULT_USER_MESSAGE = "Во время обработки запроса произошла не предвиденная ошибка";

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionJSONInfo> handleGeneral(Exception ex) {
        ExceptionJSONInfo error = new ExceptionJSONInfo(ex, DEFAULT_USER_MESSAGE);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
