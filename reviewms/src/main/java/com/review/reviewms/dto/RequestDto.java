package com.review.reviewms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RequestDto {

	@NotBlank(message = "Comment should not be blank")
	private String comment;
	@NotBlank(message = "Rating should not be blank")
	private String rating;
	@NotNull(message = "CompanyId should not be null")
	private Long companyId;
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
	public RequestDto(@NotBlank(message = "Comment should not be blank") String comment,
			@NotBlank(message = "Rating should not be blank") String rating) {
		super();
		this.comment = comment;
		this.rating = rating;
	}
	public RequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RequestDto(@NotBlank(message = "Comment should not be blank") String comment,
			@NotBlank(message = "Rating should not be blank") String rating,
			@NotNull(message = "Rating should not be null") Long companyId) {
		super();
		this.comment = comment;
		this.rating = rating;
		this.companyId = companyId;
	}
	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}

	
	
	
}
