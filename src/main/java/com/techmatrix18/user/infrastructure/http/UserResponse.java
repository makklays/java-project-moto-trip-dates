package com.techmatrix18.user.infrastructure.http;

import com.techmatrix18.user.domain.model.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

/**
 * UserResponse
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 19.08.2026
 */

public record UserResponse(
        Long id,
        String username,
        String email,
        String baseRole,
        String mobile,
        String nickname,

        String countryCode,
        String city,
        String appLanguage,
        List<String> languages,

        Gender gender,

        Integer heightCm,
        Integer weightKg,
        boolean showWeight,

        LocalDate birthDate,
        String avatarUrl,
        String bio,

        MotoRole motoRole,
        DatingStatus datingStatus,
        LookingForGender lookingForGender,

        Integer minAgePref,
        Integer maxAgePref,
        Integer searchRadiusKm,

        Instant lastActiveAt,
        Instant createdAt
) {
    public static UserResponse fromDomain(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getBaseRole(),
                user.getMobile(),
                user.getNickname(),

                user.getCountryCode(),
                user.getCity(),
                user.getAppLanguage(),
                user.getLanguages(),

                user.getGender(),

                user.getHeightCm(),
                user.getWeightKg(),
                user.getShowWeight(),

                user.getBirthDate(),
                user.getAvatarUrl(),
                user.getBio(),

                user.getMotoRole() != null ? user.getMotoRole() : MotoRole.DRIVER,
                user.getDatingStatus() != null ? user.getDatingStatus() : DatingStatus.LOOKING_FOR_LOVE,
                user.getLookingForGender() != null ? user.getLookingForGender() : LookingForGender.ANY,

                user.getMinAgePref(),
                user.getMaxAgePref(),
                user.getSearchRadiusKm(),

                user.getLastActiveAt(),
                user.getCreatedAt()
        );
    }
}

