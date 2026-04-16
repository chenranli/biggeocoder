package edu.stonybrook.cs.bmidb.biggeocoding.myexceptions;

public class OutofCountryException extends RuntimeException {
    public OutofCountryException(String message) {
        super(message);
    }
}
