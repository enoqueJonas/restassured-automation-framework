package com.api.models.response;


public class LoginResponse {

    private LoginData data;
    private Meta meta;

    public LoginResponse() {
    }

    public LoginData getData() {
        return data;
    }

    public void setData(LoginData data) {
        this.data = data;
    }

    public Meta getMeta() {
        return meta;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }
}