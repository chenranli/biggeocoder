package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OSMAddressNAME extends OSMAddressToken {
    public OSMAddressNAME(String value) {
        super(value, false);
        this.setName("name");
    }
}
