package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class SAMAddressTokenCityTownName extends SAMAddressToken {
    public SAMAddressTokenCityTownName(String value) {
        super(value, false);
        this.setName("CityTownNa");
    }
}
