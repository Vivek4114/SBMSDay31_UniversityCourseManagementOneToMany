package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
	
//	public String saveCourse(Course Course);

}
