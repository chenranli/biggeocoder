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
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.OpenAddressAddressToken;
import java.util.ArrayList;

public class OpenAddressResponseHandler implements ResponseHandler {
    public OpenAddressResponseHandler() {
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
        String prefix = ((AddressToken)responsetokens.get(OpenAddressAddressToken.PREFIX_ID)).getVal();
        String maintoken = ((AddressToken)responsetokens.get(OpenAddressAddressToken.SRTEET_ID)).getVal();
        String posfix = ((AddressToken)responsetokens.get(OpenAddressAddressToken.POSFIX_ID)).getVal();
        String city = ((AddressToken)responsetokens.get(OpenAddressAddressToken.CITY_ID)).getVal();
        String county = ((AddressToken)responsetokens.get(OpenAddressAddressToken.DISTRICT_ID)).getVal();
        String zipcode = ((AddressToken)responsetokens.get(OpenAddressAddressToken.POSTCODE1_ID)).getVal();
        String base = ((AddressToken)responsetokens.get(OpenAddressAddressToken.BASENUM_ID)).getVal();
        String buildingnumber = ((AddressToken)responsetokens.get(OpenAddressAddressToken.BUILDNUM_ID)).getVal();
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

        parameters[8] = (double)2.0F;
        parameters[9] = Double.parseDouble(input[7]);
        String parameter = "";

        for(int i = 0; i < 10; ++i) {
            parameter = parameter + parameters[i] + ",";
        }

        response.setParameters(parameter);
        if (parameters[0] == (double)1.0F && parameters[1] == (double)0.0F && parameters[2] == (double)1.0F && parameters[3] == (double)0.0F && parameters[4] == (double)1.0F && parameters[7] == (double)0.0F && parameters[5] == (double)2.0F) {
            response.setPerfect(true);
        }

        String output = base + "," + buildingnumber + "," + prefix + "," + maintoken + "," + posfix + "," + city + "," + county + "," + zipcode;
        response.setFinaloutput(output);
        return DecisionTree.getPersonalSettings().probability(parameters);
    }

    public Boolean setAcceptable(MyResponse response) {
        Boolean accept = true;
        MyAddressNew myaddress = response.getResponseAddress();
        MyAddressNew inputaddress = response.getInputAddress();
        ArrayList<AddressToken> responsetokens = myaddress.getTokens();
        ArrayList<AddressToken> inputtokens = inputaddress.getTokens();
        String instreet = ((AddressToken)inputtokens.get(InputAddressToken.STREET_NAME_ID)).getVal() != null ? ((AddressToken)inputtokens.get(InputAddressToken.STREET_NAME_ID)).getVal() : "";
        String resstreet = ((AddressToken)responsetokens.get(OpenAddressAddressToken.SRTEET_ID)).getVal() != null ? ((AddressToken)responsetokens.get(OpenAddressAddressToken.SRTEET_ID)).getVal() : "";
        int length1 = instreet.length();
        int length2 = resstreet.length();
        if (this.longestCommonSubsequence(instreet, resstreet) <= Math.min(length1, length2) / 3) {
            accept = false;
        }

        response.setAcceptable(accept);
        return accept;
    }

    public void setBestGeolocation(MyResponse response, int lfrom, int lto, int target, int lengthofGeolocations) {
    }

    public void chooseBestGeolocation(MyResponse response) {
        Integer[] buildingnums = response.getBuildingnums();
        int builds = Integer.parseInt(((AddressToken)response.getInputAddress().getTokens().get(InputAddressToken.BUILDING_NUM_ID)).getVal());
        if (buildingnums != null && buildingnums.length > 1) {
            int index = 0;
            int abs = Math.abs(builds - buildingnums[0]);

            for(int i = 1; i < buildingnums.length; ++i) {
                int newabs = 0;
                if (builds % 2 == buildingnums[i] % 2) {
                    newabs = Math.abs(builds - buildingnums[i]);
                } else {
                    newabs = Math.abs(builds - buildingnums[i]) * 4;
                }

                if (newabs < abs) {
                    index = i;
                    abs = newabs;
                }
            }

            ((AddressToken)response.getResponseAddress().getTokens().get(OpenAddressAddressToken.BUILDNUM_ID)).setVal(buildingnums[index].toString());
            MyGeolocation bestGeo = response.getGeoindex(index);
            response.setBestgeolocation(bestGeo);
            this.setAcceptable(response);
        } else {
            MyGeolocation bestGeo = response.getGeoindex(0);
            response.setBestgeolocation(bestGeo);
            this.setAcceptable(response);
        }

        response.setFinalbuilding(((AddressToken)response.getResponseAddress().getTokens().get(OpenAddressAddressToken.BUILDNUM_ID)).getVal());
    }
}
