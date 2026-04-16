//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.mapshandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.OpenAddressResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.PersonalSettings;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.OpenAddressAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.OpenAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.OpenAddressQueryBuilderV2;
import java.util.ArrayList;
import org.apache.solr.common.SolrDocument;
import org.json.JSONObject;

public class OpenAddressSourceMap extends SourceMap {
    public OpenAddressSourceMap() {
        this.retryCount = 2;
        this.type = SourceType.OpenAddress;
        this.queryBuilder = new OpenAddressQueryBuilderV2();
    }

    public String buildPartialQuery(MyAddressNew inputAddress, int trycount) {
        return this.queryBuilder.partialQuery(inputAddress, trycount);
    }

    public String buildQuery(MyAddressNew inputAddress) {
        return this.queryBuilder.totalQuery(inputAddress);
    }

    public MyResponse responseAnalyzer(MyResponse res) {
        return this.rf.OpenAddressAnalyze(res);
    }

    public String getCoreName() {
        PersonalSettings.getPersonalSettings().getClass();
        return "OpenAddressShortTerm";
    }

    public MyResponse getResponseInstance() {
        return new OpenAddressResponse();
    }

    public MyAddressNew getMyAddressNew() {
        return new OpenAddressNew();
    }

    public ArrayList<AddressToken> getAddressTokens() {
        return this.generateAddressTokens(OpenAddressAddressToken.OpenAddressArray);
    }

    public MyGeolocation[] getGeolocations(JSONObject json1) {
        return this.getGeolocationsType3(json1);
    }

    public double matchScores(MyResponse res) {
        return this.rf.OpenAddressScores(res);
    }

    public Boolean acceptableAnalyzer(MyResponse res) {
        return this.rf.openAddressAcceptable(res);
    }

    public MyGeolocation[] getGeolocations(SolrDocument json0) {
        MyGeolocation[] geos = new MyGeolocation[1];
        geos[0] = new MyGeolocation();
        String lat = json0.get("LAT").toString().replace("[", "").replace("]", "");
        String lon = json0.get("LON").toString().replace("[", "").replace("]", "");
        geos[0].setLatitude(Double.parseDouble(lat));
        geos[0].setLongitude(Double.parseDouble(lon));
        return geos;
    }
}
