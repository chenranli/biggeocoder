package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class SAMAddressTokenCountyName extends SAMAddressToken {
    public SAMAddressTokenCountyName(String value) {
        super(value, false);
        this.setName("CountyName");
    }
}
