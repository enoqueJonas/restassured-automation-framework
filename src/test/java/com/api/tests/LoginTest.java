package com.api.tests;

import com.api.base.Authentication;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import io.restassured.response.Response;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import io.github.cdimascio.dotenv.Dotenv;

@Listeners(com.api.listeners.TestListener.class)
public class LoginTest {

    @Test
    public void LoginTest() {
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        Authentication authService = new Authentication();
        LoginRequest loginRequest = new LoginRequest(dotenv.get("API_EMAIL"), dotenv.get("API_PASSWORD"));
        Response response = authService.login(loginRequest);

       response.prettyPrint();
        LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println("Meta: "+loginResponse.getMeta().getRequestId());
    }
}
