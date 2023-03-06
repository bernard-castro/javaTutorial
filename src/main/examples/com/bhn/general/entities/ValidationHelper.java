package com.bhn.general.entities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.sf.oval.ConstraintViolation;
import net.sf.oval.Validator;

/**
 * Helper class to validate an entity.
 */
public class ValidationHelper {
    private final static Validator validator = new Validator();
    
    public static List<ErrorDetails> validate(Object obj) {
        List<ConstraintViolation> violations = validator.validate(obj);
        return getAllErrors(violations);
    }

    /**
     * Creates a list of ErrorDetails objects given a list of violations
     * 
     * @param violations
     *            A list of ConstraintViolation objects
     * @return A list of ErrorDetails objects
     */
    private static List<ErrorDetails> getAllErrors(List<ConstraintViolation> violations) {
        List<ErrorDetails> errors = new ArrayList<ErrorDetails>();

        if (violations == null || violations.isEmpty()) {
            return errors;
        }

        for (ConstraintViolation violation : violations) {
            if (violation.getCauses() != null) {
                List<ConstraintViolation> childViolations = Arrays.asList(violation.getCauses());
                errors.addAll(getAllErrors(childViolations));
            } else {
                errors.add(getErrorDetails(violation));
            }
        }

        return errors;
    }

    /**
     * Assigns the error code and message to an ErrorDetails object.
     * 
     * @param violation
     *            the ConstraintViolation object
     * @return An ErrorDetails object
     */
    private static ErrorDetails getErrorDetails(ConstraintViolation violation) {
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.errorCode = violation.getErrorCode();
        errorDetails.message = violation.getMessage();
        return errorDetails;
    }

}
