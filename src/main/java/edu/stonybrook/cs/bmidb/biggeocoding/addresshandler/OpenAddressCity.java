package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OpenAddressCity extends OpenAddressAddressToken {
    public OpenAddressCity(String value) {
        super(value, false);
        this.setName("CITY");
    }
}
