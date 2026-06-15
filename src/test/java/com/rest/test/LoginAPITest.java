package com.rest.test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.rest.models.request.LoginRequest;
import com.rest.models.response.LoginResponse;
import com.rest.services.AuthService;

import io.restassured.response.Response;

@Listeners(listeners.TestListener.class)
public class LoginAPITest {

    @Test(description = "Verify if the Login page is working")
    public void loginTest(){

        LoginRequest loginRequest = new LoginRequest("restapi123", "restapi123");
        AuthService authService = new AuthService();
        Response response = authService.login(loginRequest);

        LoginResponse loginResponse = response.as(LoginResponse.class);

        System.out.println(response.asPrettyString());
        System.out.println(loginResponse.getToken());
        System.out.println(loginResponse.getEmail());
        System.out.println(loginResponse.getId());

        Assert.assertTrue(loginResponse.getToken() != null);
        Assert.assertEquals(loginResponse.getEmail(), "restassured123@gmail.com");
        Assert.assertEquals(loginResponse.getId(), 5457);
    }
}
