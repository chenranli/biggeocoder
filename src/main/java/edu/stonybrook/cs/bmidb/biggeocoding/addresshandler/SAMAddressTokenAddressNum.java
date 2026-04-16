package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class SAMAddressTokenAddressNum extends SAMAddressToken {
    public SAMAddressTokenAddressNum(String value) {
        super(value, true);
        this.setName("AddressNum");
    }
}
