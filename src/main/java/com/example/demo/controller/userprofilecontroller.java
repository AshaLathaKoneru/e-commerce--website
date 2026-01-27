package com.example.demo.controller;

import com.example.demo.models.users;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-profile")
public class userprofilecontroller {

    private final com.example.demo.services.userprofile userProfileService;

    public userprofilecontroller(com.example.demo.services.userprofile userProfileService) {
        this.userProfileService = userProfileService;
    }

    // 1️⃣ Create Profile
    @PostMapping("/create")
    public ResponseEntity<com.example.demo.services.userprofile> createProfile(@RequestBody com.example.demo.services.userprofile profile) {
        return ResponseEntity.ok(userProfileService.createProfile(profile));
    }

    // 2️⃣ Update Profile
    @PutMapping("/{id}")
    public ResponseEntity<com.example.demo.services.userprofile> updateProfile(@PathVariable Integer id, @RequestBody com.example.demo.services.userprofile profile) {
        return ResponseEntity.ok(userProfileService.updateProfile(id, profile));
    }

    // 3️⃣ Get Profile by ID
    @GetMapping("/{id}")
    public ResponseEntity<com.example.demo.services.userprofile> getProfileById(@PathVariable Integer id) {
        return ResponseEntity.ok(userProfileService.getProfileById(id));
    }

    // 4️⃣ Get Profile by User ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<com.example.demo.services.userprofile> getProfileByUser(@PathVariable Integer userId) {
        users user = new users();
        user.setId(userId);
        return ResponseEntity.ok(userProfileService.getProfileByUser(user));
    }

    // 5️⃣ Get All Profiles
    @GetMapping("/all")
    public ResponseEntity<List<com.example.demo.services.userprofile>> getAllProfiles() {
        return ResponseEntity.ok(userProfileService.getAllProfiles());
    }

    // 6️⃣ Delete Profile
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProfile(@PathVariable Integer id) {
        userProfileService.deleteProfile(id);
        return ResponseEntity.ok("Profile deleted successfully");
    }
}
