//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.responsehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.DecisionTree;
import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.TigerAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.TigerAddressToken;
import java.util.ArrayList;

public class TigerResponseHandler implements ResponseHandler {
    private String finalBaseNum = "null";
    private String finalZipCode = "null";
    private int finalBuildingNum = -1;

    public TigerResponseHandler() {
    }

    public void assignScore(MyResponse response) {
    }

    public int longestCommonSubsequence(String A, String B) {
        int n = A.length();
        int m = B.length();
        int[][] f = new int[n + 1][m + 1];

        for(int i = 1; i <= n; ++i) {
            for(int j = 1; j <= m; ++j) {
                f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
                if (A.charAt(i - 1) == B.charAt(j - 1)) {
                    f[i][j] = f[i - 1][j - 1] + 1;
                }
            }
        }

        return f[n][m];
    }

    public Boolean setAcceptable(MyResponse response) {
        Boolean accept = true;
        TigerAddressNew myaddress = (TigerAddressNew)response.getResponseAddress();
        MyAddressNew inputaddress = response.getInputAddress();
        ArrayList<AddressToken> responsetokens = myaddress.getTokens();
        ArrayList<AddressToken> inputtokens = inputaddress.getTokens();
        String instreet = ((AddressToken)inputtokens.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String resstreet = ((AddressToken)responsetokens.get(TigerAddressToken.FULL_NAME_ID)).getVal();
        if (this.longestCommonSubsequence(instreet, resstreet) <= 0) {
            accept = false;
        }

        response.setAcceptable(accept);
        return accept;
    }

    public void setBestGeolocation(MyResponse response, int start, int end, int target, int num) {
        MyGeolocation bestGeolocation = new MyGeolocation();
        double step = (double)Math.abs(end - start) / (double)(num - 1);
        double realstep = (double)(end - start) / (double)(num - 1);
        int i = (int)((double)Math.abs(target - start) / step);
        if (i >= num - 1) {
            this.finalBuildingNum = end;
            MyGeolocation finalGeo = response.getGeoindex(num - 1);
            bestGeolocation.setLatitude(finalGeo.getLatitude());
            bestGeolocation.setLongitude(finalGeo.getLongitude());
        } else {
            double left = (double)Math.abs(target - start) - (double)i * step;
            double right = (double)(i + 1) * step - (double)Math.abs(target - start);
            double ratio = left / (left + right);
            MyGeolocation Geoi = response.getGeoindex(i);
            MyGeolocation Geoip1 = response.getGeoindex(i + 1);
            double latnew = Geoi.getLatitude() + ratio * (Geoip1.getLatitude() - Geoi.getLatitude());
            double lonnew = Geoi.getLongitude() + ratio * (Geoip1.getLongitude() - Geoi.getLongitude());
            bestGeolocation.setLatitude(latnew);
            bestGeolocation.setLongitude(lonnew);
            this.finalBuildingNum = target;
        }

        response.setBestgeolocation(bestGeolocation);
    }

    public void chooseBestGeolocation(MyResponse response) {
        this.finalBaseNum = "null";
        this.finalZipCode = "null";
        this.finalBuildingNum = -1;
        MyAddressNew myaddress = response.getResponseAddress();
        MyAddressNew inputaddress = response.getInputAddress();
        ArrayList<AddressToken> tokenlist = myaddress.getTokens();
        ArrayList<AddressToken> inputtokens = inputaddress.getTokens();
        int target = 0;
        target = Integer.parseInt(((AddressToken)inputtokens.get(InputAddressToken.BUILDING_NUM_ID)).getVal());
        Boolean flagl = false;
        Boolean flagr = false;
        int lfrom = -1;
        int lto = -1;
        int rfrom = -1;
        int rto = -1;

        try {
            if (((AddressToken)tokenlist.get(TigerAddressToken.LFROMHN_ID)).getVal() != null) {
                lfrom = Integer.parseInt(((AddressToken)tokenlist.get(TigerAddressToken.LFROMHN_ID)).getVal());
                lto = Integer.parseInt(((AddressToken)tokenlist.get(TigerAddressToken.LTOHN_ID)).getVal());
                if (lfrom <= target && lto >= target) {
                    flagl = true;
                }

                if (lto <= target && lfrom >= target) {
                    flagl = true;
                }
            }
        } catch (Exception var15) {
        }

        try {
            if (((AddressToken)tokenlist.get(TigerAddressToken.RFROMHN_ID)).getVal() != null) {
                rfrom = Integer.parseInt(((AddressToken)tokenlist.get(TigerAddressToken.RFROMHN_ID)).getVal());
                rto = Integer.parseInt(((AddressToken)tokenlist.get(TigerAddressToken.RTOHN_ID)).getVal());
                if (rfrom <= target && rto >= target) {
                    flagr = true;
                }

                if (rto <= target && rfrom >= target) {
                    flagr = true;
                }
            }
        } catch (Exception var14) {
        }

        if (flagl && flagr) {
            if (lfrom % 2 == lto % 2 && target % 2 == lfrom % 2) {
                flagr = false;
            } else if (rfrom % 2 == rto % 2 && target % 2 == rfrom % 2) {
                flagl = false;
            }
        }

        if (flagl) {
            if (((AddressToken)tokenlist.get(TigerAddressToken.LHN_BASE_ID)).getVal() != null) {
                this.finalBaseNum = ((AddressToken)tokenlist.get(TigerAddressToken.LHN_BASE_ID)).getVal();
            } else {
                this.finalBaseNum = "null";
            }

            this.finalZipCode = ((AddressToken)tokenlist.get(TigerAddressToken.ZIPL_ID)).getVal();
            this.setBestGeolocation(response, lfrom, lto, target, response.getLengthofGeolocations());
        } else if (flagr) {
            if (((AddressToken)tokenlist.get(TigerAddressToken.RHN_BASE_ID)).getVal() != null) {
                this.finalBaseNum = ((AddressToken)tokenlist.get(TigerAddressToken.RHN_BASE_ID)).getVal();
            } else {
                this.finalBaseNum = "null";
            }

            this.finalZipCode = ((AddressToken)tokenlist.get(TigerAddressToken.ZIPR_ID)).getVal();
            this.setBestGeolocation(response, rfrom, rto, target, response.getLengthofGeolocations());
        } else {
            MyGeolocation averagelocation = null;
            if (lto != -1 && lfrom != -1) {
                if (Math.abs(lto - target) < Math.abs(lfrom - target)) {
                    this.finalBuildingNum = lto;
                    averagelocation = response.getGeoindex(response.getLengthofGeolocations() - 1);
                    this.finalBaseNum = ((AddressToken)tokenlist.get(TigerAddressToken.LHN_BASE_ID)).getVal();
                    this.finalZipCode = ((AddressToken)tokenlist.get(TigerAddressToken.ZIPL_ID)).getVal();
                } else {
                    this.finalBuildingNum = lfrom;
                    averagelocation = response.getGeoindex(0);
                    this.finalBaseNum = ((AddressToken)tokenlist.get(TigerAddressToken.LHN_BASE_ID)).getVal();
                    this.finalZipCode = ((AddressToken)tokenlist.get(TigerAddressToken.ZIPL_ID)).getVal();
                }
            } else if (rto != -1 && rfrom != -1) {
                if (Math.abs(rto - target) < Math.abs(rfrom - target)) {
                    this.finalBuildingNum = rto;
                    averagelocation = response.getGeoindex(response.getLengthofGeolocations() - 1);
                    this.finalBaseNum = ((AddressToken)tokenlist.get(TigerAddressToken.RHN_BASE_ID)).getVal();
                    this.finalZipCode = ((AddressToken)tokenlist.get(TigerAddressToken.ZIPR_ID)).getVal();
                } else {
                    this.finalBuildingNum = rfrom;
                    averagelocation = response.getGeoindex(0);
                    this.finalBaseNum = ((AddressToken)tokenlist.get(TigerAddressToken.RHN_BASE_ID)).getVal();
                    this.finalZipCode = ((AddressToken)tokenlist.get(TigerAddressToken.ZIPR_ID)).getVal();
                }
            }

            response.setBestgeolocation(averagelocation);
        }

        response.setFinalBaseNum(this.finalBaseNum);
        response.setFinalZipCode(this.finalZipCode);
        response.setFinalbuilding(String.valueOf(this.finalBuildingNum));
        this.setAcceptable(response);
    }

    public double getMatchScore(MyResponse response) {
        MyAddressNew myaddress = response.getResponseAddress();
        MyAddressNew inputaddress = response.getInputAddress();
        ArrayList<AddressToken> responsetokens = myaddress.getTokens();
        ArrayList<AddressToken> inputtokens = inputaddress.getTokens();
        String inprefix = ((AddressToken)inputtokens.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
        String inmaintoken = ((AddressToken)inputtokens.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String inposfix = ((AddressToken)inputtokens.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
        String incity = ((AddressToken)inputtokens.get(InputAddressToken.TOWN_ID)).getVal();
        String incounty = ((AddressToken)inputtokens.get(InputAddressToken.COUNTY_ID)).getVal();
        String inzipcode = ((AddressToken)inputtokens.get(InputAddressToken.ZIPCODE_ID)).getVal();
        String inbase = ((AddressToken)inputtokens.get(InputAddressToken.BASE_NUM_ID)).getVal();
        String inbuildingnumber = ((AddressToken)inputtokens.get(InputAddressToken.BUILDING_NUM_ID)).getVal();
        String[] input = new String[]{inbase, inbuildingnumber, inprefix, inmaintoken, inposfix, incity, incounty, inzipcode};
        String prefix = ((AddressToken)responsetokens.get(TigerAddressToken.PREFIX_ID)).getVal();
        String maintoken = ((AddressToken)responsetokens.get(TigerAddressToken.FULL_NAME_ID)).getVal();
        String posfix = ((AddressToken)responsetokens.get(TigerAddressToken.POSFIX_ID)).getVal();
        String city = "null";
        String county = ((AddressToken)responsetokens.get(TigerAddressToken.COUNTY_ID)).getVal();
        String zipcode = this.finalZipCode;
        String base = this.finalBaseNum;
        String buildingnumber = String.valueOf(this.finalBuildingNum);
        String[] res = new String[]{base, buildingnumber, prefix, maintoken, posfix, city, county, zipcode};
        double[] parameters = new double[10];

        for(int i = 0; i < 8; ++i) {
            if (i != 3 && i != 7 && i != 5 && i != 6) {
                if (i == 1) {
                    parameters[i] = (double)DecisionTree.intDistance(input[i], res[i]);
                } else {
                    parameters[i] = (double)DecisionTree.binaryDistance2(input[i], res[i]);
                }
            } else {
                parameters[i] = DecisionTree.editDistance(input[i], res[i]);
            }
        }

        parameters[8] = (double)0.0F;
        parameters[9] = Double.parseDouble(input[7]);
        String parameter = "";
        if (parameters[0] == (double)1.0F && parameters[1] == (double)0.0F && parameters[2] == (double)1.0F && parameters[3] == (double)0.0F && parameters[4] == (double)1.0F && parameters[7] == (double)0.0F && parameters[6] == (double)2.0F) {
            response.setPerfect(true);
        }

        for(int i = 0; i < 10; ++i) {
            parameter = parameter + parameters[i] + ",";
        }

        response.setParameters(parameter);
        String output = this.finalBaseNum + "," + this.finalBuildingNum + "," + prefix + "," + maintoken + "," + posfix + "," + city + "," + county + "," + this.finalZipCode;
        response.setFinaloutput(output);
        return DecisionTree.getPersonalSettings().probability(parameters);
    }
}
