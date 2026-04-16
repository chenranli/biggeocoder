package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class SAMAddressTokenState extends SAMAddressToken {
    public SAMAddressTokenState(String value) {
        super(value, false);
        this.setName("State");
    }
}
