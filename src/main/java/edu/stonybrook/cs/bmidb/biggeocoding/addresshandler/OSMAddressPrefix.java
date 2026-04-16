package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OSMAddressPrefix extends OSMAddressToken {
    public OSMAddressPrefix(String value) {
        super(value, false);
        this.setName("prefix");
    }
}
