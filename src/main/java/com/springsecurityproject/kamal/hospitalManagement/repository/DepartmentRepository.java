package com.springsecurityproject.kamal.hospitalManagement.repository;

import com.springsecurityproject.kamal.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}