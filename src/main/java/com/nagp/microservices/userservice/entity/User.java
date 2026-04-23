package com.nagp.microservices.userservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "user_profiles")
public class User {

	@Id
	private String cognitoSub; // The unique ID from AWS Cognito token

	private String email;
	private String phone;      // For "Mobile Number"
	private String gender;     // <--- NEW FIELD ADDED HERE

	private String firstName;
	private String lastName;
	private String shippingAddress;
	private String city;
	private String country;

	// --- Getters and Setters ---
	public String getCognitoSub() {
		return cognitoSub;
	}

	public void setCognitoSub(String cognitoSub) {
		this.cognitoSub = cognitoSub;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getShippingAddress() {
		return shippingAddress;
	}

	public void setShippingAddress(String shippingAddress) {
		this.shippingAddress = shippingAddress;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}
}