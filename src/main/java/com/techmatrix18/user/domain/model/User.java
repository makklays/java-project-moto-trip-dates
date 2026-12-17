package com.techmatrix18.user.domain.model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * User domain entity containing authentication details and
 * motorcycle dating profile attributes.
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 14.08.2026
 */

public class User {
    private final Long id;
    private String username;
    private final String email;
    private String baseRole;
    private String mobile;

    // География и языки
    private String countryCode;
    private String city;
    private String appLanguage;
    private List<String> languages;

    // Data for dates
    private String nickname;
    private Gender gender;
    private String avatarUrl;
    private LocalDate birthDate;
    private Integer heightCm;
    private Integer weightKg;
    private boolean showWeight;
    private String bio;

    // Мото-статус и предпочтения поиска
    private MotoRole motoRole;
    private DatingStatus datingStatus;
    private LookingForGender lookingForGender;
    private Integer minAgePref;
    private Integer maxAgePref;
    private Integer searchRadiusKm;

    private String password;

    private Instant lastActiveAt;
    private final Instant createdAt;
    private Instant updatedAt;

    // Закрытый конструктор — создание объекта теперь строго через Builder
    private User(Builder builder) {
        this.id = builder.id;
        this.username = builder.username;
        this.email = builder.email;
        this.baseRole = builder.baseRole;
        this.mobile = builder.mobile;
        this.countryCode = builder.countryCode;
        this.city = builder.city;
        this.appLanguage = builder.appLanguage;
        this.languages = builder.languages != null ? builder.languages : new ArrayList<>();
        this.nickname = builder.nickname;
        this.gender = builder.gender;
        this.avatarUrl = builder.avatarUrl;
        this.birthDate = builder.birthDate;
        this.heightCm = builder.heightCm;
        this.weightKg = builder.weightKg;
        this.showWeight = builder.showWeight;
        this.bio = builder.bio;
        this.motoRole = builder.motoRole;
        this.datingStatus = builder.datingStatus;
        this.lookingForGender = builder.lookingForGender;
        this.minAgePref = builder.minAgePref;
        this.maxAgePref = builder.maxAgePref;
        this.searchRadiusKm = builder.searchRadiusKm;
        this.password = builder.password;
        this.lastActiveAt = builder.lastActiveAt != null ? builder.lastActiveAt : Instant.now();
        this.createdAt = builder.createdAt != null ? builder.createdAt : Instant.now();
        this.updatedAt = builder.updatedAt != null ? builder.updatedAt : Instant.now();
    }

    /**
     * Factory method to initialize a new Builder instance.
     */
    public static Builder builder() {
        return new Builder();
    }

