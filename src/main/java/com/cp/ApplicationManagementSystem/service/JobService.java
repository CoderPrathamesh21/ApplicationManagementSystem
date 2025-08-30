package com.cp.ApplicationManagementSystem.service;

import com.cp.ApplicationManagementSystem.entity.Applicant;
import com.cp.ApplicationManagementSystem.entity.Job;
import com.cp.ApplicationManagementSystem.repository.ApplicantJpaRepository;
import com.cp.ApplicationManagementSystem.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicantJpaRepository applicantJpaRepository;

    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    public Applicant addJobToApplicant(Long applicantId, Long jobId) {
        Optional<Applicant> applicant = applicantJpaRepository.findById(applicantId);
        Optional<Job> job = jobRepository.findById(jobId);

        if (applicant.isPresent() && job.isPresent()) {
            applicant.get().getJobs().add(job.get());
            applicantJpaRepository.save(applicant.get());
            return applicant.get();
        }
        else {
            throw new RuntimeException("Applicant or Job not found:");
        }
    }

//    public Job getJobById(Long jobId) {
//        return jobRepository.findById(jobId);
//    }

}
