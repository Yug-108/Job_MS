package com.review.reviewms.dto;

public class ResponseDto {

	private Long id;
	
	private String comment;
	
	private String rating;
	
	private CompanyResponseDto company;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}



	public ResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ResponseDto(Long id, String comment, String rating, CompanyResponseDto company) {
		super();
		this.id = id;
		this.comment = comment;
		this.rating = rating;
		this.company = company;
	}

	public CompanyResponseDto getCompany() {
		return company;
	}

	public void setCompany(CompanyResponseDto company) {
		this.company = company;
	}

	
	
	
	
}
