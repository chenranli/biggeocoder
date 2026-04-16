package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class SAMAddressTokenZipCode extends SAMAddressToken {
    public SAMAddressTokenZipCode(String value) {
        super(value, false);
        this.setName("ZipCode");
    }
}
