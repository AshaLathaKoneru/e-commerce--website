package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "errorlogs")
public class errorlogs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Size(max = 50)
    private String errorCode;

    @Size(max = 255)
    private String errorMessage;

    @Column(columnDefinition = "TEXT")
    private String stackTrace;

    @Size(max = 100)
    private String module;

    // Nullable: error can be from user or admin
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = true)
    private users user;

    @ManyToOne
    @JoinColumn(name = "admin_id", nullable = true)
    private adminusers admin;

    @Size(max = 45)
    private String ipAddress;

    private LocalDateTime createdAt;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getStackTrace() {
		return stackTrace;
	}

	public void setStackTrace(String stackTrace) {
		this.stackTrace = stackTrace;
	}

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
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

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public errorlogs() {
		super();
		// TODO Auto-generated constructor stub
	}

	public errorlogs(Integer id, @Size(max = 50) String errorCode, @Size(max = 255) String errorMessage,
			String stackTrace, @Size(max = 100) String module, users user, adminusers admin,
			@Size(max = 45) String ipAddress, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
		this.stackTrace = stackTrace;
		this.module = module;
		this.user = user;
		this.admin = admin;
		this.ipAddress = ipAddress;
		this.createdAt = createdAt;
	}

    
}