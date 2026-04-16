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
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.OSMAddressToken;
import java.util.ArrayList;

public class OSMResponseHandler implements ResponseHandler {
    public OSMResponseHandler() {
    }

    public void assignScore(MyResponse response) {
    }

    public Boolean setAcceptable(MyResponse response) {
        Boolean accept = true;
        return accept;
    }

    public void chooseBestGeolocation(MyResponse response) {
        Integer[] buildingnums = response.getBuildingnums();
        int builds = Integer.parseInt(((AddressToken)response.getInputAddress().getTokens().get(InputAddressToken.BUILDING_NUM_ID)).getVal());
        if (buildingnums != null && buildingnums.length > 1) {
            int index = 0;
            int abs = Math.abs(builds - buildingnums[0]);

            for(int i = 1; i < buildingnums.length; ++i) {
                if (Math.abs(builds - buildingnums[i]) < abs) {
                    index = i;
                    abs = Math.abs(builds - buildingnums[i]);
                }
            }

            ((AddressToken)response.getResponseAddress().getTokens().get(OSMAddressToken.BuildingNumber_ID)).setVal(buildingnums[index].toString());
            MyGeolocation bestGeo = response.getGeoindex(index);
            response.setBestgeolocation(bestGeo);
            this.setAcceptable(response);
        } else {
            MyGeolocation bestGeo = response.getGeoindex(0);
            response.setBestgeolocation(bestGeo);
            this.setAcceptable(response);
        }

        response.setFinalbuilding(((AddressToken)response.getResponseAddress().getTokens().get(OSMAddressToken.BuildingNumber_ID)).getVal());
    }

    public void setBestGeolocation(MyResponse response, int lfrom, int lto, int target, int lengthofGeolocations) {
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
        String prefix = ((AddressToken)responsetokens.get(OSMAddressToken.Prefix_ID)).getVal();
        String maintoken = ((AddressToken)responsetokens.get(OSMAddressToken.StreetName_ID)).getVal();
        String posfix = ((AddressToken)responsetokens.get(OSMAddressToken.Postfix_ID)).getVal();
        String city = ((AddressToken)responsetokens.get(OSMAddressToken.City_ID)).getVal();
        String county = "null";
        String zipcode = ((AddressToken)responsetokens.get(OSMAddressToken.Zipcode_ID)).getVal();
        String base = ((AddressToken)responsetokens.get(OSMAddressToken.BaseNumber_ID)).getVal();
        String buildingnumber = ((AddressToken)responsetokens.get(OSMAddressToken.BuildingNumber_ID)).getVal();
        String[] res = new String[]{base, buildingnumber, prefix, maintoken, posfix, city, county, zipcode};
        double[] parameters = new double[9];

        for(int i = 0; i < 8; ++i) {
            if (i != 3 && i != 7) {
                if (i != 6 && i != 5) {
                    if (i == 1) {
                        parameters[i] = (double)DecisionTree.intDistance(input[i], res[i]);
                    } else {
                        parameters[i] = (double)DecisionTree.binaryDistance2(input[i], res[i]);
                    }
                } else {
                    parameters[i] = (double)DecisionTree.binaryDistance(input[i], res[i]);
                }
            } else {
                parameters[i] = DecisionTree.editDistance(input[i], res[i]) / (double)input[i].length();
            }
        }

        parameters[8] = (double)3.0F;
        String parameter = "";
        if (parameters[0] == (double)1.0F && parameters[1] == (double)0.0F && parameters[2] == (double)1.0F && parameters[3] == (double)0.0F && parameters[4] == (double)1.0F && parameters[7] == (double)0.0F && (parameters[5] == (double)2.0F || parameters[6] == (double)2.0F)) {
            response.setPerfect(true);
        }

        for(int i = 0; i < 9; ++i) {
            parameter = parameter + parameters[i] + ",";
        }

        String finaloutput = base + "," + buildingnumber + "," + prefix + "," + maintoken + "," + posfix + "," + city + "," + county + "," + zipcode;
        response.setFinaloutput(finaloutput);
        response.setParameters(parameter);
        return DecisionTree.getPersonalSettings().probability(parameters);
    }
}
