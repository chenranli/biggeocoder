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
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.SAMAddressToken;
import java.util.ArrayList;

public class SAMResponseHandler implements ResponseHandler {
    public SAMResponseHandler() {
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
        if (inmaintoken.startsWith("ny-")) {
            inmaintoken = inmaintoken.replace("ny-", "state route ");
        } else if (inmaintoken.startsWith("county rd")) {
            inmaintoken = inmaintoken.replace("county rd", "county road");
        } else if (inmaintoken.startsWith("co rd")) {
            inmaintoken = inmaintoken.replace("co rd", "county road");
        } else if (inmaintoken.startsWith("u.s.")) {
            inmaintoken = inmaintoken.replace("u.s.", "state route");
        } else if (inmaintoken.startsWith("co hwy")) {
            inmaintoken = inmaintoken.replace("co hwy", "county highway");
        } else if (inmaintoken.startsWith("co rte")) {
            inmaintoken = inmaintoken.replace("co rte", "county route");
        } else if (inmaintoken.startsWith("old rte")) {
            inmaintoken = inmaintoken.replace("old rte", "old route");
        }

        String[] input = new String[]{inbase, inbuildingnumber, inprefix, inmaintoken, inposfix, incity, incounty, inzipcode};
        String prefix1 = ((AddressToken)responsetokens.get(SAMAddressToken.PreDirecti_ID)).getVal();
        String prefix2 = ((AddressToken)responsetokens.get(SAMAddressToken.PostDirect_ID)).getVal();
        String maintoken = ((AddressToken)responsetokens.get(SAMAddressToken.StreetName_ID)).getVal();
        String posfix = ((AddressToken)responsetokens.get(SAMAddressToken.PostType_ID)).getVal();
        String city = ((AddressToken)responsetokens.get(SAMAddressToken.CityTownName_ID)).getVal();
        String place = ((AddressToken)responsetokens.get(SAMAddressToken.PlaceName_ID)).getVal();
        String county = ((AddressToken)responsetokens.get(SAMAddressToken.CountyName_ID)).getVal();
        String zipcode = ((AddressToken)responsetokens.get(SAMAddressToken.ZipCode_ID)).getVal();
        String base = ((AddressToken)responsetokens.get(SAMAddressToken.BaseNum_ID)).getVal();
        String buildingnumber = ((AddressToken)responsetokens.get(SAMAddressToken.AddressNum_ID)).getVal();
        String prefix = "null";
        if (prefix1 != null && !prefix1.equals("")) {
            prefix = prefix1;
        }

        if (prefix2 != null && !prefix2.equals("")) {
            prefix = prefix2;
        }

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

        if (parameters[0] == (double)1.0F && parameters[1] < (double)5.0F && parameters[2] == (double)1.0F && parameters[3] == (double)0.0F && parameters[4] == (double)1.0F && parameters[7] == (double)0.0F && parameters[5] == (double)2.0F && parameters[6] == (double)2.0F) {
            response.setPerfect(true);
        }

        parameters[8] = (double)4.0F;
        parameters[9] = Double.parseDouble(input[7]);
        String parameter = "";

        for(int i = 0; i < 10; ++i) {
            parameter = parameter + parameters[i] + ",";
        }

        response.setParameters(parameter);
        String output = base + "," + buildingnumber + "," + prefix + "," + maintoken + "," + posfix + "," + city + "," + county + "," + zipcode;
        response.setFinaloutput(output);
        return DecisionTree.getPersonalSettings().probability(parameters);
    }

    public Boolean setAcceptable(MyResponse response) {
        Boolean accept = true;

        try {
            MyAddressNew myaddress = response.getResponseAddress();
            MyAddressNew inputaddress = response.getInputAddress();
            ArrayList<AddressToken> responsetokens = myaddress.getTokens();
            ArrayList<AddressToken> inputtokens = inputaddress.getTokens();
            String instreet = ((AddressToken)inputtokens.get(InputAddressToken.STREET_NAME_ID)).getVal();
            String resstreet = ((AddressToken)responsetokens.get(SAMAddressToken.StreetName_ID)).getVal();
            if (instreet.startsWith("ny-")) {
                instreet = instreet.replace("ny-", "state route ");
            } else if (instreet.startsWith("county rd")) {
                instreet = instreet.replace("county rd", "county road");
            } else if (instreet.startsWith("co rd")) {
                instreet = instreet.replace("co rd", "county road");
            } else if (instreet.startsWith("u.s.")) {
                instreet = instreet.replace("u.s.", "state route ");
            } else if (instreet.startsWith("co hwy")) {
                instreet = instreet.replace("co hwy", "county highway");
            } else if (instreet.startsWith("co rte")) {
                instreet = instreet.replace("co rte", "county route");
            } else if (instreet.startsWith("old rte")) {
                instreet = instreet.replace("old rte", "old route");
            }

            int length1 = instreet.length();
            int length2 = resstreet.length();
            if (this.longestCommonSubsequence(instreet, resstreet) <= Math.min(length1, length2) / 3) {
                accept = false;
            }
        } catch (Exception e) {
            e.printStackTrace();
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

            ((AddressToken)response.getResponseAddress().getTokens().get(SAMAddressToken.AddressNum_ID)).setVal(buildingnums[index].toString());
            MyGeolocation bestGeo = response.getGeoindex(index);
            response.setBestgeolocation(bestGeo);
            this.setAcceptable(response);
        } else {
            MyGeolocation bestGeo = response.getGeoindex(0);
            response.setBestgeolocation(bestGeo);
            this.setAcceptable(response);
        }

        response.setFinalbuilding(((AddressToken)response.getResponseAddress().getTokens().get(SAMAddressToken.AddressNum_ID)).getVal());
    }
}
