package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class ParcelAddressPostfix extends ParcelAddressToken {
    public ParcelAddressPostfix(String value) {
        super(value, false);
        this.setName("POSTFIX");
    }
}
