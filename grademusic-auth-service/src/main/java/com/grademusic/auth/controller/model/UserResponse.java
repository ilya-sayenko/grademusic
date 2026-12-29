package com.grademusic.auth.controller.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public record UserResponse(

        UUID id,

        String username,

        String email,

        OffsetDateTime createDate
) {
}
