package com.msnake.cbd.utils.validator;

public interface DefaultPayloadValidator<T> {
    void validate(T data);
}