//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.mapshandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.PersonalSettings;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.TigerResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.TigerAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.TigerAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.TigerQueryPrePosFixBuilderV2;
import java.util.ArrayList;
import org.apache.solr.common.SolrDocument;
import org.json.JSONObject;

public class TIGERSourceMap extends SourceMap {
    public TIGERSourceMap() {
        this.retryCount = 2;
        this.type = SourceType.TIGER;
        this.queryBuilder = new TigerQueryPrePosFixBuilderV2();
    }

    public String buildQuery(MyAddressNew inputAddress) {
        return this.queryBuilder.totalQuery(inputAddress);
    }

    public MyResponse responseAnalyzer(MyResponse res) {
        return this.rf.tigerAnalyze(res);
    }

    public String getCoreName() {
        PersonalSettings.getPersonalSettings().getClass();
        return "tiger_split_shortterm";
    }

    public MyResponse getResponseInstance() {
        return new TigerResponse();
    }

    public MyAddressNew getMyAddressNew() {
        return new TigerAddressNew();
    }

    public ArrayList<AddressToken> getAddressTokens() {
        return this.generateAddressTokens(TigerAddressToken.TIGERArray);
    }

    public MyGeolocation[] getGeolocations(JSONObject json1) {
        return this.getGeolocationsType2(json1);
    }

    public String buildPartialQuery(MyAddressNew inputAddress, int trycount) {
        return this.queryBuilder.partialQuery(inputAddress, trycount);
    }

    public double matchScores(MyResponse res) {
        return this.rf.tigerScores(res);
    }

    public Boolean acceptableAnalyzer(MyResponse res) {
        return this.rf.tigerAcceptable(res);
    }

    public MyGeolocation[] getGeolocations(SolrDocument json0) {
        String kml = null;
        kml = json0.get("kmlgeometry").toString();
        kml = kml.replace("[", "").replace("]", "");
        String[] geolocations = kml.split(" ");
        MyGeolocation[] geos = new MyGeolocation[geolocations.length];

        for(int i = 0; i < geolocations.length; ++i) {
            String geo = geolocations[i];
            String[] lonlat = geo.split("\\.");
            int intlen = lonlat[1].length();
            String londeci = lonlat[1].substring(0, intlen - 2);
            String latint = lonlat[1].substring(intlen - 2);
            double longitude = Double.valueOf(lonlat[0] + "." + londeci);
            double latitude = Double.valueOf(latint + "." + lonlat[2]);
            geos[i] = new MyGeolocation();
            geos[i].setLatitude(latitude);
            geos[i].setLongitude(longitude);
        }

        return geos;
    }
}
