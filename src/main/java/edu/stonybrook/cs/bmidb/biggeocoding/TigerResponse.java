package edu.stonybrook.cs.bmidb.biggeocoding;

import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;

public class TigerResponse extends MyResponse {
    private MyGeolocation[] geolocations;
    private int index = -1;
    private MyAddressNew responseAddress;
    private MyAddressNew inputAddress;
    private double score;
    private SourceType st;
    private boolean isAcceptable;

    public TigerResponse() {
    }
}
