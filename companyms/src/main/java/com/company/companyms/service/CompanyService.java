package com.company.companyms.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.companyms.company.Company;
import com.company.companyms.dto.Mapper;
import com.company.companyms.dto.ResponseDto;
import com.company.companyms.global.CompnayNotFoundException;
import com.company.companyms.repo.CompanyRepo;


import jakarta.transaction.Transactional;

@Service
public class CompanyService {
	
	@Autowired
	private CompanyRepo repo;

	public ResponseDto saveCompany(Company company) {
		return Mapper.companyToDto( repo.save(company));
	}
	
	public ResponseDto getSingleCompany(Long id) throws CompnayNotFoundException {
		Company company = repo.findById(id).orElse(null);
		
		if(company==null) {
			throw new CompnayNotFoundException("Company not found with id: "+id);
		}
		return Mapper.companyToDto(company);
		
	}
	
	public List<ResponseDto> getCompanies() {
		List<Company> companies = repo.findAll();
		return companies.stream().map(m->Mapper.companyToDto(m)).toList();
	}
	
	public ResponseDto updateCompany(Long id, Company company) throws CompnayNotFoundException {
		Company updateCompany = repo.findById(id).orElse(null);
		if(updateCompany == null) {
			throw new CompnayNotFoundException("Company not found with id: "+id);
		}
		updateCompany.setCompanyName(company.getCompanyName());
		updateCompany.setDescription(company.getDescription());
		return Mapper.companyToDto( repo.save(updateCompany));
	}
	
	@Transactional
	public String deleteCompany(Long id) throws CompnayNotFoundException {
		Company company = repo.findById(id).orElse(null);
		
		if(company == null) {
			throw new CompnayNotFoundException("Company not found with id: "+id);
		}

		repo.deleteById(id);
		return "Company Deleted Successfully";
	}
	
	
}
