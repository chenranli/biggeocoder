package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class ParcelAddressPrefix extends ParcelAddressToken {
    public ParcelAddressPrefix(String value) {
        super(value, false);
        this.setName("PREFIX");
    }
}
