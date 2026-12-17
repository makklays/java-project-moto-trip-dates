package com.techmatrix18.user.infrastructure.db;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * UserEntity
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 19.08.2026
 */

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "email", nullable = false, unique = true, length = 200)
    private String email;

    @Column(name = "base_role", length = 50)
    private String baseRole;

    @Column(name = "mobile", length = 20)
    private String mobile;

    // География и языки
    @Column(name = "country_code", length = 10)
    private String countryCode;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "app_language", length = 10)
    private String appLanguage;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "languages", columnDefinition = "TEXT[]")
    private List<String> languages = new ArrayList<>();

    // Data for dates
    @Column(name = "nickname", length = 100)
    private String nickname;

    @Column(name = "gender", length = 20)
    private String gender;

    @Column(name = "avatar_url", length = 500)
    private String avatarUrl;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "height_cm")
    private Integer heightCm;

    @Column(name = "weight_kg")
    private Integer weightKg;

    @Column(name = "bio", columnDefinition = "TEXT")
    private String bio;

    // Мото-статус и предпочтения поиска
    @Column(name = "moto_role", length = 30)
    private String motoRole;

    @Column(name = "dating_status", length = 50)
    private String datingStatus;

    @Column(name = "looking_for_gender", length = 20)
    private String lookingForGender;

    @Column(name = "min_age_pref")
    private Integer minAgePref;

    @Column(name = "max_age_pref")
    private Integer maxAgePref;

    @Column(name = "search_radius_km")
    private Integer searchRadiusKm;

    @Column(name = "password", nullable = false)
    private String password;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public UserEntity() {
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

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

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public Integer getHeightCm() { return heightCm; }
    public void setHeightCm(Integer heightCm) { this.heightCm = heightCm; }

    public Integer getWeightKg() { return weightKg; }
    public void setWeightKg(Integer weightKg) { this.weightKg = weightKg; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getMotoRole() { return motoRole; }
    public void setMotoRole(String motoRole) { this.motoRole = motoRole; }

    public String getDatingStatus() { return datingStatus; }
    public void setDatingStatus(String datingStatus) { this.datingStatus = datingStatus; }

    public String getLookingForGender() { return lookingForGender; }
    public void setLookingForGender(String lookingForGender) { this.lookingForGender = lookingForGender; }

    public Integer getMinAgePref() { return minAgePref; }
    public void setMinAgePref(Integer minAgePref) { this.minAgePref = minAgePref; }

    public Integer getMaxAgePref() { return maxAgePref; }
    public void setMaxAgePref(Integer maxAgePref) { this.maxAgePref = maxAgePref; }

    public Integer getSearchRadiusKm() { return searchRadiusKm; }
    public void setSearchRadiusKm(Integer searchRadiusKm) { this.searchRadiusKm = searchRadiusKm; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

    public Integer getAge() {
        if (this.birthDate == null) return null;
        return java.time.Period.between(this.birthDate, java.time.LocalDate.now()).getYears();
    }
}

