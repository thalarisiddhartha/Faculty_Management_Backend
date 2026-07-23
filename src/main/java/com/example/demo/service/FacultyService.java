package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Faculty;
import com.example.demo.repository.FacultyRepository;

@Service
public class FacultyService {

    @Autowired
    private FacultyRepository repository;

    public Faculty saveFaculty(Faculty faculty) {
        return repository.save(faculty);
    }

    public List<Faculty> getAllFaculty() {
        return repository.findAll();
    }

    public Faculty getFacultyById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Faculty updateFaculty(Long id, Faculty faculty) {

        Faculty existing = repository.findById(id).orElse(null);

        if (existing != null) {

            existing.setFacultyId(faculty.getFacultyId());
            existing.setName(faculty.getName());
            existing.setDepartment(faculty.getDepartment());
            existing.setDesignation(faculty.getDesignation());
            existing.setQualification(faculty.getQualification());
            existing.setEmail(faculty.getEmail());
            existing.setPhone(faculty.getPhone());
            existing.setExperience(faculty.getExperience());
            existing.setGender(faculty.getGender());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteFaculty(Long id) {
        repository.deleteById(id);
    }
}