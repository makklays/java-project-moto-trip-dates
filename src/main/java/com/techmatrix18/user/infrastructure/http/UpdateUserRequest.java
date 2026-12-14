package com.techmatrix18.user.infrastructure.http;

import com.techmatrix18.user.domain.model.DatingStatus;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

/**
 * UpdateUserRequest
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 11.12.2026
 */

public record UpdateUserRequest(
        String username,
        String mobile,
        @NotBlank(message = "Nickname is required")
        String nickname,
        String gender,
        LocalDate birthDate,
        String bio,
        DatingStatus datingStatus
) {}

