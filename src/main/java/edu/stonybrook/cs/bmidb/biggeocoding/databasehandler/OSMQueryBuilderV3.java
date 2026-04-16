//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.StaticDataSet;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import java.util.ArrayList;

public class OSMQueryBuilderV3 implements QueryBuilder {
    int searchRange = 50;

    public OSMQueryBuilderV3() {
    }

    public String buildingNumberQuery(String base, String building) {
        System.out.println(base + " " + building + " ))))))))))))))))))");
        int buildingNo = Integer.parseInt(building);
        int floor = Math.max(1, buildingNo - this.searchRange);
        int ceil = buildingNo + this.searchRange;
        String buildingFilter = String.format("addr_building_number: [%d TO %d] ", floor, ceil);
        if (base != null && base.length() > 0) {
            String baseFilter = String.format("addr_base_number: %s ", base);
            buildingFilter = baseFilter + " " + buildingFilter;
        }

        return buildingFilter;
    }

    public String towncityQuery(String county, String city) {
        String cityfilter = "";
        if (county != null && StaticDataSet.osmcityset.contains(county)) {
            cityfilter = String.format("addr_city:\"%s\"", county);
        } else if (city != null && StaticDataSet.osmcityset.contains(city)) {
            cityfilter = String.format("addr_city:\"%s\"", city);
        }

        return cityfilter;
    }

    public String exactMatchStringQuery(String param) {
        return String.format("q=%s", param);
    }

    public String zipcodeQuery(String zipcode) {
        if (zipcode != null && !zipcode.equals("null") && !zipcode.equals("")) {
            zipcode = this.zipcodeRemoveStartingZeros(zipcode);
        } else {
            zipcode = "*";
        }

        return String.format("addr_postcode1:%s", zipcode);
    }

    public String preposfixQuery(String prefix, String posfix) {
        String preposfilter = "";
        if (prefix != null) {
            if (posfix != null) {
                preposfilter = String.format("prefix:%s AND postfix: %s", prefix, posfix);
            } else {
                preposfilter = String.format("prefix:%s", prefix);
            }
        } else if (posfix != null) {
            preposfilter = String.format("postfix:%s", posfix);
        }

        return preposfilter.equals("") ? "" : "fq=" + preposfilter;
    }

    public String totalQuery(MyAddressNew inputAddress) {
        ArrayList<AddressToken> tokenlist = inputAddress.getTokens();
        String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
        String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
        String street_name = "%2B" + ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
        String posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
        String preposquery = this.preposfixQuery(prefix, posfix);
        String zipcode = ((AddressToken)tokenlist.get(InputAddressToken.ZIPCODE_ID)).getVal();
        String base_num = ((AddressToken)tokenlist.get(InputAddressToken.BASE_NUM_ID)).getVal();
        String building_num = ((AddressToken)tokenlist.get(InputAddressToken.BUILDING_NUM_ID)).getVal();
        String bnq = "";
        if (base_num == null) {
            bnq = this.buildingNumberQuery("", building_num);
        } else {
            bnq = this.buildingNumberQuery(base_num, building_num);
        }

        String zipcodefilter = this.zipcodeQuery(zipcode);
        String citycountyfilter = this.towncityQuery(county, city);
        String exactquery = this.exactMatchStringQuery(street_name);
        String totalquery = exactquery + " " + bnq + " " + zipcodefilter;
        if (!citycountyfilter.equals("")) {
            totalquery = totalquery + " " + citycountyfilter;
        }

        if (!preposquery.equals("")) {
            totalquery = totalquery + "&" + preposquery;
        }

        totalquery = totalquery.replace(" ", "%20");
        return totalquery;
    }

    public String partialQuery(MyAddressNew addr, int trycount) {
        ArrayList<AddressToken> tokenlist = addr.getTokens();
        String street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String zipcode = ((AddressToken)tokenlist.get(InputAddressToken.ZIPCODE_ID)).getVal();
        String base_num = ((AddressToken)tokenlist.get(InputAddressToken.BASE_NUM_ID)).getVal();
        String building_num = ((AddressToken)tokenlist.get(InputAddressToken.BUILDING_NUM_ID)).getVal();
        String bnq = "";
        if (base_num == null) {
            bnq = this.buildingNumberQuery("", building_num);
        } else {
            bnq = this.buildingNumberQuery(base_num, building_num);
        }

        String totalquery = "";
        if (trycount == 1) {
            String prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
            String posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
            String preposquery = this.preposfixQuery(prefix, posfix);
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name);
            totalquery = exactquery + "&" + zipcodefilter + "&" + bnq;
            if (!preposquery.equals("")) {
                totalquery = totalquery + "&" + preposquery;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 2) {
            street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
            String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
            String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
            String citycountyfilter = this.towncityQuery(county, city);
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + zipcodefilter;
            if (!citycountyfilter.equals("")) {
                totalquery = totalquery + "&" + citycountyfilter;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 3) {
            String prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
            String posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
            String preposquery = this.preposfixQuery(prefix, posfix);
            String exactquery = this.exactMatchStringQuery(street_name);
            String zipcodefilter = this.zipcodeQuery(zipcode);
            totalquery = exactquery + "&" + bnq + "&" + zipcodefilter;
            if (!preposquery.equals("")) {
                totalquery = totalquery + "&" + preposquery;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 4) {
            street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + bnq;
            totalquery = totalquery.replace(" ", "%20");
        }

        return totalquery;
    }

    public String totalQuery2(MyAddressNew inputAddress) {
        return null;
    }
}
