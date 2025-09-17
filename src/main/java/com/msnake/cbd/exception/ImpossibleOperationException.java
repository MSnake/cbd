package com.msnake.cbd.exception;

import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

public class ImpossibleOperationException extends CbdException {

    public ImpossibleOperationException(@NonNull String message) {
        super(message);
    }

    public ImpossibleOperationException(@NonNull String message, @NonNull String userMessage) {
        super(message, userMessage);
    }

    public ImpossibleOperationException(@NonNull String message, @Nullable Throwable cause) {
        super(message, cause);
    }
}
