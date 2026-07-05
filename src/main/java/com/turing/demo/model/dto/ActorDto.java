package com.turing.demo.model.dto;

import java.util.Date;

import com.turing.demo.model.Gender;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ActorDto {
	
	private Long id;

	@NotBlank(message = "{required.actor.firstName}")
	@Size(min = 3,max = 10 ,message = "{size.actor.firstName}")
	private String firstName;
	
	@NotBlank(message = "{required.actor.lastName}")
	@Size(min = 3,max = 10,message = "{size.actor.lastName}")
	private String lastName;
	
	private String fullName;
	
	@NotNull(message = "{required.actor.gender}")
	private Gender gender;
	
	@NotNull(message = "{required.actor.birthDay}")
	private Date birthDay;
	
	private Integer age;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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
	
	public String getFullName() {
		return fullName;
	}
	
	public void setFullName(String fullName) {
		this.fullName = fullName;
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

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "ActorDto [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", fullName=" + fullName
				+ ", gender=" + gender + ", birthDay=" + birthDay + ", age=" + age + "]";
	}
	
	
	
}
