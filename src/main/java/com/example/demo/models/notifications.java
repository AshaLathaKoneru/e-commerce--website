package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class notifications {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nullable: notification can be for user or admin
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = true)
    private users user;

    @ManyToOne
    @JoinColumn(name = "admin_id", nullable = true)
    private adminusers admin;

    @Size(max = 100)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String message;

    private String type; // INFO, ALERT, WARNING

    private Boolean isRead;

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

	public adminusers getAdmin() {
		return admin;
	}

	public void setAdmin(adminusers admin) {
		this.admin = admin;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Boolean getIsRead() {
		return isRead;
	}

	public void setIsRead(Boolean isRead) {
		this.isRead = isRead;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public notifications() {
		super();
		// TODO Auto-generated constructor stub
	}

	public notifications(Integer id, users user, adminusers admin, @Size(max = 100) String title, String message,
			String type, Boolean isRead, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.user = user;
		this.admin = admin;
		this.title = title;
		this.message = message;
		this.type = type;
		this.isRead = isRead;
		this.createdAt = createdAt;
	}

   
}