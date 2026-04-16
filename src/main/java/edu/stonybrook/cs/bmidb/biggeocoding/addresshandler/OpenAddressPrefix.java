package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OpenAddressPrefix extends OpenAddressAddressToken {
    public OpenAddressPrefix(String value) {
        super(value, false);
        this.setName("PREFIX");
    }
}
