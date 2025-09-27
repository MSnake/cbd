package com.msnake.cbd.exception.handler;

import com.msnake.cbd.exception.BadRequestException;
import com.msnake.cbd.exception.CbdException;
import com.msnake.cbd.exception.ImpossibleOperationException;
import com.msnake.cbd.exception.NotFoundException;
import com.msnake.cbd.model.exception.ExceptionJSONInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private final static String DEFAULT_USER_MESSAGE = "Во время обработки запроса произошла не предвиденная ошибка";

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ExceptionJSONInfo> handleNotFound(NotFoundException ex) {
        ExceptionJSONInfo error = new ExceptionJSONInfo(ex, ex.getUserMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ExceptionJSONInfo> handleBadRequest(BadRequestException ex) {
        ExceptionJSONInfo error = new ExceptionJSONInfo(ex, ex.getUserMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(ImpossibleOperationException.class)
    public ResponseEntity<ExceptionJSONInfo> handleImpossibleOperation(ImpossibleOperationException ex) {
        ExceptionJSONInfo error = new ExceptionJSONInfo(ex, ex.getUserMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(CbdException.class)
    public ResponseEntity<ExceptionJSONInfo> handleCbd(CbdException ex) {
        log.error("Unexpected exception. Message: " + ex.getMessage(), ex);
        ExceptionJSONInfo error = new ExceptionJSONInfo(ex, ex.getUserMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionJSONInfo> handleGeneral(Exception ex) {
        log.error("Unexpected exception. Message: " + ex.getMessage(), ex);
        ExceptionJSONInfo error = new ExceptionJSONInfo(ex, DEFAULT_USER_MESSAGE);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
