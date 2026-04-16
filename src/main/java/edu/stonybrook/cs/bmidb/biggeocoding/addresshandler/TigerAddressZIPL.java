package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressZIPL extends TigerAddressToken {
    public TigerAddressZIPL(String value) {
        super(value, true);
        this.setName("ZIPL");
    }
}
