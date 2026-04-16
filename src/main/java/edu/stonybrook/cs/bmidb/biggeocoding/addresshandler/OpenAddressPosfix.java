package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OpenAddressPosfix extends OpenAddressAddressToken {
    public OpenAddressPosfix(String value) {
        super(value, false);
        this.setName("POSTFIX");
    }
}
