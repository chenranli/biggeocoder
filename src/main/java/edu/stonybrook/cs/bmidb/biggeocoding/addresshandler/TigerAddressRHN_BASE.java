package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressRHN_BASE extends TigerAddressToken {
    public TigerAddressRHN_BASE(String value) {
        super(value.replace("[", "").replace("]", ""), true);
        this.setName("RHN_BASE");
    }
}
