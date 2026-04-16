package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressLFROMHN extends TigerAddressToken {
    public TigerAddressLFROMHN(String value) {
        super(value.replace("[", "").replace("]", ""), true);
        this.setName("LFROMHN");
    }
}
