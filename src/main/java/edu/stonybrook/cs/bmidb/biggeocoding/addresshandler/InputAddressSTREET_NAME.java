package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class InputAddressSTREET_NAME extends InputAddressToken {
    public InputAddressSTREET_NAME(String value) {
        super(value, false);
        this.setName("STREET_NAME");
    }
}
