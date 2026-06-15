package com.rest.test;

import org.testng.annotations.Test;

import com.rest.services.AuthService;

import io.restassured.response.Response;

public class ForgotPasswordAPITest {

    @Test(description = "Verify that if the Fogot Password API Working")
    public void forgotPasswordTest(){

        AuthService authService = new AuthService();
        Response response = authService.forgotPassword("restapi@gmail.com");
        System.out.println(response.asPrettyString());
    }
    
}
