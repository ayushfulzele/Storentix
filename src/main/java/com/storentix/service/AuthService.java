package com.storentix.service;

import com.storentix.payload.AuthenticationResult;
import com.storentix.payload.UserResponse;
import com.storentix.security.request.LoginRequest;
import com.storentix.security.request.SignupRequest;
import com.storentix.security.response.MessageResponse;
import com.storentix.security.response.UserInfoResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface AuthService {

    AuthenticationResult login(LoginRequest loginRequest);

    ResponseEntity<MessageResponse> register(SignupRequest signUpRequest);

    UserInfoResponse getCurrentUserDetails(Authentication authentication);

    ResponseCookie logoutUser();

    UserResponse getAllSellers(Pageable pageable);
}
