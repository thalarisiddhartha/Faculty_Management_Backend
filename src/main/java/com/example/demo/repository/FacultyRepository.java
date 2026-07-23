package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {

}