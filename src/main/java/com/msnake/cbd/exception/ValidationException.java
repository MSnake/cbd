package com.msnake.cbd.exception;

import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

public class ValidationException extends CbdException {

    public ValidationException(@NonNull String message) {
        super(message);
    }

    public ValidationException(@NonNull String message, @NonNull String userMessage) {
        super(message, userMessage);
    }

    public ValidationException(@NonNull String message, @Nullable Throwable cause) {
        super(message, cause);
    }
}
