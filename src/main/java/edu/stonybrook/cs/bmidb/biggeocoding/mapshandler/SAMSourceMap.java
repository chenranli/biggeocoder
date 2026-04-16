//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.mapshandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.PersonalSettings;
import edu.stonybrook.cs.bmidb.biggeocoding.SAMResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.SAMAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.SAMAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.SAMQueryBuilderV2;
import java.util.ArrayList;
import org.apache.solr.common.SolrDocument;
import org.json.JSONObject;

public class SAMSourceMap extends SourceMap {
    public SAMSourceMap() {
        this.retryCount = 4;
        this.type = SourceType.SAM;
        this.queryBuilder = new SAMQueryBuilderV2();
    }

    public String buildPartialQuery(MyAddressNew inputAddress, int trycount) {
        return this.queryBuilder.partialQuery(inputAddress, trycount);
    }

    public String buildQuery(MyAddressNew inputAddress) {
        return this.queryBuilder.totalQuery(inputAddress);
    }

    public MyResponse responseAnalyzer(MyResponse res) {
        return this.rf.SAMAddressAnalyze(res);
    }

    public Boolean acceptableAnalyzer(MyResponse res) {
        return true;
    }

    public String getCoreName() {
        PersonalSettings.getPersonalSettings().getClass();
        return "SAM0.0.6";
    }

    public MyResponse getResponseInstance() {
        return new SAMResponse();
    }

    public MyAddressNew getMyAddressNew() {
        return new SAMAddressNew();
    }

    public ArrayList<AddressToken> getAddressTokens() {
        return this.generateAddressTokens(SAMAddressToken.SAMArray);
    }

    public MyGeolocation[] getGeolocations(JSONObject json1) {
        return this.getGeolocationsType4(json1);
    }

    public double matchScores(MyResponse res) {
        return this.rf.SAMScores(res);
    }

    public MyGeolocation[] getGeolocations(SolrDocument json0) {
        MyGeolocation[] geos = new MyGeolocation[1];
        geos[0] = new MyGeolocation();
        String lat = json0.get("Latitude").toString().replace("[", "").replace("]", "");
        String lon = json0.get("Longitude").toString().replace("[", "").replace("]", "");
        geos[0].setLatitude(Double.parseDouble(lat));
        geos[0].setLongitude(Double.parseDouble(lon));
        return geos;
    }
}
