//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.responsehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;

public class ResponseFacade {
    TigerResponseHandler tiger = new TigerResponseHandler();
    OSMResponseHandler osm = new OSMResponseHandler();
    ParcelResponseHandler parcel = new ParcelResponseHandler();
    OpenAddressResponseHandler openaddress = new OpenAddressResponseHandler();
    SAMResponseHandler sam = new SAMResponseHandler();

    public double tigerScores(MyResponse res) {
        return this.tiger.getMatchScore(res);
    }

    public double OSMScores(MyResponse res) {
        return this.osm.getMatchScore(res);
    }

    public double ParcelScores(MyResponse res) {
        return this.parcel.getMatchScore(res);
    }

    public double OpenAddressScores(MyResponse res) {
        return this.openaddress.getMatchScore(res);
    }

    public Boolean tigerAcceptable(MyResponse res) {
        return this.tiger.setAcceptable(res);
    }

    public Boolean parcelAcceptable(MyResponse res) {
        return this.parcel.setAcceptable(res);
    }

    public Boolean openAddressAcceptable(MyResponse res) {
        return this.openaddress.setAcceptable(res);
    }

    public Boolean osmAcceptable(MyResponse res) {
        return this.osm.setAcceptable(res);
    }

    public ResponseFacade() {
    }

    public MyResponse tigerAnalyze(MyResponse res) {
        this.tiger.chooseBestGeolocation(res);
        this.tiger.calculateDistance(res);
        return res;
    }

    public MyResponse ParcelAnalyze(MyResponse res) {
        this.parcel.chooseBestGeolocation(res);
        this.parcel.calculateDistance(res);
        return res;
    }

    public MyResponse OSMAnalyze(MyResponse res) {
        this.osm.chooseBestGeolocation(res);
        this.osm.calculateDistance(res);
        return res;
    }

    public MyResponse OpenAddressAnalyze(MyResponse res) {
        this.openaddress.chooseBestGeolocation(res);
        this.openaddress.calculateDistance(res);
        return res;
    }

    public MyResponse SAMAddressAnalyze(MyResponse res) {
        this.sam.chooseBestGeolocation(res);
        this.sam.calculateDistance(res);
        return res;
    }

    public double SAMScores(MyResponse res) {
        return this.sam.getMatchScore(res);
    }
}
