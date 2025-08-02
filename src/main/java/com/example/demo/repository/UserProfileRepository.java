package com.example.demo.repository;

import com.example.demo.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    // Find users of opposite gender and same location
    List<UserProfile> findByGenderNotAndLocationIgnoreCase(String gender, String location);

    // Find users of opposite gender and same university
    List<UserProfile> findByGenderNotAndUniversityIgnoreCase(String gender, String university);

    // Find users by gender and age range
    List<UserProfile> findByGenderNotAndAgeRange(String gender, String ageRange);

    // Find users by gender, age range, and university
    List<UserProfile> findByGenderNotAndAgeRangeAndUniversityIgnoreCase(String gender, String ageRange, String university);

    // Find users by gender and hobby (interests)
    List<UserProfile> findByGenderNotAndHobbyIgnoreCase(String gender, String hobby);

    // Composite matching: gender, location, and hobby
    List<UserProfile> findByGenderNotAndLocationIgnoreCaseAndHobbyIgnoreCase(String gender, String location, String hobby);

    // Composite matching: gender, age range, location
    List<UserProfile> findByGenderNotAndAgeRangeAndLocationIgnoreCase(String gender, String ageRange, String location);
}
