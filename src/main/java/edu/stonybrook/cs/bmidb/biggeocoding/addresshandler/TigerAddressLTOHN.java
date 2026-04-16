package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressLTOHN extends TigerAddressToken {
    public TigerAddressLTOHN(String value) {
        super(value.replace("[", "").replace("]", ""), true);
        this.setName("LTOHN");
    }
}
