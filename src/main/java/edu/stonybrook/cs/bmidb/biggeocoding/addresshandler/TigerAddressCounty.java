package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressCounty extends TigerAddressToken {
    public TigerAddressCounty(String value) {
        super(value, false);
        this.setName("County");
    }
}
