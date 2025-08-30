package com.cp.ApplicationManagementSystem.controller;

import com.cp.ApplicationManagementSystem.entity.Applicant;
import com.cp.ApplicationManagementSystem.entity.Job;
import com.cp.ApplicationManagementSystem.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public ResponseEntity<Job> createJob(@RequestBody Job job) {
        Job createJob = jobService.createJob(job);
        return ResponseEntity.ok(createJob);
    }

    //implement getAllJobs as well

//    @GetMapping("/{id}")
//    public ResponseEntity<Job> getJobById(@PathVariable Long id) {
//        Job jobById = jobService.getJobById(id);
//        return ResponseEntity.ok(jobById);
//    }

    @PostMapping("/add-job-to-applicant")
    public ResponseEntity<Applicant> addJobToApplicant(@RequestParam Long applicantId, @RequestParam Long jobId) {
        Applicant updatedApplicant = jobService.addJobToApplicant(applicantId, jobId);
        return ResponseEntity.ok(updatedApplicant);
    }
}
