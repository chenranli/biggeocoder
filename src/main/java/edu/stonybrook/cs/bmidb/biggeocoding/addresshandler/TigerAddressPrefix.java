package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressPrefix extends TigerAddressToken {
    public TigerAddressPrefix(String value) {
        super(value, false);
        this.setName("PREFIX");
    }
}
