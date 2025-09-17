package com.msnake.cbd.exception;

import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

public class NotFoundException extends CbdException {

    public NotFoundException(@NonNull String message) {
        super(message);
    }

    public NotFoundException(@NonNull String message, @NonNull String userMessage) {
        super(message, userMessage);
    }

    public NotFoundException(@NonNull String message, @Nullable Throwable cause) {
        super(message, cause);
    }
}
