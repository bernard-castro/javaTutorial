package com.bhn.general.entities;

import java.io.Serializable;

/**
 * Class to capture the input validation errors.
 * 
 */

public class ErrorDetails implements Serializable {
    
    private static final long serialVersionUID = 7719749263477824260L;

    public String errorCode;
    
    public String message;

    public ErrorDetails(){}
    
    public ErrorDetails(String errorCode, String message) {
        this.errorCode = errorCode;
        this.message = message;
    }

    @Override
    public String toString() {
        
        return "Eror details: error code: " + this.errorCode + ", message: "+this.message;
    }
    
    
}
