package com.job.jobms.calls;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.job.jobms.DTO.CompanyResponseDto;


@FeignClient("COMPANYMS")
public interface CompanyCall {
	
	@GetMapping("/company/{id}")
	ResponseEntity<CompanyResponseDto> getCompany(@PathVariable Long id);
}
