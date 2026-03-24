package com.job.jobms.DTO;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class ResponseDto {

	private String id;
	private String name;
	
	
	private String description;
	
	
	private String minSalary;
	
	
	private String maxSalary;
	
	
	private String location;

	private CompanyResponseDto company;
	
	private List<ReviewResponseDto> reviews;
	
	
	
	










	public ResponseDto(String id, String name, String description, String minSalary, String maxSalary, String location,
			Long companyId) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.minSalary = minSalary;
		this.maxSalary = maxSalary;
		this.location = location;
		
	}


	






	public ResponseDto(String id, String name, String description, String minSalary, String maxSalary, String location,
			CompanyResponseDto company, List<ReviewResponseDto> reviews) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.minSalary = minSalary;
		this.maxSalary = maxSalary;
		this.location = location;
		this.company = company;
		this.reviews = reviews;
	}









	public CompanyResponseDto getCompany() {
		return company;
	}









	public void setCompany(CompanyResponseDto company) {
		this.company = company;
	}









	public List<ReviewResponseDto> getReviews() {
		return reviews;
	}









	public void setReviews(List<ReviewResponseDto> reviews) {
		this.reviews = reviews;
	}









	public ResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	






	public ResponseDto(String id, String name, String description, String minSalary, String maxSalary, String location
			) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.minSalary = minSalary;
		this.maxSalary = maxSalary;
		this.location = location;
		
	}





	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public String getMinSalary() {
		return minSalary;
	}


	public void setMinSalary(String minSalary) {
		this.minSalary = minSalary;
	}


	public String getMaxSalary() {
		return maxSalary;
	}


	public void setMaxSalary(String maxSalary) {
		this.maxSalary = maxSalary;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}
	
	
}


