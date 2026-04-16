package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressRTOHN extends TigerAddressToken {
    public TigerAddressRTOHN(String value) {
        super(value.replace("[", "").replace("]", ""), true);
        this.setName("RTOHN");
    }
}
