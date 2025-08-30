package com.cp.ApplicationManagementSystem.repository;

import com.cp.ApplicationManagementSystem.entity.Applicant;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;

//public interface ApplicantCrudRepository extends CrudRepository<Applicant, Long> {
//}

public interface ApplicantCrudRepository extends ListCrudRepository<Applicant, Long> {
}
