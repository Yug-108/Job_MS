package com.review.reviewms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.review.reviewms.dto.Mapper;
import com.review.reviewms.dto.RequestDto;
import com.review.reviewms.dto.ResponseDto;
import com.review.reviewms.exceptions.CompanyException;
import com.review.reviewms.exceptions.ReviewNotFound;
import com.review.reviewms.service.ReviewService;

import jakarta.validation.Valid;

@RestController
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    // CREATE REVIEW
    @PostMapping("/review")
    public ResponseEntity<ResponseDto> save(@Valid
            @RequestBody RequestDto request
    ){

        ResponseDto response =
                service.postReview(Mapper.dtoToReview(request));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET SINGLE REVIEW
    @GetMapping("/review/{reviewId}")
    public ResponseEntity<ResponseDto> getReview(
            @PathVariable Long reviewId
    ) throws ReviewNotFound{

        ResponseDto response = service.getReview(reviewId);
        return response!=null? ResponseEntity.ok(response):ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // GET ALL REVIEWS
    @GetMapping("/review")
    public ResponseEntity<List<ResponseDto>> getReviews(
    		@RequestParam("companyId") Long companyId
    ) throws CompanyException{

        List<ResponseDto> reviews = service.reviews(companyId);
        return reviews!=null? ResponseEntity.ok(reviews):ResponseEntity.status(HttpStatus.BAD_REQUEST).body(reviews);
    }

    // UPDATE REVIEW
    @PutMapping("/review/{reviewId}")
    public ResponseEntity<ResponseDto> update(
            @PathVariable Long reviewId,
            @RequestBody RequestDto request
    ) throws ReviewNotFound{

        ResponseDto response =
                service.updateReview(reviewId, Mapper.dtoToReview(request));

        return response!=null? ResponseEntity.ok(response):ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    @DeleteMapping("/review/{reviewId}")
    public ResponseEntity<String> delete(
            @PathVariable Long reviewId) throws ReviewNotFound{
    	
    	String response = service.deleteReview(reviewId);
    	return response!=null?ResponseEntity.ok(response):ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}