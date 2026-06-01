package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.University;
import com.nit.repository.UniversityRepository;

@Service
public class UniversityService {

	@Autowired
	UniversityRepository urepo;

	public void addUniversity(University university) {
		urepo.save(university);
		System.out.println("University is save Successfully>.!");
	}

	public void updateUniversity(University university) {

		if (urepo.existsById(university.getUniversityId())) {
			urepo.save(university);
			System.out.println("University Updated Successfully");
		} else {
			System.out.println("University Id  is not Available");
		}
	}

	public void deleteById(Long id) {
		if (urepo.existsById(id)) {
			urepo.deleteById(id);
			System.out.println("University is Delted Successfully Based on Id ");
		} else {
			System.out.println("University Id  is not Available");
		}
	}

	public void deleteEntity(University university) {
		if (urepo.existsById(university.getUniversityId())) {
			urepo.delete(university);
			System.out.println("University is Deleted  Successfully");
		} else {
			System.out.println("University is not   is not Available");
		}
	}

}
