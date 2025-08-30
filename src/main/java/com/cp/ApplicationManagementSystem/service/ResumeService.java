package com.cp.ApplicationManagementSystem.service;

import com.cp.ApplicationManagementSystem.entity.Applicant;
import com.cp.ApplicationManagementSystem.entity.Resume;
import com.cp.ApplicationManagementSystem.repository.ApplicantJpaRepository;
import com.cp.ApplicationManagementSystem.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private ApplicantJpaRepository applicantJpaRepository;

    public Resume addResume(Long applicantId, Resume resume) {
        Optional<Applicant> applicantOptional = applicantJpaRepository.findById(applicantId);

        if (applicantOptional.isPresent()) {
            Applicant applicant = applicantOptional.get();
            resume.setApplicant(applicant);
            return resumeRepository.save(resume);
        }
        else {
            throw new RuntimeException("Applicant is not found with id: " + applicantId);
        }
    }
}
