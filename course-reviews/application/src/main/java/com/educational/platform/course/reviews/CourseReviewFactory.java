package com.educational.platform.course.reviews;

import com.educational.platform.common.exception.RelatedResourceIsNotResolvedException;
import com.educational.platform.course.reviews.course.ReviewableCourseRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Represents Course Review Factory.
 */
@Component
public class CourseReviewFactory {

    private final CurrentUserAsReviewer currentUserAsReviewer;
    private final ReviewableCourseRepository reviewableCourseRepository;

    public CourseReviewFactory(CurrentUserAsReviewer currentUserAsReviewer, ReviewableCourseRepository reviewableCourseRepository) {
        this.currentUserAsReviewer = currentUserAsReviewer;
        this.reviewableCourseRepository = reviewableCourseRepository;
    }

    /**
     * Resolves the course and reviewer and creates a review from validated values.
     */
    public CourseReview create(UUID courseId, Double rating, String comment) {
        var course = reviewableCourseRepository.findByOriginalCourseId(courseId)
                .orElseThrow(() -> new RelatedResourceIsNotResolvedException("Course cannot be found by uuid = " + courseId));

        var reviewer = currentUserAsReviewer.userAsReviewer();

        return new CourseReview(rating, comment, course.getId(), reviewer.getId());
    }

}
