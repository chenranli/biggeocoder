package edu.stonybrook.cs.bmidb.biggeocoding;

public class ParcelResponse extends MyResponse {
    private MyGeolocation[] geolocations;
    private int index = -1;
    private double score;
    private SourceType st;
    private boolean isAcceptable;

    public ParcelResponse() {
    }
}
