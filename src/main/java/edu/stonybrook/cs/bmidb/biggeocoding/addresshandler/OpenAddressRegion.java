package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OpenAddressRegion extends OpenAddressAddressToken {
    public OpenAddressRegion(String value) {
        super(value, false);
        this.setName("REGION");
    }
}
