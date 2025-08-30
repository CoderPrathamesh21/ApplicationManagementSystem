package com.cp.ApplicationManagementSystem.service;

import com.cp.ApplicationManagementSystem.entity.Applicant;
import com.cp.ApplicationManagementSystem.entity.Application;
import com.cp.ApplicationManagementSystem.repository.ApplicantJpaRepository;
import com.cp.ApplicationManagementSystem.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private ApplicantJpaRepository applicantJpaRepository;

    public Application saveApplication(Long applicantId, Application application) {

        Optional<Applicant> applicantOptional = applicantJpaRepository.findById(applicantId);
        if (applicantOptional.isPresent()) {
            Applicant applicant = applicantOptional.get();
            application.setApplicant(applicant);
            return applicationRepository.save(application);
        }
        else {
            throw  new RuntimeException("Applicant is not found with id: " + applicantId);
        }

    }
}
