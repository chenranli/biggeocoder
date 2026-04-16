//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.responsehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;

public interface ResponseHandler {
    void assignScore(MyResponse var1);

    double getMatchScore(MyResponse var1);

    Boolean setAcceptable(MyResponse var1);

    void setBestGeolocation(MyResponse var1, int var2, int var3, int var4, int var5);

    void chooseBestGeolocation(MyResponse var1);

    default double calculateDistance(MyResponse response) {
        MyGeolocation BestLocation = response.getBestgeolocation();
        MyGeolocation inputLocation = response.getInputAddress().getGeolocation();
        Double lat = Math.toRadians(BestLocation.getLatitude());
        Double lat2 = Math.toRadians(inputLocation.getLatitude());
        Double dlon = Math.toRadians(BestLocation.getLongitude() - inputLocation.getLongitude());
        Double dlat = lat - lat2;
        Double a = Math.sin(dlat / (double)2.0F) * Math.sin(dlat / (double)2.0F) + Math.cos(lat) * Math.cos(lat2) * Math.sin(dlon / (double)2.0F) * Math.sin(dlon / (double)2.0F);
        Double c = (double)2.0F * Math.atan2(Math.sqrt(a), Math.sqrt((double)1.0F - a));
        int R = 6371000;
        Double d = (double)R * c;
        response.setDistance(d);
        return d;
    }
}
