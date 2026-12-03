package com.iliamalafeev.bookstore.bookstore_backend.utils.validators;

import com.iliamalafeev.bookstore.bookstore_backend.entities.Review;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

/**
 * Validador de regras de negocio para avaliacoes (Review) de livros.
 */
@Component
public class ReviewValidator implements Validator {

    /** Nota minima permitida para uma avaliacao. */
    public static final double MIN_RATING = 0.5;

    /** Nota maxima permitida para uma avaliacao. */
    public static final double MAX_RATING = 5.0;

    /** Nome do campo de nota validado. */
    private static final String RATING_FIELD = "rating";

    /**
     * Verifica se a classe informada e suportada por este validador.
     *
     * @param clazz classe alvo da validacao
     * @return true se a classe for Review
     */
    @Override
    public boolean supports(final Class<?> clazz) {
        return Review.class.equals(clazz);
    }

    /**
     * Valida se a nota da avaliacao esta preenchida e dentro da faixa permitida.
     *
     * @param target instancia de Review a ser validada
     * @param errors objeto acumulador de erros de validacao
     */
    @Override
    public void validate(final Object target, final Errors errors) {
        final Review reviewForValidation = (Review) target;
        final Double rating = reviewForValidation.getRating();

        if (isBelowMinimum(rating)) {
            errors.rejectValue(RATING_FIELD, "Rating must be at least 0.5");
            return;
        }

        if (isAboveMaximum(rating)) {
            errors.rejectValue(RATING_FIELD, "Rating must be at most 5.0");
        }
    }

    private boolean isBelowMinimum(final Double rating) {
        return rating == null || rating < MIN_RATING;
    }

    private boolean isAboveMaximum(final Double rating) {
        return rating > MAX_RATING;
    }
}