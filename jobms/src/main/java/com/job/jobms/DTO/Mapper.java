package com.job.jobms.DTO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.job.jobms.Entity.Job;

@Component
public class Mapper {

	public static Job dtoToJob(RequestDto dto) {
		
		Job job = new Job();
		job.setName(dto.getName());
		job.setDescription(dto.getDescription());
		job.setLocation(dto.getLocation());
		job.setMinSalary(dto.getMinSalary());
		job.setMaxSalary(dto.getMaxSalary());
		job.setCompanyId(dto.getCompanyId());
		return job;
	}
	
	public static ResponseDto jobToDto2(Job job, CompanyResponseDto company, List<ReviewResponseDto> reviews) {
		ResponseDto responseDto = new ResponseDto();
		responseDto.setName(job.getName());
		responseDto.setId(job.getId().toString());
		responseDto.setDescription(job.getDescription());
		responseDto.setLocation(job.getLocation());
		responseDto.setMaxSalary(job.getMaxSalary());
		responseDto.setMinSalary(job.getMinSalary());
		responseDto.setCompany(company);
		responseDto.setReviews(reviews);
		return responseDto;
	}
	
	public static ResponseDto jobToDto(Job job) {
		ResponseDto responseDto = new ResponseDto();
		responseDto.setName(job.getName());
		responseDto.setId(job.getId().toString());
		responseDto.setDescription(job.getDescription());
		responseDto.setLocation(job.getLocation());
		responseDto.setMaxSalary(job.getMaxSalary());
		responseDto.setMinSalary(job.getMinSalary());
		return responseDto;
	}

}
