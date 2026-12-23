package com.paperreader.common;

import lombok.Data;

/**
 * 统一响应结构：所有接口都返回 { code, message, data }
 * code = 0 表示成功，非 0 表示业务错误（对应 GlobalExceptionHandler）
 */
@Data
public class Result<T> {
    private int code;
    private String message;
    private T data;

    public static <T> Result<T> ok() {
        return ok(null);
    }

    public static <T> Result<T> ok(T data) {
        Result<T> r = new Result<>();
        r.code = 0;
        r.message = "success";
        r.data = data;
        return r;
    }

    public static <T> Result<T> error(int code, String message) {
        Result<T> r = new Result<>();
        r.code = code;
        r.message = message;
        return r;
    }
}
