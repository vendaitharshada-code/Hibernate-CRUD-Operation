package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="studentData")
public class Student {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	int rollno;
	String name;
	@Column(name="city")
	String address;
	String emailid;
	@Column(unique=true)
	String state;
	public Student() {
		
	}
	public Student(int rollno, String name, String address, String emailid, String state) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.address = address;
		this.emailid = emailid;
		this.state = state;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + ", address=" + address + ", emailid=" + emailid
				+ ", state=" + state + "]";
	}
	

}
