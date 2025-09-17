package com.msnake.cbd.exception;

import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

public class BadRequestException extends CbdException {

    public BadRequestException(@NonNull String message) {
        super(message);
    }

    public BadRequestException(@NonNull String message, @NonNull String userMessage) {
        super(message, userMessage);
    }

    public BadRequestException(@NonNull String message, @Nullable Throwable cause) {
        super(message, cause);
    }
}
