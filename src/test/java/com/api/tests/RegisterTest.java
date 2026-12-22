package com.api.tests;

import com.api.base.Authentication;
import com.api.models.request.RegisterRequest;
import com.api.models.response.RegisterResponse;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class RegisterTest {

    @Test(groups = {"mutating", "regression"})
    public void registrationTest(){
        RegisterRequest registerRequest = new RegisterRequest.Builder().name("enoque")
                .email("enoque@gmail.com")
                .password("secret$").build();

        Authentication authentication = new Authentication();
        RegisterResponse registerResponse = authentication.register(registerRequest).as(RegisterResponse.class);
        System.out.println(registerResponse.getData().getEmail());
    }
}
