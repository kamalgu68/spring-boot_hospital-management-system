package com.springsecurityproject.kamal.hospitalManagement.repository;

import com.springsecurityproject.kamal.hospitalManagement.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}