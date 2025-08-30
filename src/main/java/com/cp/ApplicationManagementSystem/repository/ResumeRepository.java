package com.cp.ApplicationManagementSystem.repository;

import com.cp.ApplicationManagementSystem.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
}
