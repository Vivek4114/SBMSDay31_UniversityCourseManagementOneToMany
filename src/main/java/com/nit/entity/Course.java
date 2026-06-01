package com.nit.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name = "CourseDb")
public class Course {
	
	@Id
	@SequenceGenerator(name = "Course_Seq", sequenceName = "Course", initialValue =  1)
	@GeneratedValue(generator = "Course_Seq",strategy =  GenerationType.SEQUENCE)
	Long courseId;

	@NonNull
	String courseName;

	@NonNull
	String duration;
	
	@ManyToOne
	@JoinColumn(name = "university_id")
	private University university;

	



}
