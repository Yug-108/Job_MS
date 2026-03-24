package com.job.jobms.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.job.jobms.DTO.CompanyResponseDto;
import com.job.jobms.DTO.Mapper;
import com.job.jobms.DTO.ResponseDto;
import com.job.jobms.DTO.ReviewResponseDto;
import com.job.jobms.Entity.Job;
import com.job.jobms.Repo.JobRepo;
import com.job.jobms.calls.CompanyCall;
import com.job.jobms.calls.ReviewCall;
import com.job.jobms.exception.JobNotFoundException;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class JobService {

	@Autowired
	private JobRepo repo;	
	
	@Autowired
	private CompanyCall companyCall;
	
	@Autowired
	private ReviewCall reviewCall;
	
	public ResponseDto saveJob(Job job) {
		CompanyResponseDto com = companycall(job);
		List<ReviewResponseDto> rev = reviewcall(job);
		Job savedJob = repo.save(job);
		
		return Mapper.jobToDto2(savedJob,com ,rev);
		
	}
	
	@CircuitBreaker(name = "companyBreaker" , fallbackMethod = "companyFallback")
	@Retry(name = "companyBreaker")
	public List<ResponseDto> getJobs(){
		List<Job>  jobs = repo.findAll();
		
		return jobs.stream().map(m-> Mapper.jobToDto2(m,companycall(m),reviewcall(m))).toList();
	}
	
	public List<ResponseDto> companyFallback(Exception ex){
		ResponseDto dto = new ResponseDto();
		dto.setName("Circuit Breaker");
		dto.setDescription(ex.getMessage());
		return List.of(dto);
	}
	
	public CompanyResponseDto companycall(Job job) {
		ResponseEntity<CompanyResponseDto> company = companyCall.getCompany(job.getCompanyId());
		return company.getBody();
	}
	
	public List<ReviewResponseDto> reviewcall(Job job){
		ResponseEntity<List<ReviewResponseDto>> listOfReviews = reviewCall.getReviews(job.getCompanyId());
		return listOfReviews.getBody();
	}
	
	public ResponseDto getJob(Long id) throws JobNotFoundException{
		Job job = repo.findById(id).orElse(null);
		if(job==null) {
			throw new JobNotFoundException("Job not found with id: "+id);
		}
		return Mapper.jobToDto2(job,companycall(job),reviewcall(job));
	}
	
	public ResponseDto updateJob(Long id, Job job) throws JobNotFoundException {
		Optional<Job> opupdateJob = repo.findById(id);
		if(opupdateJob.isPresent()) {
			Job updateJob =  opupdateJob.get();
			updateJob.setName(job.getName());
			updateJob.setDescription(job.getDescription());
			updateJob.setMaxSalary(job.getMaxSalary());
			updateJob.setMinSalary(job.getMaxSalary());
			updateJob.setLocation(job.getLocation());
			updateJob.setCompanyId(job.getCompanyId());
			
			return Mapper.jobToDto2(repo.save(updateJob), companycall(updateJob), reviewcall(updateJob)) ;
		}
		else {
			throw new JobNotFoundException("Job not found with id: "+id);
		}
	}
	
	public String deleteJob(Long id) throws JobNotFoundException {
		Job job = repo.findById(id).orElse(null);
		if(job==null) {
			throw new JobNotFoundException("Job not found with id: "+id);
		}
		repo.deleteById(id);
		return "Job deleted successfully with id: "+id;
	}
	
}
