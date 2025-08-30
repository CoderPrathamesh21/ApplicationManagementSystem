package com.cp.ApplicationManagementSystem.repository;

import com.cp.ApplicationManagementSystem.entity.Applicant;
import org.springframework.data.repository.ListPagingAndSortingRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

//public interface ApplicantPagingAndSortingRepository extends PagingAndSortingRepository<Applicant, Long> {
//}

public interface ApplicantPagingAndSortingRepository extends ListPagingAndSortingRepository<Applicant, Long> {
}
