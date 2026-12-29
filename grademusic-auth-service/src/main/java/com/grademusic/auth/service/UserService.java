package com.grademusic.auth.service;

import com.grademusic.auth.entity.User;

import java.util.UUID;

public interface UserService {

    User create(User user);

    User findById(UUID id);

    User findByUsername(String username);
}
