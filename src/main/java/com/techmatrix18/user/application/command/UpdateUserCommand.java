package com.techmatrix18.user.application.command;

import java.time.LocalDate;

/**
 * UpdateUserCommand
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 11.12.2026
 */

public record UpdateUserCommand(
        Long userId,
        String username,
        String mobile,
        String nickname,
        String gender,
        LocalDate birthDate,
        String bio,
        String datingStatus
) {}

