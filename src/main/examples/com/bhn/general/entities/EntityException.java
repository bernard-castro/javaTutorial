package com.bhn.general.entities;


/**
 * This abstract exception class represents all entity related exceptions.
 */
public abstract class EntityException extends RuntimeException {

    /**
     * Constructs an instance of <code>EntityException</code> with the specified detail message.
     *
     * @param tag The localization tag for the detailed message string.
     */
    protected EntityException(String tag) {
        super(tag);
    }


}
