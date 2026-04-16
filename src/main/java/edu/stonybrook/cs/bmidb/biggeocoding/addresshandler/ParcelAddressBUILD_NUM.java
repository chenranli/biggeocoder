package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class ParcelAddressBUILD_NUM extends ParcelAddressToken {
    public int[] buildingnums;

    public ParcelAddressBUILD_NUM(String value) {
        super(value, true);
        this.setName("BUILD_NUM");
    }
}
