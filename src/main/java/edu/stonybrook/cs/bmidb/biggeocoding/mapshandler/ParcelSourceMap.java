//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.mapshandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.ParcelResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.PersonalSettings;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.ParcelAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.ParcelAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.ParcelQueryBuilderV4;
import java.util.ArrayList;
import org.apache.solr.common.SolrDocument;
import org.json.JSONObject;

public class ParcelSourceMap extends SourceMap {
    public ParcelSourceMap() {
        this.retryCount = 3;
        this.type = SourceType.PARCEL;
        this.queryBuilder = new ParcelQueryBuilderV4();
    }

    public String buildQuery(MyAddressNew inputAddress) {
        return this.queryBuilder.totalQuery(inputAddress);
    }

    public MyResponse responseAnalyzer(MyResponse res) {
        return this.rf.ParcelAnalyze(res);
    }

    public String getCoreName() {
        PersonalSettings.getPersonalSettings().getClass();
        return "Parcel1.0.1";
    }

    public MyResponse getResponseInstance() {
        return new ParcelResponse();
    }

    public MyAddressNew getMyAddressNew() {
        return new ParcelAddressNew();
    }

    public ArrayList<AddressToken> getAddressTokens() {
        return this.generateAddressTokens(ParcelAddressToken.ParcelArray);
    }

    public MyGeolocation[] getGeolocations(JSONObject json1) {
        return this.getGeolocationsType1(json1);
    }

    public MyGeolocation[] getGeolocations(SolrDocument json0) {
        String kml = null;
        kml = json0.get("kmlgeometry").toString();
        kml = kml.replace("[", "").replace("]", "");
        String[] geolocations = kml.split(",");
        MyGeolocation[] geos = new MyGeolocation[1];
        geos[0] = new MyGeolocation();
        String lat = geolocations[0].substring(0, Math.min(10, geolocations[0].length()));
        String lon = geolocations[1].substring(0, Math.min(10, geolocations[1].length()));
        geos[0].setLatitude(Double.parseDouble(lat));
        geos[0].setLongitude(Double.parseDouble(lon));
        return geos;
    }

    public String buildPartialQuery(MyAddressNew inputAddress, int trycount) {
        return this.queryBuilder.partialQuery(inputAddress, trycount);
    }

    public double matchScores(MyResponse res) {
        return this.rf.ParcelScores(res);
    }

    public Boolean acceptableAnalyzer(MyResponse res) {
        return this.rf.parcelAcceptable(res);
    }
}
