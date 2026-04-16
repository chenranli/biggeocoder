package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OSMAddressStreetName extends OSMAddressToken {
    public OSMAddressStreetName(String value) {
        super(value, false);
        this.setName("addr_street");
    }
}
