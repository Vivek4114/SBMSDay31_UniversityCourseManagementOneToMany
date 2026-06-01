package com.nit.runner;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.entity.Course;
import com.nit.entity.University;
import com.nit.repository.UniversityRepository;
import com.nit.service.CourseService;
import com.nit.service.UniversityService;

@Component
public class DataLoader implements CommandLineRunner {

	@Autowired
	private UniversityRepository universityRepository;

	@Override
	public void run(String... args) throws Exception {

//		Scanner sc = new Scanner(System.in);
//		int choice = 0;
//		do {
//
//			System.out.println("Enter 1 for add the Course : ");
//			System.out.println("Enter 2 for Update the Course : ");
//			System.out.println("Enter 3 for Course Delete By Id  : ");
//			System.out.println("Enter 4 for Delete Course : ");
//			System.out.println("Enter 5 for Exit");
//
//			choice = Integer.parseInt(sc.nextLine());
//
//			switch (choice) {
//			case 1: {
//				University u = new University();
//				
//				System.out.println("Enter the Univeristy Details ");
//				System.out.println("Enter the University Id :");
//				Long id = Long.parseLong(sc.nextLine());
//				u.setUniversityId(id);
//
//				System.out.println("Enter the University Name : ");
//				String universityName = sc.nextLine();
//				u.setUniversityName(universityName);
//
//				System.out.println("Enter the Location : ");
//				String location = sc.nextLine();
//				u.setLocation(location);
//
//				List<Course> course = new ArrayList<Course>();
//				System.out.println("Enter how many Course you want to add : ");
//				int courseCount = Integer.parseInt(sc.nextLine());
//
//				for (int i = 1; i <= courseCount; i++) {
//				Course	c = new Course();
//					System.out.println("Enter the Course Name : ");
//					String courseName = sc.nextLine();
//					c.setCourseName(courseName);
//
//					System.out.println("Enter the Duration : ");
//					String duration = sc.nextLine();
//					c.setDuration(duration);
//					course.add(c);
//					c.setUniversity(u);
//
//				}
//				
//
//				u.setCourses(course);
//				university.addUniversity(u);
//
//			}
//				break;
//			case 2: {
//				System.out.println("============Course Details=============");
//				Course c = new Course();
//				University u = new University();
//
//				System.out.println("Enter the Course id ");
//				Long id = Long.parseLong(sc.nextLine());
//				u.setUniversityId(id);
//
//				System.out.println("Enter the Course Name : ");
//				String courseName = sc.nextLine();
//				c.setCourseName(courseName);
//
//				System.out.println("Enter teh Duration : ");
//				String duration = sc.nextLine();
//				c.setDuration(duration);
//
//				System.out.println("Enter the Univeristy Details ");
//
//				System.out.println("Enter the University Name : ");
//				String universityName = sc.nextLine();
//				u.setUniversityName(universityName);
//
//				System.out.println("Enter the Location : ");
//				String location = sc.nextLine();
//				u.setLocation(location);
//
//				c.setUniversity(u);
//
//				u.setCourses(List.of(c));
//
//				// course.updateCourse(c);
//
//				university.updateUniversity(u);
//			}
//				break;
//			case 3: {
//
//				System.out.println("Enter the Id  Details : ");
//				Long id = Long.parseLong(sc.nextLine());
//
//				// course.deleteById(id);
//
//				university.deleteById(id);
//
//			}
//				break;
//			case 4: {
//
//				Course c = new Course();
//				University u = new University();
//
//				System.out.println("Enter the Course id ");
//				Long id = Long.parseLong(sc.nextLine());
//				c.setCourseId(id);
//
//				System.out.println("Enter the Course Name : ");
//				String courseName = sc.nextLine();
//				c.setCourseName(courseName);
//
//				System.out.println("Enter teh Duration : ");
//				String duration = sc.nextLine();
//				c.setDuration(duration);
//
//				System.out.println("Enter the Univeristy Details ");
//
//				System.out.println("Enter the university Name : ");
//				String universityName = sc.nextLine();
//				u.setUniversityName(universityName);
//
//				System.out.println("Enter the location : ");
//				String location = sc.nextLine();
//				u.setLocation(location);
//
//				c.setUniversity(u);
//
//				u.setCourses(List.of(c));
//
//				// course.deleteEntity(c);
//				university.deleteEntity(u);
//
//			}
//				break;
//			case 5: {
//				System.out.println("Thank you for the Visiting our application ");
//			}
//				break;
//			default: {
//				System.out.println("you Enter The Wrong choice ");
//			}
//
//			}
//
//		} while (choice != 5);
//
//		sc.close();

		// Create University
//		        University uni = new University();
//		        uni.setUniversityName("MIT");
//		        uni.setLocation("Cambridge, MA");
//		        uni.setUniversityId(1L); // or any unique value
//		       
//
//		        // Create Courses
//		        Course course1 = new Course();
//		        course1.setCourseName("Computer Science");
//		        course1.setDuration("4 years");
//		        course1.setUniversity(uni);
//
//		        Course course2 = new Course();
//		        course2.setCourseName("Data Science");
//		        course2.setDuration("3 years");
//		        course2.setUniversity(uni);
//
//		        uni.setCourses(List.of(course1, course2));
//
//		        // Save University (courses will be saved automatically due to cascade)
//		        universityRepository.save(uni);
//		        System.out.println("Sample data inserted.");

			universityRepository.deleteById(1L);

	}

}
