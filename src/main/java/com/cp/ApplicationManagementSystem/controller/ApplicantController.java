package com.cp.ApplicationManagementSystem.controller;

import com.cp.ApplicationManagementSystem.entity.Applicant;
import com.cp.ApplicationManagementSystem.service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applicants")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;

    @GetMapping
    public List<Applicant> getAllApplicants() {
        return applicantService.getAllApplicants();
    }

    @GetMapping("/findByStatus")
    public List<Applicant> getApplicantsByStatusOrderByNameAsc(@RequestParam String status) {
        return applicantService.getApplicantsByStatusOrderByNameAsc(status);
    }

    @GetMapping("/getByPartialName")
    public List<Applicant> getApplicantByPartialName(@RequestParam String name) {
        return applicantService.getApplicantByPartialName(name);
    }

    @PostMapping
    public Applicant saveApplicant(@RequestBody Applicant applicant) {
        System.out.println("Request is reached to controller");
        return applicantService.saveApplicantCrud(applicant);
    }

    @GetMapping("/page")
    public Iterable<Applicant> getApplicantsWithPagination(@RequestParam int page, @RequestParam int size) {
        return applicantService.getApplicantsWithPagination(page, size);
    }
}
