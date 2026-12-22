package com.advancedJava.DatabaseFinal.expections;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BadPatientVitalsRequest extends Exception{
    public BadPatientVitalsRequest(String message){super(message);}
}
