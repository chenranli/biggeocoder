package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

import java.util.ArrayList;

public class OpenAddressNew extends MyAddressNew {
    private ArrayList<AddressToken> tokens;

    public OpenAddressNew() {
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
