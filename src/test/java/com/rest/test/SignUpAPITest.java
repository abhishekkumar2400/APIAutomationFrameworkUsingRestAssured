package com.rest.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.rest.models.request.SignUpRequest;
import com.rest.services.AuthService;

import io.restassured.response.Response;

public class SignUpAPITest {

    @Test(description = "Verify if SignUp API is working")
    public void signUpTest(){

        SignUpRequest signUpRequest = new SignUpRequest.Builder()
        .userName("restapi123")
        .password("restapi123")
        .email("restapi@gmail.com")
        .firstName("Rest")
        .lastName("Api")
        .mobileNumber("9876543210")
        .build();

        AuthService authService = new AuthService();
        Response response = authService.signup(signUpRequest);
        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.asPrettyString(), "User registered successfully!");
        Assert.assertEquals(response.statusCode(), 200);
    }
    
}
