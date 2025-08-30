package com.cp.ApplicationManagementSystem.repository;

import com.cp.ApplicationManagementSystem.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
}
