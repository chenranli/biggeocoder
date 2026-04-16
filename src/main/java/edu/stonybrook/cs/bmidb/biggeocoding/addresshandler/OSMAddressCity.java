package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OSMAddressCity extends OSMAddressToken {
    public OSMAddressCity(String value) {
        super(value, false);
        this.setName("addr_city");
    }
}
