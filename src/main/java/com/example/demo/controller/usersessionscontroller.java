package com.example.demo.controller;

import com.example.demo.models.usersessions;
import com.example.demo.models.users;
import com.example.demo.services.usersessionsservice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-sessions")
public class usersessionscontroller {

    private final usersessionsservice sessionsService;

    public usersessionscontroller(usersessionsservice sessionsService) {
        this.sessionsService = sessionsService;
    }

    // Create session
    @PostMapping("/create")
    public ResponseEntity<usersessions> createSession(@RequestBody usersessions session) {
        return ResponseEntity.ok(sessionsService.createSession(session));
    }

    // Update session
    @PutMapping("/{id}")
    public ResponseEntity<usersessions> updateSession(@PathVariable Integer id, @RequestBody usersessions session) {
        return ResponseEntity.ok(sessionsService.updateSession(id, session));
    }

    // Get session by ID
    @GetMapping("/{id}")
    public ResponseEntity<usersessions> getSessionById(@PathVariable Integer id) {
        return ResponseEntity.ok(sessionsService.getSessionById(id));
    }

    // Get session by token
    @GetMapping("/token/{token}")
    public ResponseEntity<usersessions> getSessionByToken(@PathVariable String token) {
        return ResponseEntity.ok(sessionsService.getSessionByToken(token));
    }

    // Get sessions by user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<usersessions>> getSessionsByUser(@PathVariable Integer userId) {
        users user = new users();
        user.setId(userId);
        return ResponseEntity.ok(sessionsService.getSessionsByUser(user));
    }

    // Get all sessions
    @GetMapping("/all")
    public ResponseEntity<List<usersessions>> getAllSessions() {
        return ResponseEntity.ok(sessionsService.getAllSessions());
    }

    // Delete session
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSession(@PathVariable Integer id) {
        sessionsService.deleteSession(id);
        return ResponseEntity.ok("Session deleted successfully");
    }

    // Logout session by token
    @PostMapping("/logout/{token}")
    public ResponseEntity<usersessions> logoutSession(@PathVariable String token) {
        return ResponseEntity.ok(sessionsService.logoutSession(token));
    }
}
