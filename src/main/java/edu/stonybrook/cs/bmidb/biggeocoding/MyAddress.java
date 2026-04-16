package edu.stonybrook.cs.bmidb.biggeocoding;

import java.util.ArrayList;

public class MyAddress<T> {
    private MyGeolocation geolocation;
    private ArrayList<T> tokenList = new ArrayList();

    public MyAddress() {
    }

    public String toString() {
        String str = "";

        for(T feature : this.tokenList) {
            str = str + feature.toString() + "\n";
        }

        return str;
    }

    public MyGeolocation getGeolocation() {
        return this.geolocation;
    }

    public void setGeolocation(MyGeolocation geolocation) {
        this.geolocation = geolocation;
    }

    public ArrayList<T> getTokenList() {
        return this.tokenList;
    }

    public void setTokenList(ArrayList<T> tokenList) {
        this.tokenList = tokenList;
    }
}
