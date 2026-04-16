package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OSMAddressZipcode extends OSMAddressToken {
    public OSMAddressZipcode(String value) {
        super(value, true);
        this.setName("addr_postcode1");
    }
}
