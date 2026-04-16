package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import java.util.ArrayList;

public class MyAddressNew {
    private ArrayList<AddressToken> tokens;
    private MyGeolocation geolocation;

    public MyAddressNew() {
    }

    public String toString() {
        String output = "";

        for(AddressToken address : this.tokens) {
            output = output + address.toString() + "\n";
        }

        output = output + this.geolocation.toString() + "\n";
        return output;
    }

    public ArrayList<AddressToken> getTokens() {
        return this.tokens;
    }

    public void setTokens(ArrayList<AddressToken> tokens) {
        this.tokens = tokens;
    }

    public MyGeolocation getGeolocation() {
        return this.geolocation;
    }

    public void setGeolocation(MyGeolocation geolocation) {
        this.geolocation = geolocation;
    }
}
