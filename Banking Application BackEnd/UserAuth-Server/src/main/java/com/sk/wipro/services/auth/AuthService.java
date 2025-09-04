package com.sk.wipro.services.auth;

import com.sk.wipro.dto.SignupRequest;
import com.sk.wipro.dto.UserDto;

public interface AuthService 
{

	UserDto signupUser(SignupRequest signupRequest);
	boolean hasUserWithEmail(String email);
}
