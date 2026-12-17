package com.techmatrix18.user.infrastructure.http;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.List;
import com.techmatrix18.user.domain.model.DatingStatus;
import com.techmatrix18.user.domain.model.Gender;
import com.techmatrix18.user.domain.model.LookingForGender;
import com.techmatrix18.user.domain.model.MotoRole;
import jakarta.validation.constraints.*;

/**
 * UpdateUserRequest
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 11.12.2026
 */

public record UpdateUserRequest(
        @Size(min = 3, max = 255, message = "Username must be between 3 and 255 characters")
        String username,

        @Size(max = 20, message = "Mobile number must not exceed 20 characters")
        String mobile,

        @Size(max = 10, message = "Country code must not exceed 10 characters")
        String countryCode,

        @Size(max = 100, message = "City must not exceed 100 characters")
        String city,

        @Size(max = 10, message = "App language must not exceed 10 characters")
        String appLanguage,

        List<String> languages,

        @NotBlank(message = "Nickname is required")
        @Size(max = 100, message = "Nickname must not exceed 100 characters")
        String nickname,

        Gender gender,

        @Past(message = "Birth date must be in the past")
        LocalDate birthDate,

        @Min(100) @Max(250)
        Integer heightCm,

        @Min(30) @Max(250)
        Integer weightKg,

        Boolean showWeight,

        String bio,

        MotoRole motoRole,
        DatingStatus datingStatus,
        LookingForGender lookingForGender,

        @Min(18) @Max(100)
        Integer minAgePref,

        @Min(18) @Max(100)
        Integer maxAgePref,

        @Min(1) @Max(2000)
        Integer searchRadiusKm
) {}

