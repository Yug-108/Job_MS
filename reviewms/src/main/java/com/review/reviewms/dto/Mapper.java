package com.review.reviewms.dto;

import com.review.reviewms.review.Review;

public class Mapper {

	public static ResponseDto reviewToDto(Review review) {
		ResponseDto dto = new ResponseDto();
		dto.setId(review.getId());
		dto.setComment(review.getComment());
		dto.setRating(review.getRating());
		
		return dto;
	}
	
	public static Review dtoToReview(RequestDto dto) {
		Review review = new Review();
		review.setComment(dto.getComment());
		review.setRating(dto.getRating());
		review.setCompanyId(dto.getCompanyId());
		return review;
	}
	
	public static ResponseDto reviewToDto2(Review review, CompanyResponseDto companyDto ) {
		ResponseDto dto = new ResponseDto();
		dto.setId(review.getId());
		dto.setComment(review.getComment());
		dto.setRating(review.getRating());
		dto.setCompany(companyDto);
		
		return dto;
	}
}
