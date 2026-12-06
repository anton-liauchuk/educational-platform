package com.educational.platform.course.reviews;

import com.educational.platform.common.domain.AggregateRoot;

import jakarta.persistence.*;
import java.util.UUID;

/**
 * Represents Course Review domain model.
 */
@Entity
public class CourseReview implements AggregateRoot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private UUID uuid;

    private Integer reviewer;
    private Integer course;
    private CourseRating rating;
    private Comment comment;

    // for JPA
    private CourseReview() {

    }

    CourseReview(Double rating, String comment, Integer course, Integer reviewer) {
        this.uuid = UUID.randomUUID();
        this.course = course;
        this.reviewer = reviewer;
        this.rating = new CourseRating(rating);
        this.comment = new Comment(comment);
    }

    public void update(Double rating, String comment) {
        this.rating = new CourseRating(rating);
        this.comment = new Comment(comment);
    }

    public UUID toIdentifier() {
        return this.uuid;
    }
}
