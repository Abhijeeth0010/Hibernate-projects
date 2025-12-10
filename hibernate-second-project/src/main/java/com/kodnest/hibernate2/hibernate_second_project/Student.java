package com.kodnest.hibernate2.hibernate_second_project;


import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_table")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int Id;
	
	@Column
	String Name;
	
	@Column
	int Marks;

	@Column
	String Email;

	
	public Student() {
		super();
	}
	
	public Student(int id, String name, int marks, String email) {
		super();
		Id = id;
		Name = name;
		Marks = marks;
		Email = email;
	}

	public Student(String name, int marks, String email) {
		super();
		Name = name;
		Marks = marks;
		Email = email;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public int getMarks() {
		return Marks;
	}

	public void setMarks(int marks) {
		Marks = marks;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Email, Id, Marks, Name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(Email, other.Email) && Id == other.Id && Marks == other.Marks
				&& Objects.equals(Name, other.Name);
	}

	@Override
	public String toString() {
		return "Student [Id=" + Id + ", Name=" + Name + ", Marks=" + Marks + ", Email=" + Email + "]";
	}
	
	
}
