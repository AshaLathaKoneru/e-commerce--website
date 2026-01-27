package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "auditlogs")
public class auditlogs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 20)
    private String actorType;   // USER / ADMIN

    private Integer actorId;

    @Column(length = 100)
    private String action;      // CREATE, UPDATE, DELETE, LOGIN

    @Column(length = 100)
    private String entityName;  // users, orders, products

    private Integer entityId;

    @Column(columnDefinition = "TEXT")
    private String oldValue;

    @Column(columnDefinition = "TEXT")
    private String newValue;

    @Size(max = 45)
    private String ipAddress;

    @Size(max = 255)
    private String userAgent;

    private LocalDateTime createdAt;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getActorType() {
		return actorType;
	}

	public void setActorType(String actorType) {
		this.actorType = actorType;
	}

	public Integer getActorId() {
		return actorId;
	}

	public void setActorId(Integer actorId) {
		this.actorId = actorId;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getEntityName() {
		return entityName;
	}

	public void setEntityName(String entityName) {
		this.entityName = entityName;
	}

	public Integer getEntityId() {
		return entityId;
	}

	public void setEntityId(Integer entityId) {
		this.entityId = entityId;
	}

	public String getOldValue() {
		return oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public auditlogs() {
		super();
		// TODO Auto-generated constructor stub
	}

	public auditlogs(Integer id, String actorType, Integer actorId, String action, String entityName, Integer entityId,
			String oldValue, String newValue, @Size(max = 45) String ipAddress, @Size(max = 255) String userAgent,
			LocalDateTime createdAt) {
		super();
		this.id = id;
		this.actorType = actorType;
		this.actorId = actorId;
		this.action = action;
		this.entityName = entityName;
		this.entityId = entityId;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.ipAddress = ipAddress;
		this.userAgent = userAgent;
		this.createdAt = createdAt;
	}

   
}