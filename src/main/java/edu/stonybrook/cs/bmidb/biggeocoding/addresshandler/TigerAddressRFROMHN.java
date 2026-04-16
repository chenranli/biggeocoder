package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressRFROMHN extends TigerAddressToken {
    public TigerAddressRFROMHN(String value) {
        super(value.replace("[", "").replace("]", ""), true);
        this.setName("RFROMHN");
    }
}
