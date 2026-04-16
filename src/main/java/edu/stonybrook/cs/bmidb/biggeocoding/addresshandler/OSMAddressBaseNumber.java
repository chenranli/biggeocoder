package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OSMAddressBaseNumber extends OSMAddressToken {
    public OSMAddressBaseNumber(String value) {
        super(value, true);
        this.setName("addr_base_number");
    }
}
