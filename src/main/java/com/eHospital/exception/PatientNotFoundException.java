package com.eHospital.exception;

public class PatientNotFoundException extends RuntimeException{

    //we catch the error message from the patient not found exception class and pass that message to parent class from super key word)
    public PatientNotFoundException(String message){
        super(message);

    }
}
