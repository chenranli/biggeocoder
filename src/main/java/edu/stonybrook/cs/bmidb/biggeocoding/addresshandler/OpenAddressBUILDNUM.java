package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OpenAddressBUILDNUM extends OpenAddressAddressToken {
    public OpenAddressBUILDNUM(String value) {
        super(value, true);
        this.setName("BUILD_NUM");
    }
}
