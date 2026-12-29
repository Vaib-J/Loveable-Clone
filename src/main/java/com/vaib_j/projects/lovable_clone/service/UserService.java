package com.vaib_j.projects.lovable_clone.service;

import com.vaib_j.projects.lovable_clone.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
