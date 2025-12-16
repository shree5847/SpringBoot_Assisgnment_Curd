package com.assignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assignment.entity.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

}
