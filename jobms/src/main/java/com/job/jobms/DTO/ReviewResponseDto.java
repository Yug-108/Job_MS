package com.job.jobms.DTO;

public class ReviewResponseDto {

	private Long id;
	
	private String comment;
	
	private String rating;
	
	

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



	public ReviewResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ReviewResponseDto(Long id, String comment, String rating) {
		super();
		this.id = id;
		this.comment = comment;
		this.rating = rating;
		
	}

	
	
	
	
}
