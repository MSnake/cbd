package com.msnake.cbd.exception;

import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

public class CbdException extends RuntimeException {

    public CbdException(@NonNull String message) {
        super(message);
    }

    public CbdException(@NonNull String message, @Nullable Throwable cause) {
        super(message, cause);
    }
}
