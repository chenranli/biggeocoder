package edu.stonybrook.cs.bmidb.biggeocoding;

import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;

public class MyResponse {
    private MyGeolocation bestgeolocation;
    private Double Distance;
    private MyGeolocation[] geolocations;
    private MyGeolocation[] higherLevelGeolocations;
    private Integer[] buildingnums;
    private String finalBaseNum = "";
    private String finalZipCode = "";
    private String finalbuilding = "";
    private String parameters = "";
    private String finaloutput = "";
    private Boolean perfect = false;
    private MyAddressNew responseAddress;
    private MyAddressNew inputAddress;
    private double score;
    private SourceType st;
    private boolean isAcceptable;

    public MyResponse() {
    }

    public void setGeolocations(MyGeolocation[] mygeos) {
        this.geolocations = mygeos;
    }

    public int getLengthofGeolocations() {
        return this.geolocations.length;
    }

    public MyGeolocation getGeoindex(int index) {
        return this.geolocations[index];
    }

    public MyGeolocation get_average_location() {
        MyGeolocation average = new MyGeolocation();
        double lat = (double)0.0F;
        double lon = (double)0.0F;

        MyGeolocation[] var9;
        for(MyGeolocation geo : var9 = this.geolocations) {
            lat += geo.getLatitude();
            lon += geo.getLongitude();
        }

        lat /= (double)this.geolocations.length;
        lon /= (double)this.geolocations.length;
        average.setLatitude(lat);
        average.setLongitude(lon);
        return average;
    }

    public MyAddressNew getInputAddress() {
        return this.inputAddress;
    }

    public void setInputAddress(MyAddressNew addr) {
        this.inputAddress = addr;
    }

    public MyAddressNew getResponseAddress() {
        return this.responseAddress;
    }

    public void setResponseAddress(MyAddressNew address) {
        this.responseAddress = address;
    }

    public boolean isAcceptable() {
        return this.isAcceptable;
    }

    public void setAcceptable(boolean isAcceptable) {
        this.isAcceptable = isAcceptable;
    }

    public MyGeolocation getBestgeolocation() {
        return this.bestgeolocation;
    }

    public void setBestgeolocation(MyGeolocation bestgeolocation) {
        this.bestgeolocation = bestgeolocation;
    }

    public Double getDistance() {
        return this.Distance;
    }

    public void setDistance(Double distance) {
        this.Distance = distance;
    }

    public double getScore() {
        return this.score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public SourceType getSourceType() {
        return this.st;
    }

    public void setSourceType(SourceType st) {
        this.st = st;
    }

    public MyGeolocation[] getHigherLevelGeolocations() {
        return this.higherLevelGeolocations;
    }

    public void setHigherLevelGeolocations(MyGeolocation[] higherLevelGeolocations) {
        this.higherLevelGeolocations = higherLevelGeolocations;
    }

    public String getPrintableDistance(int index, String sourceType, int mode) {
        String outputline = index + ",";
        if (this.getResponseAddress() == null) {
            outputline = outputline + this.getInputAddress().toString();
            outputline = outputline.replace('\n', ',');
        } else {
            int length = 30;
            if (mode != 0 && mode != 6) {
                if (mode != 1 && mode != 7) {
                    if (mode == 2) {
                        outputline = outputline + this.getInputAddress().toString() + ",|," + this.getResponseAddress().toString() + "," + this.finalbuilding + "," + this.finalBaseNum + "," + this.finalZipCode;
                        length = 50;
                    } else if (mode == 3 || mode == 4 || mode == 5) {
                        outputline = outputline + this.finaloutput;
                        length = 10;
                    }
                } else {
                    outputline = this.parameters;
                    length = 20;
                }
            } else {
                outputline = outputline + this.getInputAddress().toString() + ",|," + this.getResponseAddress().toString() + "," + this.finalbuilding + "," + this.finalBaseNum + "," + this.finalZipCode;
                length = 60;
            }

            outputline = outputline.replace('\n', ',');
            int commaCount = 0;

            for(int i = 0; i < outputline.length(); ++i) {
                if (outputline.charAt(i) == ',') {
                    ++commaCount;
                }
            }

            for(int i = 0; i < length - commaCount; ++i) {
                outputline = outputline + " ,";
            }

            try {
                if (mode != 3 && mode != 5) {
                    Double d = this.getDistance();
                    MyGeolocation mygeos = this.getBestgeolocation();
                    outputline = outputline + "," + mygeos.getLatitude() + "," + mygeos.getLongitude();
                    outputline = outputline + "," + sourceType + "," + d;
                    outputline = outputline + "," + (d < (double)400.0F) + "," + this.perfect;
                    outputline = outputline + "," + this.higherLevelGeolocations[0] + "," + this.higherLevelGeolocations[1] + "," + this.higherLevelGeolocations[2];
                } else {
                    MyGeolocation mygeos = this.getBestgeolocation();
                    outputline = outputline + "," + mygeos.getLatitude() + "," + mygeos.getLongitude();
                }
            } catch (NullPointerException var9) {
            }
        }

        outputline = outputline + "\n";
        outputline.replace("null", " ");
        return outputline;
    }

    public Integer[] getBuildingnums() {
        return this.buildingnums;
    }

    public void setBuildingnums(Integer[] buildingnums) {
        this.buildingnums = buildingnums;
    }

    public String getFinalbuilding() {
        return this.finalbuilding;
    }

    public void setFinalbuilding(String finalbuilding) {
        this.finalbuilding = finalbuilding;
    }

    public String getFinalBaseNum() {
        return this.finalBaseNum;
    }

    public void setFinalBaseNum(String finalBaseNum) {
        this.finalBaseNum = finalBaseNum;
    }

    public String getFinalZipCode() {
        return this.finalZipCode;
    }

    public void setFinalZipCode(String finalZipCode) {
        this.finalZipCode = finalZipCode;
    }

    public String getParameters() {
        return this.parameters;
    }

    public void setParameters(String parameters) {
        this.parameters = parameters;
    }

    public Boolean getPerfect() {
        return this.perfect;
    }

    public void setPerfect(Boolean perfect) {
        this.perfect = perfect;
    }

    public String getFinaloutput() {
        return this.finaloutput;
    }

    public void setFinaloutput(String finaloutput) {
        this.finaloutput = finaloutput;
    }
}