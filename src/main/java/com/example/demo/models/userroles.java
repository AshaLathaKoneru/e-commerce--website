package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "userroles")
public class userroles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Many roles can belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private users user;

    @NotBlank
    @Size(max = 30)
    private String roleName;   // USER, ADMIN, SELLER

    @Size(max = 100)
    private String description;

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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public userroles() {
		super();
		// TODO Auto-generated constructor stub
	}

	public userroles(Integer id, users user, @NotBlank @Size(max = 30) String roleName,
			@Size(max = 100) String description, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.user = user;
		this.roleName = roleName;
		this.description = description;
		this.createdAt = createdAt;
	}

    // Constructors
   
}