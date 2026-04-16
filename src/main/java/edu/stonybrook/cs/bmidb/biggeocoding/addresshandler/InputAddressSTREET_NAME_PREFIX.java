package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class InputAddressSTREET_NAME_PREFIX extends InputAddressToken {
    public InputAddressSTREET_NAME_PREFIX(String value) {
        super(value, false);
        this.setName("STREET_NAME_PREFIX");
    }
}
