package com.practicefullstack.authify.service;

import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.practicefullstack.authify.entity.UserEntity;
import com.practicefullstack.authify.exception.EmailAlreadyExistsException;
import com.practicefullstack.authify.io.ProfileRequest;
import com.practicefullstack.authify.io.ProfileResponse;
import com.practicefullstack.authify.repository.UserRepository;


@Service
public class ProfileServiceImpl implements ProfileService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfileServiceImpl(UserRepository userRepository,
                              PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public ProfileResponse createProfile(ProfileRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        UserEntity newProfile = convertToUserEntity(request);
        UserEntity savedProfile = userRepository.save(newProfile);
        return convertToProfileResponse(savedProfile);
    }

    private UserEntity convertToUserEntity(ProfileRequest request) {
        return UserEntity.builder()
                .userId(UUID.randomUUID().toString())
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .accountVerified(false)
                .build();
    }
    
    @Override
    public ProfileResponse getProfile(String email) {

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        return convertToProfileResponse(user);
    }

    private ProfileResponse convertToProfileResponse(UserEntity entity) {
        return ProfileResponse.builder()
                .userId(entity.getUserId())
                .name(entity.getName())
                .email(entity.getEmail())
                .accountVerified(entity.getAccountVerified())
                .build();
    }
}


