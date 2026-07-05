package com.turing.demo.model;

import java.util.Date;

import org.hibernate.annotations.Formula;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PostUpdate;
import lombok.extern.slf4j.Slf4j;

@MappedSuperclass
public class Human extends BaseEntity {

	@Column
	String firstName;

	@Column
	String lastName;

	@Formula(value = "concat(first_name,' ',last_name)")
	private String fullName;

	@Enumerated(EnumType.ORDINAL)
	@Column
	Gender gender;

	@Column
	Date birthDay;

	@Formula(value = "TIMESTAMPDIFF(YEAR, birth_day, CURDATE())")
	Integer age;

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

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Date getBirthDay() {
		return birthDay;
	}

	public void setBirthDay(Date birthDay) {
		this.birthDay = birthDay;
	}

	@Override
	public String toString() {
		return " [firstName=" + firstName + ", lastName=" + lastName + ", fullName=" + fullName + ", gender=" + gender
				+ ", birthDay=" + birthDay + ", age=" + age + "]";
	}

	@PostUpdate
	public void logUserUpdate() {
		this.fullName = this.firstName + " "+ this.lastName;
		System.out.println("Updated user: " + this);
	}

}