    // --- Getters & Setters ---

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public String getBaseRole() { return baseRole; }
    public void setBaseRole(String baseRole) { this.baseRole = baseRole; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String countryCode) { this.countryCode = countryCode; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getAppLanguage() { return appLanguage; }
    public void setAppLanguage(String appLanguage) { this.appLanguage = appLanguage; }
    public List<String> getLanguages() { return languages; }
    public void setLanguages(List<String> languages) { this.languages = languages; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public Integer getHeightCm() { return heightCm; }
    public void setHeightCm(Integer heightCm) { this.heightCm = heightCm; }
    public Integer getWeightKg() { return weightKg; }
    public void setWeightKg(Integer weightKg) { this.weightKg = weightKg; }

    public boolean getShowWeight() { return showWeight; }
    public void setShowWeight(boolean showWeight) { this.showWeight = showWeight; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public MotoRole getMotoRole() { return motoRole; }
    public void setMotoRole(MotoRole motoRole) { this.motoRole = motoRole; }
    public DatingStatus getDatingStatus() { return datingStatus; }
    public void setDatingStatus(DatingStatus datingStatus) { this.datingStatus = datingStatus; }
    public LookingForGender getLookingForGender() { return lookingForGender; }
    public void setLookingForGender(LookingForGender lookingForGender) { this.lookingForGender = lookingForGender; }
    public Integer getMinAgePref() { return minAgePref; }
    public void setMinAgePref(Integer minAgePref) { this.minAgePref = minAgePref; }
    public Integer getMaxAgePref() { return maxAgePref; }
    public void setMaxAgePref(Integer maxAgePref) { this.maxAgePref = maxAgePref; }
    public Integer getSearchRadiusKm() { return searchRadiusKm; }
    public void setSearchRadiusKm(Integer searchRadiusKm) { this.searchRadiusKm = searchRadiusKm; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Instant getLastActiveAt() { return lastActiveAt; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

    // --- BUSINESS LOGIC METHODS ---

    /**
     * Updates profile data related to motorcycle dating and personal preferences.
     */
    public void updateDatingProfile(
            String username,
            String mobile,
            String countryCode,
            String city,
            String appLanguage,
            List<String> languages,
            String nickname,
            Gender gender,
            LocalDate birthDate,
            Integer heightCm,
            Integer weightKg,
            boolean showWeight,
            String bio,
            MotoRole motoRole,
            DatingStatus datingStatus,
            LookingForGender lookingForGender,
            Integer minAgePref,
            Integer maxAgePref,
            Integer searchRadiusKm
    ) {
        if (username != null && !username.isBlank()) {
            this.username = username;
        }
        this.mobile = mobile;
        this.countryCode = countryCode;
        this.city = city;
        if (appLanguage != null && !appLanguage.isBlank()) {
            this.appLanguage = appLanguage;
        }
        if (languages != null) {
            this.languages = new ArrayList<>(languages);
        }
        this.nickname = nickname;
        this.gender = gender;
        this.birthDate = birthDate;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.showWeight = showWeight;
        this.bio = bio;
        this.motoRole = motoRole != null ? motoRole : MotoRole.DRIVER;
        this.datingStatus = datingStatus != null ? datingStatus : DatingStatus.LOOKING_FOR_LOVE;
        this.lookingForGender = lookingForGender != null ? lookingForGender : LookingForGender.ANY;
        if (minAgePref != null) {
            this.minAgePref = minAgePref;
        }
        if (maxAgePref != null) {
            this.maxAgePref = maxAgePref;
        }
        if (searchRadiusKm != null) {
            this.searchRadiusKm = searchRadiusKm;
        }
        this.updatedAt = Instant.now();
    }

    /**
     * Updates account avatar URL after uploading to storage.
     */
    public void updateAvatar(String newAvatarUrl) {
        this.avatarUrl = newAvatarUrl;
        this.updatedAt = Instant.now();
    }

    /**
     * Updates password with new hash value.
     */
    public void changePassword(String newPasswordHash) {
        this.password = newPasswordHash;
        this.updatedAt = Instant.now();
    }

    /**
     * Checks if the user is a motorcycle driver (or both driver & passenger).
     */
    public boolean isDriver() {
        return this.motoRole == MotoRole.DRIVER || this.motoRole == MotoRole.BOTH;
    }

    /**
     * Checks if the user is a motorcycle passenger ("двойка").
     */
    public boolean isPassenger() {
        return this.motoRole == MotoRole.PASSENGER || this.motoRole == MotoRole.BOTH;
    }

    // --- STATIC INNER BUILDER ---

    public static class Builder {
        private Long id;
        private String username;
        private String email;
        private String baseRole = "USER";
        private String mobile;
        private String countryCode;
        private String city;
        private String appLanguage = "en";
        private List<String> languages = new ArrayList<>();
        private String nickname;
        private Gender gender;
        private String avatarUrl;
        private LocalDate birthDate;
        private Integer heightCm;
        private Integer weightKg;
        private boolean showWeight = false;
        private String bio;
        private MotoRole motoRole = MotoRole.DRIVER;
        private DatingStatus datingStatus = DatingStatus.LOOKING_FOR_LOVE;
        private LookingForGender lookingForGender = LookingForGender.ANY;
        private Integer minAgePref = 18;
        private Integer maxAgePref = 65;
        private Integer searchRadiusKm = 50;
        private String password;
        private Instant lastActiveAt;
        private Instant createdAt;
        private Instant updatedAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder username(String username) { this.username = username; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder baseRole(String baseRole) { this.baseRole = baseRole; return this; }
        public Builder mobile(String mobile) { this.mobile = mobile; return this; }
        public Builder countryCode(String countryCode) { this.countryCode = countryCode; return this; }
        public Builder city(String city) { this.city = city; return this; }
        public Builder appLanguage(String appLanguage) { this.appLanguage = appLanguage; return this; }
        public Builder languages(List<String> languages) { this.languages = languages; return this; }
        public Builder nickname(String nickname) { this.nickname = nickname; return this; }
        public Builder gender(Gender gender) { this.gender = gender; return this; }
        public Builder avatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }
        public Builder birthDate(LocalDate birthDate) { this.birthDate = birthDate; return this; }
        public Builder heightCm(Integer heightCm) { this.heightCm = heightCm; return this; }
        public Builder weightKg(Integer weightKg) { this.weightKg = weightKg; return this; }
        public Builder showWeight(boolean showWeight) { this.showWeight = showWeight; return this; }
        public Builder bio(String bio) { this.bio = bio; return this; }
        public Builder motoRole(MotoRole motoRole) { this.motoRole = motoRole; return this; }
        public Builder datingStatus(DatingStatus datingStatus) { this.datingStatus = datingStatus; return this; }
        public Builder lookingForGender(LookingForGender lookingForGender) { this.lookingForGender = lookingForGender; return this; }
        public Builder minAgePref(Integer minAgePref) { this.minAgePref = minAgePref; return this; }
        public Builder maxAgePref(Integer maxAgePref) { this.maxAgePref = maxAgePref; return this; }
        public Builder searchRadiusKm(Integer searchRadiusKm) { this.searchRadiusKm = searchRadiusKm; return this; }
        public Builder password(String password) { this.password = password; return this; }
        public Builder lastActiveAt(Instant lastActiveAt) { this.lastActiveAt = lastActiveAt; return this; }
        public Builder createdAt(Instant createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(Instant updatedAt) { this.updatedAt = updatedAt; return this; }

        public User build() {
            if (this.email == null || this.email.isBlank()) {
                throw new IllegalStateException("Domain validation failed: Email cannot be null or empty");
            }
            return new User(this);
        }
    }
}

