package com.example.demo.services;

import com.example.demo.models.feedbacks;
import com.example.demo.models.users;

import java.util.List;

public interface feedbacksservice {

    feedbacks saveFeedback(feedbacks feedback);

    List<feedbacks> getAllFeedbacks();

    feedbacks getFeedbackById(Integer id);

    List<feedbacks> getFeedbacksByUser(users user);

    List<feedbacks> getFeedbacksByStatus(String status);

    feedbacks updateStatus(Integer id, String status);
}
