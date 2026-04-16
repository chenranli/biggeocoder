package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OpenAddressStreet extends OpenAddressAddressToken {
    public OpenAddressStreet(String value) {
        super(value, false);
        this.setName("STREET");
    }
}
