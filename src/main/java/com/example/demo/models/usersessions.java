package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_sessions")
public class usersessions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // One user can have many sessions
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private users user;

    @Column(nullable = false, unique = true, length = 255)
    private String sessionToken;

    private LocalDateTime loginTime;

    private LocalDateTime logoutTime;

    @Size(max = 45)
    private String ipAddress;

    @Size(max = 100)
    private String deviceInfo;

    private Boolean isActive;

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

	public String getSessionToken() {
		return sessionToken;
	}

	public void setSessionToken(String sessionToken) {
		this.sessionToken = sessionToken;
	}

	public LocalDateTime getLoginTime() {
		return loginTime;
	}

	public void setLoginTime(LocalDateTime loginTime) {
		this.loginTime = loginTime;
	}

	public LocalDateTime getLogoutTime() {
		return logoutTime;
	}

	public void setLogoutTime(LocalDateTime logoutTime) {
		this.logoutTime = logoutTime;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getDeviceInfo() {
		return deviceInfo;
	}

	public void setDeviceInfo(String deviceInfo) {
		this.deviceInfo = deviceInfo;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public usersessions() {
		super();
		// TODO Auto-generated constructor stub
	}

	public usersessions(Integer id, users user, String sessionToken, LocalDateTime loginTime, LocalDateTime logoutTime,
			@Size(max = 45) String ipAddress, @Size(max = 100) String deviceInfo, Boolean isActive) {
		super();
		this.id = id;
		this.user = user;
		this.sessionToken = sessionToken;
		this.loginTime = loginTime;
		this.logoutTime = logoutTime;
		this.ipAddress = ipAddress;
		this.deviceInfo = deviceInfo;
		this.isActive = isActive;
	}

}