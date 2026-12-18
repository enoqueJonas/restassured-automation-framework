package com.api.models.response;

public class RegisterResponse {
    private RegisterData data;
    private Meta meta;

    public RegisterResponse(){}

    public RegisterResponse(RegisterData data, Meta meta) {
        this.data = data;
        this.meta = meta;
    }

    public RegisterData getData() {
        return data;
    }

    public void setData(RegisterData data) {
        this.data = data;
    }

    public Meta getMeta() {
        return meta;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }
}
