package com.api.models.response;

public class ProfileResponse {
    private ProfileData data;
    private Meta meta;

    public ProfileResponse(){}

    public ProfileData getData() {
        return data;
    }

    public void setData(ProfileData data) {
        this.data = data;
    }

    public Meta getMeta() {
        return meta;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }
}
