package com.iliamalafeev.bookstore.bookstore_backend.utils.validators;

import com.iliamalafeev.bookstore.bookstore_backend.entities.Review;
import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReviewValidatorTest {

    private final ReviewValidator validator = new ReviewValidator();

    private Review buildReview(final Double rating) {
        return new Review("qa@email.com", "QA", "Tester", null, LocalDateTime.now(), rating, "Comentario");
    }

    @Test
    void supports_shouldReturnTrueOnlyForReviewClass() {
        assertTrue(validator.supports(Review.class));
        assertFalse(validator.supports(Object.class));
    }

    @Test
    void validate_shouldRejectNullZeroAndNegativeRatings() {
        for (Double invalid : new Double[] { null, 0.0, -1.0, 0.4 }) {
            Review review = buildReview(invalid);
            Errors errors = new BeanPropertyBindingResult(review, "review");
            validator.validate(review, errors);
            assertTrue(errors.hasFieldErrors("rating"));
        }
    }

    @Test
    void validate_shouldRejectRatingsAboveMaximum() {
        for (Double invalid : new Double[] { 5.1, 6.0, 10.0 }) {
            Review review = buildReview(invalid);
            Errors errors = new BeanPropertyBindingResult(review, "review");
            validator.validate(review, errors);
            assertTrue(errors.hasFieldErrors("rating"));
        }
    }

    @Test
    void validate_shouldAcceptBoundaryAndValidRatings() {
        for (Double valid : new Double[] { 0.5, 3.0, 4.5, 5.0 }) {
            Review review = buildReview(valid);
            Errors errors = new BeanPropertyBindingResult(review, "review");
            validator.validate(review, errors);
            assertFalse(errors.hasErrors());
        }
    }
}