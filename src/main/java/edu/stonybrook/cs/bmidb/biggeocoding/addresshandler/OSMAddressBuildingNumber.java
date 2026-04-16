package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OSMAddressBuildingNumber extends OSMAddressToken {
    public OSMAddressBuildingNumber(String value) {
        super(value, true);
        this.setName("addr_building_number");
    }
}
