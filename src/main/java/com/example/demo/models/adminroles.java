package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "adminroles")
public class adminroles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(unique = true)
    @Size(max = 50)
    private String roleName;   // SUPER_ADMIN, ADMIN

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

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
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

	public adminroles() {
		super();
		// TODO Auto-generated constructor stub
	}

	public adminroles(Integer id, @NotBlank @Size(max = 50) String roleName, @Size(max = 150) String description,
			Boolean isActive, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.roleName = roleName;
		this.description = description;
		this.isActive = isActive;
		this.createdAt = createdAt;
	}

	public List<adminroles> getAllAdminRoles() {
		// TODO Auto-generated method stub
		return null;
	}

	public adminroles getAdminRoleById(Integer id2) {
		// TODO Auto-generated method stub
		return null;
	}

	public void deleteAdminRole(Integer id2) {
		// TODO Auto-generated method stub
		
	}

    
}