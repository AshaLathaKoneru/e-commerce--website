package com.example.demo.controller;

import com.example.demo.models.feedbacks;
import com.example.demo.models.users;
import com.example.demo.services.feedbacksservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedbacks")
public class feedbackcontroller {

    private final feedbacksservice feedbacksService;

    public feedbackcontroller(feedbacksservice feedbacksService) {
        this.feedbacksService = feedbacksService;
    }

    // 1️⃣ Submit feedback
    @PostMapping("/save")
    public ResponseEntity<feedbacks> saveFeedback(@RequestBody feedbacks feedback) {
        return ResponseEntity.ok(feedbacksService.saveFeedback(feedback));
    }

    // 2️⃣ Get all feedbacks (Admin)
    @GetMapping("/all")
    public ResponseEntity<List<feedbacks>> getAllFeedbacks() {
        return ResponseEntity.ok(feedbacksService.getAllFeedbacks());
    }

    // 3️⃣ Get feedback by ID
    @GetMapping("/{id}")
    public ResponseEntity<feedbacks> getFeedbackById(@PathVariable Integer id) {
        return ResponseEntity.ok(feedbacksService.getFeedbackById(id));
    }

    // 4️⃣ Get feedbacks by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<feedbacks>> getFeedbacksByUser(@PathVariable Integer userId) {
        users user = new users();
        user.setId(userId);
        return ResponseEntity.ok(feedbacksService.getFeedbacksByUser(user));
    }

    // 5️⃣ Get feedbacks by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<feedbacks>> getFeedbacksByStatus(@PathVariable String status) {
        return ResponseEntity.ok(feedbacksService.getFeedbacksByStatus(status));
    }

    // 6️⃣ Update feedback status (Admin)
    @PutMapping("/{id}/status")
    public ResponseEntity<feedbacks> updateStatus(
            @PathVariable Integer id,
            @RequestParam String status) {

        return ResponseEntity.ok(feedbacksService.updateStatus(id, status));
    }
}
