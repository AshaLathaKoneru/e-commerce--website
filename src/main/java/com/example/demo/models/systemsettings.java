package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "systemsettings")
public class systemsettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(unique = true)
    @Size(max = 100)
    private String settingKey;   // SITE_NAME, MAINTENANCE_MODE

    @Column(columnDefinition = "TEXT")
    private String settingValue;

    @Size(max = 255)
    private String description;

    // Updated by admin
    @ManyToOne
    @JoinColumn(name = "updated_by", nullable = false)
    private adminusers updatedBy;

    private LocalDateTime updatedAt;

    private Boolean isActive;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getSettingKey() {
		return settingKey;
	}

	public void setSettingKey(String settingKey) {
		this.settingKey = settingKey;
	}

	public String getSettingValue() {
		return settingValue;
	}

	public void setSettingValue(String settingValue) {
		this.settingValue = settingValue;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public adminusers getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(adminusers updatedBy) {
		this.updatedBy = updatedBy;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public systemsettings() {
		super();
		// TODO Auto-generated constructor stub
	}

	public systemsettings(Integer id, @NotBlank @Size(max = 100) String settingKey, String settingValue,
			@Size(max = 255) String description, adminusers updatedBy, LocalDateTime updatedAt, Boolean isActive) {
		super();
		this.id = id;
		this.settingKey = settingKey;
		this.settingValue = settingValue;
		this.description = description;
		this.updatedBy = updatedBy;
		this.updatedAt = updatedAt;
		this.isActive = isActive;
	}

    
}