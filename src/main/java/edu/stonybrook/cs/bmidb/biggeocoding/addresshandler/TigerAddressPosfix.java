package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressPosfix extends TigerAddressToken {
    public TigerAddressPosfix(String value) {
        super(value, false);
        this.setName("POSFIX");
    }
}