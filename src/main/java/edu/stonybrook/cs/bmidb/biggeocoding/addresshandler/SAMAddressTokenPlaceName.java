package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class SAMAddressTokenPlaceName extends SAMAddressToken {
    public SAMAddressTokenPlaceName(String value) {
        super(value, false);
        this.setName("PlaceName");
    }
}
