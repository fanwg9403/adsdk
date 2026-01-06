package com.wishfox.foxsdk.ad.data.model;

/**
 * 主要功能:
 *
 * @Description:
 * @author: 范为广
 * @date: 2025年12月26日 15:52
 */
public class FoxSdkBaseResponse<T> {
    private int code;
    private String msg;
    private T data;

    public FoxSdkBaseResponse() {}

    public FoxSdkBaseResponse(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public boolean isSuccess() {
        return code == 200 || code == 0;
    }
}
