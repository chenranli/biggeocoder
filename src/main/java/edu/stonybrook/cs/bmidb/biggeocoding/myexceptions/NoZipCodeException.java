package edu.stonybrook.cs.bmidb.biggeocoding.myexceptions;

public class NoZipCodeException extends RuntimeException {
    public NoZipCodeException(String message) {
        super(message);
    }
}
