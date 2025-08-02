package com.example.demo.service;

import com.example.demo.entity.UserProfile;
import com.example.demo.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MatchService {

    private final UserProfileRepository userProfileRepository;

    @Autowired
    public MatchService(UserProfileRepository userProfileRepository) {
        this.userProfileRepository = userProfileRepository;
    }

    public List<UserProfile> findMatches(UserProfile currentUser) {
        List<UserProfile> potentialMatches = userProfileRepository.findAll();
        List<UserProfile> finalMatches = new ArrayList<>();

        for (UserProfile profile : potentialMatches) {
            // Skip self
            if (profile.getId().equals(currentUser.getId())) continue;

            // Opposite gender
            if (profile.getGender().equalsIgnoreCase(currentUser.getGender())) continue;

            int matchCount = 0;

            // Preference 1: Same university
            if (profile.getUniversity() != null && profile.getUniversity().equalsIgnoreCase(currentUser.getUniversity())) {
                matchCount++;
            }

            // Preference 2: Same age group
            if (profile.getAgeRange() != null && profile.getAgeRange().equalsIgnoreCase(currentUser.getAgeRange())) {
                matchCount++;
            }

            // Preference 3: Common interest (simple contains check)
            if (profile.getHobby() != null && currentUser.getHobby() != null) {
                String[] currentUserHobbies = currentUser.getHobby().toLowerCase().split(",");
                String profileHobbies = profile.getHobby().toLowerCase();
                for (String hobby : currentUserHobbies) {
                    if (profileHobbies.contains(hobby.trim())) {
                        matchCount++;
                        break;
                    }
                }
            }

            // At least 2 preferences match
            if (matchCount >= 2) {
                finalMatches.add(profile);
            }
        }

        return finalMatches;
    }
}
