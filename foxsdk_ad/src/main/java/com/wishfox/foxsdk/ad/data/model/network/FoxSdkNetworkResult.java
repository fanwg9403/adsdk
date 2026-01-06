package com.wishfox.foxsdk.ad.data.model.network;

/**
 * 主要功能:
 *
 * @Description:
 * @author: 范为广
 * @date: 2025年12月26日 15:53
 */
public class FoxSdkNetworkResult<T> {
    private final ResultType type;
    private final T data;
    private final String message;
    private final String error;
    private final int code;
    private final Throwable throwable;

    private FoxSdkNetworkResult(ResultType type, T data, String message, String error,
                                int code, Throwable throwable) {
        this.type = type;
        this.data = data;
        this.message = message;
        this.error = error;
        this.code = code;
        this.throwable = throwable;
    }

    // Static factory methods
    public static <T> FoxSdkNetworkResult<T> success(T data, String message) {
        return new FoxSdkNetworkResult<>(ResultType.SUCCESS, data, message, null, 0, null);
    }

    public static <T> FoxSdkNetworkResult<T> error(String error, int code, Throwable throwable) {
        return new FoxSdkNetworkResult<>(ResultType.ERROR, null, null, error, code, throwable);
    }

    public static <T> FoxSdkNetworkResult<T> error(String error, int code) {
        return error(error, code, null);
    }

    public static <T> FoxSdkNetworkResult<T> empty(String message) {
        return new FoxSdkNetworkResult<>(ResultType.EMPTY, null, message, null, 0, null);
    }

    public static <T> FoxSdkNetworkResult<T> empty(String message, int code) {
        return new FoxSdkNetworkResult<>(ResultType.EMPTY, null, message, null, code, null);
    }

    // Getters
    public ResultType getType() { return type; }
    public T getData() { return data; }
    public String getMessage() { return message; }
    public String getError() { return error; }
    public int getCode() { return code; }
    public Throwable getThrowable() { return throwable; }

    // Type check methods
    public boolean isSuccess() { return type == ResultType.SUCCESS; }
    public boolean isError() { return type == ResultType.ERROR; }
    public boolean isEmpty() { return type == ResultType.EMPTY; }

    public enum ResultType {
        SUCCESS, ERROR, EMPTY
    }
}
