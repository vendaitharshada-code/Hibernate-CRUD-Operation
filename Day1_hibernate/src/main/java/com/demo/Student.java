package com.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="studentData")
public class Student {
	@Id  
         int rollno;
         String name;
         String address;
         String emailId;
		 public Student() {
			
		 }
		 public Student(int rollno, String name, String address, String emailId) {
			super();
			this.rollno = rollno;
			this.name = name;
			this.address = address;
			this.emailId = emailId;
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
		 public String getEmailId() {
			 return emailId;
		 }
		 public void setEmailId(String emailId) {
			 this.emailId = emailId;
		 }
		 @Override
		 public String toString() {
			return "Student [rollno=" + rollno + ", name=" + name + ", address=" + address + ", emailId=" + emailId
					+ "]";
		 }
		 
}
