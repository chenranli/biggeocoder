package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class SAMAddressTokenStreetName extends SAMAddressToken {
    public SAMAddressTokenStreetName(String value) {
        super(value, false);
        this.setName("StreetName");
    }
}
