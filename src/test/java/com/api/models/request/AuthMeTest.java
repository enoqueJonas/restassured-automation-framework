package com.api.models.request;

import com.api.base.Authentication;
import com.api.models.response.LoginResponse;
import com.api.models.response.ProfileResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class AuthMeTest {

    @Test
    public void retrieveProfileInfoTest(){
        Authentication authentication = new Authentication();

        LoginResponse loginResponse = authentication.login(new LoginRequest("qa@demo.io", "Password123")).as(LoginResponse.class);
        HashMap<String, String> tokenInfo = new HashMap<>();
        tokenInfo.put("tokenType",loginResponse.getData().getTokenType());
        tokenInfo.put("token", loginResponse.getData().getAccessToken());
        ProfileResponse profileResponse = authentication.authMe(tokenInfo).as(ProfileResponse.class);

        System.out.println(profileResponse.getData().getEmail());
    }
}
