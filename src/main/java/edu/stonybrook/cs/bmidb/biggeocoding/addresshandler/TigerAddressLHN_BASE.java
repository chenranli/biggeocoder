package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressLHN_BASE extends TigerAddressToken {
    public TigerAddressLHN_BASE(String value) {
        super(value.replace("[", "").replace("]", ""), true);
        this.setName("LHN_BASE");
    }
}
