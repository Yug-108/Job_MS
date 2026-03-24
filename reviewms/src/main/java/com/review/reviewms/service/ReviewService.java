package com.review.reviewms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.review.reviewms.call.CompanyCall;
import com.review.reviewms.dto.CompanyResponseDto;
import com.review.reviewms.dto.Mapper;
import com.review.reviewms.dto.ResponseDto;
import com.review.reviewms.exceptions.CompanyException;
import com.review.reviewms.exceptions.ReviewNotFound;
import com.review.reviewms.repo.ReviewRepo;
import com.review.reviewms.review.Review;

@Service
public class ReviewService {

	@Autowired
	private ReviewRepo repo;
	
	@Autowired
	private CompanyCall call;
	
	public CompanyResponseDto callCompanyMs(Long companyId) {
		
		return call.getCompany(companyId).getBody();
		
	}
	
	public ResponseDto postReview(Review review){
		CompanyResponseDto companyResponseDto = callCompanyMs(review.getCompanyId());
		return Mapper.reviewToDto2( repo.save(review), companyResponseDto);
	}
	
	public ResponseDto getReview(Long reviewId) throws ReviewNotFound{
		Review review = repo.findById(reviewId).orElseThrow(()->new ReviewNotFound("Review not found with id: "+reviewId));
		return Mapper.reviewToDto2(review, callCompanyMs(review.getCompanyId()));
		
	}
	
	public List<ResponseDto> reviews(Long companyId){

		
		List<Review> reviews = repo.findByCompanyId(companyId);
//		if(reviews==null) {
//			throw new CompanyException("Cannot find this comapany with id: "+companyId);
//		}
		return reviews.stream().map(m->Mapper.reviewToDto2(m,callCompanyMs(m.getCompanyId()))).toList();
	}
	
	public ResponseDto updateReview(Long reviewId, Review review) throws ReviewNotFound{
		Review updateReview = repo.findById(reviewId).orElseThrow(()->new ReviewNotFound("Review not found with id: "+reviewId));
		updateReview.setRating(review.getRating());
		updateReview.setComment(review.getComment());
		updateReview.setCompanyId(review.getCompanyId());
		
		return Mapper.reviewToDto2( repo.save(updateReview), callCompanyMs(updateReview.getCompanyId()));
	
	}
	
	public String deleteReview(Long reviewId) throws ReviewNotFound{
		repo.findById(reviewId).orElseThrow(()->new ReviewNotFound("Review not found with id: "+reviewId));
		repo.deleteById(reviewId);
		return "Review deleted successfully with id: "+reviewId;
	}
}
