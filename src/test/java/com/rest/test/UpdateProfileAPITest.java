package com.rest.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.rest.models.request.LoginRequest;
import com.rest.models.request.ProfileRequest;
import com.rest.models.response.LoginResponse;
import com.rest.models.response.UserProfileResponse;
import com.rest.services.AuthService;
import com.rest.services.UsersProfileManagementService;

import io.restassured.response.Response;

public class UpdateProfileAPITest {

    @Test(description = "Verify that if Udate Profile API is working")
    public void updateProfileTest(){

        AuthService authService = new AuthService();
        Response response = authService.login(new LoginRequest("restapi123", "restapi123"));
        LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println(response.asPrettyString());

        System.out.println("-------------------------------------------------------");

        UsersProfileManagementService userProfileManagementService = new UsersProfileManagementService();
        response = userProfileManagementService.getProfile(loginResponse.getToken());
        System.out.println(response.asPrettyString());

        UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
        Assert.assertEquals(userProfileResponse.getUsername(),"restapi123");

        System.out.println("-------------------------------------------------------");

        ProfileRequest profileRequest = new ProfileRequest.Builder()
        .firstName("REST")
        .lastName("Assured")
        .email("restassured123@gmail.com")
        .mobileNumber("1234567890")
        .build();

        response = userProfileManagementService.updateProfile(loginResponse.getToken(), profileRequest);
        System.out.println(response.asPrettyString());
        
    }
    
}
