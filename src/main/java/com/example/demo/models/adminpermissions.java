package com.example.demo.models;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "adminpermissions")
public class adminpermissions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(unique = true)
    @Size(max = 50)
    private String permissionName;

    @Size(max = 150)
    private String description;

    private Boolean isActive;

    private LocalDateTime createdAt;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPermissionName() {
		return permissionName;
	}

	public void setPermissionName(String permissionName) {
		this.permissionName = permissionName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public adminpermissions() {
		super();
		// TODO Auto-generated constructor stub
	}

	public adminpermissions(Integer id, @NotBlank @Size(max = 50) String permissionName,
			@Size(max = 150) String description, Boolean isActive, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.permissionName = permissionName;
		this.description = description;
		this.isActive = isActive;
		this.createdAt = createdAt;
	}

    
}