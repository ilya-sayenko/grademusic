package com.grademusic.auth.service;

import com.grademusic.auth.entity.RefreshToken;
import com.grademusic.auth.entity.User;

import java.util.UUID;

public interface RefreshTokenService {

    RefreshToken createRefreshToken(User user);

    RefreshToken verifyRefreshToken(String refreshToken);

    void deleteRefreshTokenByUserId(UUID userId);

    void deleteRefreshToken(String token);
}
