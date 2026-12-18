package com.api.base;

import com.api.models.request.LoginRequest;
import com.api.models.request.RegisterRequest;
import io.restassured.response.Response;

import java.util.Map;

public class Authentication extends BaseService{

    private static final String BASE_PATH = "v1/auth/";


    public Response login(LoginRequest payload) {
        return postRequest(payload, BASE_PATH + "login");
    }

    public Response register(RegisterRequest payload) {return postRequest(payload, BASE_PATH + "register");}

    public Response authMe(Map<String, String> tokenInfo){
        String tokenType = tokenInfo.get("tokenType");
        String token = tokenInfo.get("token");
        return getRequest(tokenType, token, BASE_PATH + "me");
    }
}
