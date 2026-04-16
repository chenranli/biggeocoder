package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class InputAddressZIPCODE extends InputAddressToken {
    public InputAddressZIPCODE(String value) {
        super(value, true);
        this.setName("ZIPCODE");
    }
}
