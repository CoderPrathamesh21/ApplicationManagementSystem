package com.cp.ApplicationManagementSystem.service;

import com.cp.ApplicationManagementSystem.entity.Applicant;
import com.cp.ApplicationManagementSystem.entity.Application;
import com.cp.ApplicationManagementSystem.entity.Resume;
import com.cp.ApplicationManagementSystem.repository.ApplicantCrudRepository;
//import com.cp.ApplicationManagementSystem.repository.ApplicantRepository;
import com.cp.ApplicationManagementSystem.repository.ApplicantJpaRepository;
import com.cp.ApplicationManagementSystem.repository.ApplicantPagingAndSortingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;

@Service
public class ApplicantService {

    @Autowired
    private ApplicantCrudRepository applicantCrudRepository;

    @Autowired
    private ApplicantPagingAndSortingRepository applicantPagingAndSortingRepository;

    @Autowired
    private ApplicantJpaRepository applicantJpaRepository;

    public List<Applicant> getAllApplicants() {

        return applicantCrudRepository.findAll();
//        Iterable<Applicant> all = applicantCrudRepository.findAll();
//        List<Applicant> applicantList = new ArrayList<>();
//        all.forEach(applicantList::add);
//        return applicantList;
    }

    public List<Applicant> getApplicantsByStatusOrderByNameAsc(String status) {
        return applicantJpaRepository.findByStatusOrderByNameAsc(status);
    }

    public List<Applicant> getApplicantByPartialName(String name) {
        return applicantJpaRepository.findApplicantByPartialName(name);
    }

    public Applicant saveApplicantCrud(Applicant applicant) {

        Resume resume = applicant.getResume();
        List<Application> applications = applicant.getApplications();

        if (resume != null) {
            resume.setApplicant(applicant);
        }

        if (applications != null) {
            for (Application application : applications) {
                application.setApplicant(applicant);
            }
        }

        return applicantCrudRepository.save(applicant);
    }

    public Iterable<Applicant> getApplicantsWithPagination(int page, int size) {
        return applicantPagingAndSortingRepository.findAll(PageRequest.of(page, size));
    }
}
