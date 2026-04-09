package com.career.platform.repository;

import com.career.platform.model.CareerPath;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CareerPathRepository extends JpaRepository<CareerPath, Long> {}
