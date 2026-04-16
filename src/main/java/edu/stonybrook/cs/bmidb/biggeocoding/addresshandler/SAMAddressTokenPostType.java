package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class SAMAddressTokenPostType extends SAMAddressToken {
    public SAMAddressTokenPostType(String value) {
        super(value, false);
        this.setName("PostType");
    }
}
