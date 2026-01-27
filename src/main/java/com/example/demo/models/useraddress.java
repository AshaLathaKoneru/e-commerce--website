package com.example.demo.models;

import org.jspecify.annotations.Nullable;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "user_address")
public class useraddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Many addresses belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private users user;

    @Size(min = 5, max = 150)
    private String addressLine1;

    @Size(max = 150)
    private String addressLine2;

    @Size(min = 2, max = 50)
    private String city;

    @Size(min = 2, max = 50)
    private String state;

    @Size(min = 2, max = 50)
    private String country;

    @Pattern(regexp = "^[0-9]{6}$")
    private String pincode;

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

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getAddressLine2() {
		return addressLine2;
	}

	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public useraddress() {
		super();
		// TODO Auto-generated constructor stub
	}

	public useraddress(Integer id, users user, @Size(min = 5, max = 150) String addressLine1,
			@Size(max = 150) String addressLine2, @Size(min = 2, max = 50) String city,
			@Size(min = 2, max = 50) String state, @Size(min = 2, max = 50) String country,
			@Pattern(regexp = "^[0-9]{6}$") String pincode) {
		super();
		this.id = id;
		this.user = user;
		this.addressLine1 = addressLine1;
		this.addressLine2 = addressLine2;
		this.city = city;
		this.state = state;
		this.country = country;
		this.pincode = pincode;
	}

	public void deleteAddress(Integer id2) {
		// TODO Auto-generated method stub
		
	}

	public @Nullable Object getAddressesByUser(users user2) {
		// TODO Auto-generated method stub
		return null;
	}

   

   
}