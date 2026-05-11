package com.atlas.reviewms.review;

import java.util.List;

public interface ReviewService{
    Review getReview(Long reviewId);
    List<Review> getReviews(Long companyId);
    void updateReview(Long reviewId, Review review);
    void deleteReview(Long reviewId);
    void createReview(Long companyId, Review review);
}
