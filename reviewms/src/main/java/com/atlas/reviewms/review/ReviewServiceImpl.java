package com.atlas.reviewms.review;

import java.util.List;

import org.springframework.stereotype.Service;

import com.atlas.reviewms.ResourceNotFoundException;

@Service
public class ReviewServiceImpl implements ReviewService {
    private ReviewRepository reviewRepo;

    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepo = reviewRepository;
    }

    @Override
    public Review getReview(Long reviewId) {
        return reviewRepo.findById(reviewId)
            .orElseThrow(() -> new ResourceNotFoundException("Could not find review with given ID."));
    }

    @Override
    public List<Review> getReviews(Long companyId) {
        List<Review> reviews = reviewRepo.findByCompanyId(companyId);
        return reviews;
    }

    @Override
    public void updateReview(Long reviewId, Review review) {
        if (reviewRepo.existsById(reviewId))
        {
            review.setId(reviewId);
            reviewRepo.save(review);
        }
        else
            throw new ResourceNotFoundException("Could not find review with given ID.");
    }

    @Override
    public void deleteReview(Long reviewId) {
        if (reviewRepo.existsById(reviewId))
            reviewRepo.deleteById(reviewId);
        else
            throw new ResourceNotFoundException("Could not find review with given ID.");
    }

    @Override
    public void createReview(Long companyId, Review review) {
        review.setCompanyId(companyId);
        review.setId(null);
        reviewRepo.save(review);
    }

}
