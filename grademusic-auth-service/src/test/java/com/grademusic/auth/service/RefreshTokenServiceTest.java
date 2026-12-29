package com.grademusic.auth.service;

import com.grademusic.auth.config.JwtProperties;
import com.grademusic.auth.entity.RefreshToken;
import com.grademusic.auth.entity.User;
import com.grademusic.auth.exception.InvalidRefreshTokenException;
import com.grademusic.auth.repository.RefreshTokenRepository;
import org.instancio.Instancio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;

import static org.instancio.Select.field;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RefreshTokenServiceTest {

    @Mock
    private JwtService jwtService;

    @Mock
    private RefreshTokenRepository refreshTokenRepository;

    private final JwtProperties jwtProperties = new JwtProperties("test", Duration.ofMillis(1000), Duration.ofMillis(1000));

    @InjectMocks
    private RefreshTokenServiceImpl refreshTokenService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(refreshTokenService, "jwtConfig", jwtProperties);
    }

    @Test
    void shouldCreateRefreshToken() {
        User user = Instancio.create(User.class);
        when(jwtService.generateRefreshToken(any(User.class))).thenReturn("test");
        refreshTokenService.createRefreshToken(user);

        verify(jwtService, atLeastOnce()).generateRefreshToken(any(User.class));
        verify(refreshTokenRepository, atLeastOnce()).save(any(RefreshToken.class));
    }

    @Test
    void shouldVerifyRefreshToken() {
        RefreshToken refreshToken = Instancio.of(RefreshToken.class)
                .set(field(RefreshToken::getExpireDate), LocalDateTime.now().plusHours(1))
                .create();
        when(refreshTokenRepository.findByToken(anyString())).thenReturn(Optional.of(refreshToken));

        assertDoesNotThrow(() -> refreshTokenService.verifyRefreshToken(refreshToken.getToken()));
    }

    @Test
    void shouldThrowWhileVerifyingRefreshToken() {
        RefreshToken refreshToken = Instancio.of(RefreshToken.class)
                .set(field(RefreshToken::getExpireDate), LocalDateTime.now(ZoneOffset.UTC).minusHours(1))
                .create();
        when(refreshTokenRepository.findByToken(anyString())).thenReturn(Optional.of(refreshToken));
        String token = refreshToken.getToken();

        assertThrows(InvalidRefreshTokenException.class,
                () -> refreshTokenService.verifyRefreshToken(token));
    }

    @Test
    void shouldDeleteRefreshTokenByUserId() {
        UUID userId = UUID.randomUUID();
        refreshTokenService.deleteRefreshTokenByUserId(userId);

        verify(refreshTokenRepository, atLeastOnce()).deleteByUserId(userId);
    }

    @Test
    void shouldDeleteRefreshToken() {
        String refreshToken = "test";
        refreshTokenService.deleteRefreshToken(refreshToken);

        verify(refreshTokenRepository, atLeastOnce()).deleteByToken(refreshToken);
    }
}