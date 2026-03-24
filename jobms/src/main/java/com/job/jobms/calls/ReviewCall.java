package com.job.jobms.calls;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.job.jobms.DTO.ReviewResponseDto;



@FeignClient("REVIEWMS")
public interface ReviewCall {
	
	@GetMapping("/review")
    ResponseEntity<List<ReviewResponseDto>> getReviews(@RequestParam("companyId") Long companyId);
}
