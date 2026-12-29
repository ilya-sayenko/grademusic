package com.grademusic.auth.service;

import com.grademusic.auth.entity.User;
import com.grademusic.auth.exception.UserNotFoundException;
import com.grademusic.auth.repository.UserRepository;
import org.instancio.Instancio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void shouldCreate() {
        User user = Instancio.create(User.class);
        when(userRepository.save(any(User.class))).thenReturn(user);

        assertDoesNotThrow(() -> userService.create(user));
    }

    @Test
    void shouldFindById() {
        User user = Instancio.create(User.class);
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));

        assertThat(userService.findById(user.getId()))
                .usingRecursiveComparison()
                .isEqualTo(user);
    }

    @Test
    void shouldThrowsWhenNotExistsById() {
        UUID userId = UUID.randomUUID();
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.findById(userId));
    }

    @Test
    void findByUsername() {
        User user = Instancio.create(User.class);
        when(userRepository.findByUsername(user.getUsername())).thenReturn(Optional.of(user));

        assertThat(userService.findByUsername(user.getUsername()))
                .usingRecursiveComparison()
                .isEqualTo(user);
    }

    @Test
    void shouldThrowsWhenNotExistsByUsername() {
        String username = Instancio.create(String.class);
        when(userRepository.findByUsername(username)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.findByUsername(username));
    }
}