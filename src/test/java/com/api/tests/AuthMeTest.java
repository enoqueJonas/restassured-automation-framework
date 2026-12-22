package com.api.tests;

import com.api.base.Authentication;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.ProfileResponse;
import io.github.cdimascio.dotenv.Dotenv;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class AuthMeTest {

    @Test
    public void retrieveProfileInfoTest(){
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .load();

        Authentication authentication = new Authentication();

        LoginResponse loginResponse = authentication.login(new LoginRequest(dotenv.get("API_EMAIL"), dotenv.get("API_PASSWORD"))).as(LoginResponse.class);
        HashMap<String, String> tokenInfo = new HashMap<>();
        tokenInfo.put("tokenType",loginResponse.getData().getTokenType());
        tokenInfo.put("token", loginResponse.getData().getAccessToken());
        ProfileResponse profileResponse = authentication.authMe(tokenInfo).as(ProfileResponse.class);

        System.out.println(profileResponse.getData().getEmail());
    }
}
