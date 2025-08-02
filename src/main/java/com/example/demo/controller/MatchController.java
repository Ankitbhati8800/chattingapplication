package com.example.demo.controller;

import com.example.demo.entity.UserProfile;
import com.example.demo.repository.UserProfileRepository;
import com.example.demo.service.MatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/match")
public class MatchController {

    private final MatchService matchService;
    private final UserProfileRepository userProfileRepository;

    @Autowired
    public MatchController(MatchService matchService, UserProfileRepository userProfileRepository) {
        this.matchService = matchService;
        this.userProfileRepository = userProfileRepository;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<UserProfile>> findMatches(@PathVariable Long userId) {
        // Fetch the current user from DB
        UserProfile currentUser = userProfileRepository.findById(userId).orElse(null);

        if (currentUser == null) {
            return ResponseEntity.notFound().build();
        }

        List<UserProfile> matchedUsers = matchService.findMatches(currentUser);
        return ResponseEntity.ok(matchedUsers);
    }
}

