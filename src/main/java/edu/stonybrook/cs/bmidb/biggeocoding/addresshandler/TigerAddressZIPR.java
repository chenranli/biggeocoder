package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressZIPR extends TigerAddressToken {
    public TigerAddressZIPR(String value) {
        super(value, true);
        this.setName("ZIPR");
    }
}
