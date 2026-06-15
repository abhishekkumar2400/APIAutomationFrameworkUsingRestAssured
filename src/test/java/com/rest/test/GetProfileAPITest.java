package com.rest.test;

import org.testng.annotations.Test;

import com.rest.models.request.LoginRequest;
import com.rest.models.response.LoginResponse;
import com.rest.models.response.UserProfileResponse;
import com.rest.services.AuthService;
import com.rest.services.UsersProfileManagementService;

import io.restassured.response.Response;

public class GetProfileAPITest {

    @Test(description = "Verify that if Get Profile API is working")
    public void getProfileTest(){

        AuthService authService = new AuthService();
        Response response = authService.login(new LoginRequest("restapi123", "restapi123"));
        LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println(loginResponse.getToken());

        UsersProfileManagementService userProfileManagementService = new UsersProfileManagementService();
        response = userProfileManagementService.getProfile(loginResponse.getToken());

        UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
        System.out.println(userProfileResponse.getUsername());

    }
    
}
