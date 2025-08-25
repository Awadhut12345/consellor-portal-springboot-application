package com.in.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.in.entities.Course;

public interface CourseRepo extends JpaRepository<Course, Integer> {

}
