package com.cp.ApplicationManagementSystem.repository;

import com.cp.ApplicationManagementSystem.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
}
