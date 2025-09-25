package com.msnake.cbd.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

@Getter
@Setter
public class CbdException extends RuntimeException {

    private String userMessage;

    public CbdException(@NonNull String message) {
        super(message);
    }

    public CbdException(@NonNull String message, @NonNull String userMessage) {
        super(message);
        this.userMessage = userMessage;
    }

    public CbdException(@NonNull String message, @NonNull String userMessage, @NonNull Throwable cause) {
        super(message, cause);
        this.userMessage = userMessage;
    }

    public CbdException(@NonNull String message, @Nullable Throwable cause) {
        super(message, cause);
    }
}
