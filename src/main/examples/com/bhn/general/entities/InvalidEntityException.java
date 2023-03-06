package com.bhn.general.entities;

import java.util.List;


/**
 * This exception is thrown when the information contained in a entity is not valid.
 *
 */
public class InvalidEntityException extends EntityException {

    /**
     * A list of errors that occurred to cause the entity to be invalid.
     */
    public final List<ErrorDetails> violations;


    /**
     * Constructs an instance of <code>InvalidEntityException</code> with the specified detail message and
     * set of invalid fields (entity attribute names).
     *
     * @param tag The localization tag for the detailed message string.
     * @param violations A list of the violations found in the entity.
     */
    public InvalidEntityException(String tag, List<ErrorDetails> violations) {
        super(tag);
        this.violations = violations;
    }

}
