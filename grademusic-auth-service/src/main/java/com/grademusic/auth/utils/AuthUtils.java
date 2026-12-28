package com.grademusic.auth.utils;

import com.grademusic.auth.entity.User;
import lombok.experimental.UtilityClass;
import org.springframework.security.core.Authentication;

@UtilityClass
public class AuthUtils {

    public static User extractUser(Authentication authentication) {
        return (User) authentication.getPrincipal();
    }
}
