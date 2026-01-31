package com.practicefullstack.authify.service;

import com.practicefullstack.authify.io.ProfileRequest;
import com.practicefullstack.authify.io.ProfileResponse;

public interface ProfileService {
	
	ProfileResponse createProfile(ProfileRequest request);
	ProfileResponse getProfile(String email);
}
