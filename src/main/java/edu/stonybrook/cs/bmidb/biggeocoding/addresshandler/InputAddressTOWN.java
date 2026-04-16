package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class InputAddressTOWN extends InputAddressToken {
    public InputAddressTOWN(String value) {
        super(value, false);
        this.setName("TOWN");
    }
}
