package com.review.reviewms.call;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.review.reviewms.dto.CompanyResponseDto;

@Component
@FeignClient("COMPANYMS")
public interface CompanyCall {
	@GetMapping("/company/{id}")
	ResponseEntity<CompanyResponseDto> getCompany(@PathVariable Long id);
}
