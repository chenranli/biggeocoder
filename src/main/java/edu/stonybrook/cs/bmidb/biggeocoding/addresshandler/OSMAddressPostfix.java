package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OSMAddressPostfix extends OSMAddressToken {
    public OSMAddressPostfix(String value) {
        super(value, false);
        this.setName("postfix");
    }
}
