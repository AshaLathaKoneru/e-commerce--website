package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "feedbacks")
public class feedbacks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Feedback is given by a user
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private users user;

    @Size(max = 100)
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Min(1)
    @Max(5)
    private Integer rating;

    private String status; // NEW, REVIEWED, RESOLVED

    private LocalDateTime createdAt;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public users getUser() {
		return user;
	}

	public void setUser(users user) {
		this.user = user;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public feedbacks() {
		super();
		// TODO Auto-generated constructor stub
	}

	public feedbacks(Integer id, users user, @Size(max = 100) String subject, String message,
			@Min(1) @Max(5) Integer rating, String status, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.user = user;
		this.subject = subject;
		this.message = message;
		this.rating = rating;
		this.status = status;
		this.createdAt = createdAt;
	}

   
}