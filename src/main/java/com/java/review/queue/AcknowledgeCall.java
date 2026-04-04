package com.java.review.queue;

import java.util.Date;

public class AcknowledgeCall {

    public String envelopeId;
    public Date timeOfCall;

    public AcknowledgeCall(String envelopeId, Date timeOfCall) {
        this.envelopeId = envelopeId;
        this.timeOfCall = timeOfCall;
    }
}
