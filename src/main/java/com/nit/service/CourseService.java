package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Course;
import com.nit.repository.CourseRepository;

@Service
public class CourseService {

	@Autowired
	CourseRepository crepo;

	public void addCourse(Course course) {
		crepo.save(course);
		System.out.println("Course is save Successfully>.!");
	}
	
	
	public void updateCourse(Course course) {
		
		if(crepo.existsById(course.getCourseId())) {
			crepo.save(course);
			System.out.println("Course Updated Successfully");
		}else {
			System.out.println("Course Id  is not Available");
		}
	}
	
	
	public void deleteById(Long id) {
		if(crepo.existsById(id)) {
			crepo.deleteById(id);
			System.out.println("Course is Delted Successfully Based on Id ");
		}else {
			System.out.println("Course Id  is not Available");
		}
	}
	
	public void deleteEntity(Course course) {
		if(crepo.existsById(course.getCourseId())) {
			crepo.delete(course); 
			System.out.println("Course is Deleted  Successfully");
		}else {
			System.out.println("Course is not   is not Available");
		}
	}

}
