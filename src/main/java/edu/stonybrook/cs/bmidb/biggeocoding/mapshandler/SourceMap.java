//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.mapshandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.QueryBuilder;
import edu.stonybrook.cs.bmidb.biggeocoding.responsehandler.ResponseFacade;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import org.apache.solr.common.SolrDocument;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class SourceMap {
    protected int retryCount;
    protected SourceType type;
    protected QueryBuilder queryBuilder;
    protected ResponseFacade rf = new ResponseFacade();

    public SourceMap() {
    }

    public abstract String buildPartialQuery(MyAddressNew var1, int var2);

    public abstract String buildQuery(MyAddressNew var1);

    public abstract MyResponse responseAnalyzer(MyResponse var1);

    public abstract Boolean acceptableAnalyzer(MyResponse var1);

    public abstract String getCoreName();

    public abstract MyResponse getResponseInstance();

    public abstract MyAddressNew getMyAddressNew();

    public abstract ArrayList<AddressToken> getAddressTokens();

    public abstract MyGeolocation[] getGeolocations(JSONObject var1);

    public abstract double matchScores(MyResponse var1);

    public int getRetryCount() {
        return this.retryCount;
    }

    public SourceType getSourceType() {
        return this.type;
    }

    protected ArrayList<AddressToken> generateAddressTokens(Class<?>[] classAbstracts) {
        ArrayList<AddressToken> ans = new ArrayList();

        for(Class<?> classAbstract : classAbstracts) {
            try {
                AddressToken temp = (AddressToken)classAbstract.getConstructors()[0].newInstance(new String(""));
                temp.setVal((String)null);
                ans.add(temp);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | SecurityException | InstantiationException e) {
                ((Exception)e).printStackTrace();
            }
        }

        return ans;
    }

    protected MyGeolocation[] getGeolocationsType1(JSONObject json1) {
        String kml = null;

        try {
            kml = json1.getJSONArray("kmlgeometry").get(0).toString();
        } catch (JSONException e) {
            e.printStackTrace();
        }

        String[] geolocations = kml.split(",");
        MyGeolocation[] geos = new MyGeolocation[1];
        geos[0] = new MyGeolocation();
        String lat = geolocations[0].substring(0, Math.min(10, geolocations[0].length()));
        String lon = geolocations[1].substring(0, Math.min(10, geolocations[1].length()));
        geos[0].setLatitude(Double.parseDouble(lat));
        geos[0].setLongitude(Double.parseDouble(lon));
        return geos;
    }

    protected MyGeolocation[] getGeolocationsType2(JSONObject json1) {
        String kml = null;

        try {
            kml = json1.getJSONArray("kmlgeometry").get(0).toString();
        } catch (JSONException e) {
            e.printStackTrace();
        }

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

    protected MyGeolocation[] getGeolocationsType3(JSONObject json1) {
        MyGeolocation[] geos = new MyGeolocation[1];
        geos[0] = new MyGeolocation();

        try {
            String lat = json1.getJSONArray("LAT").get(0).toString();
            String lon = json1.getJSONArray("LON").get(0).toString();
            geos[0].setLatitude(Double.parseDouble(lat));
            geos[0].setLongitude(Double.parseDouble(lon));
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return geos;
    }

    protected MyGeolocation[] getGeolocationsType4(JSONObject json1) {
        MyGeolocation[] geos = new MyGeolocation[1];
        geos[0] = new MyGeolocation();

        try {
            String lat = json1.getJSONArray("Latitude").get(0).toString();
            String lon = json1.getJSONArray("Longitude").get(0).toString();
            geos[0].setLatitude(Double.parseDouble(lat));
            geos[0].setLongitude(Double.parseDouble(lon));
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return geos;
    }

    public MyGeolocation[] getGeolocations(SolrDocument json0) {
        return null;
    }
}
