package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

import java.util.ArrayList;

public class TigerAddressNew extends MyAddressNew {
    private ArrayList<AddressToken> tokens;

    public TigerAddressNew() {
    }

    public String toString() {
        String output = "";

        for(AddressToken address : this.tokens) {
            output = output + address.toString() + "\n";
        }

        return output;
    }

    public ArrayList<AddressToken> getTokens() {
        return this.tokens;
    }

    public void setTokens(ArrayList<AddressToken> tokens) {
        this.tokens = tokens;
    }
}
