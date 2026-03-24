package com.company.companyms.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.companyms.company.Company;

@Repository
public interface CompanyRepo extends JpaRepository<Company,Long> {

}
