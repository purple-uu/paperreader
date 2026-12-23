package com.paperreader.common;

/**
 * 业务异常：service/controller 主动抛出，由 GlobalExceptionHandler 统一转成 Result
 */
public class BusinessException extends RuntimeException {
    private final int code;

    public BusinessException(String message) {
        this(400, message);
    }

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
