//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.AddressFeature;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.StaticDataSet;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import java.util.ArrayList;

public class OpenAddressQueryBuilder implements QueryBuilder {
    SourceType type;
    int searchRange;

    public OpenAddressQueryBuilder() {
        this.type = SourceType.OpenAddress;
        this.searchRange = 30;
    }

    public String buildingNumberQuery(String base, String building) {
        int buildingNo = Integer.parseInt(building);
        int floor = Math.max(1, buildingNo - this.searchRange);
        int ceil = buildingNo + this.searchRange;
        String buildingFilter = String.format("BUILD_NUM: [%s TO %s] ", floor, ceil);
        if (base != null && base.length() > 0) {
            String baseFilter = String.format("BASE_NUM: %s ", base);
            buildingFilter = baseFilter + " AND " + buildingFilter;
        }

        return "fq=" + buildingFilter;
    }

    public String towncityQuery(String county, String city) {
        String cityfilter = "";
        if (county != null && county.equals("st. lawrence")) {
            county = "st lawrence";
        }

        if (county != null && StaticDataSet.OpenAddressDistrictsName.contains(county) && city != null && StaticDataSet.OpenAddressCitysName.contains(city)) {
            cityfilter = String.format("CITY:\"%s\" OR DISTRICT:\"%s\"", city, county);
        } else if (county != null && StaticDataSet.OpenAddressDistrictsName.contains(county)) {
            cityfilter = String.format("DISTRICT:\"%s\"", county);
        } else if (city != null && StaticDataSet.OpenAddressCitysName.contains(city)) {
            cityfilter = String.format("CITY:\"%s\"", city);
        }

        return cityfilter.equals("") ? "" : "fq=" + cityfilter;
    }

    public String exactMatchStringQuery(String param) {
        String exactMatchFilter = String.format("q=%s", param);
        return exactMatchFilter;
    }

    public String preposfixQuery(String prefix, String posfix) {
        String preposfilter = "";
        if (prefix != null) {
            if (posfix != null) {
                preposfilter = String.format("PREFIX:%s AND POSTFIX: %s", prefix, posfix);
            } else {
                preposfilter = String.format("PREFIX:%s", prefix);
            }
        } else if (posfix != null) {
            preposfilter = String.format("POSTFIX:%s", posfix);
        }

        return preposfilter.equals("") ? "" : "fq=" + preposfilter;
    }

    public String zipcodeQuery(String zipcode) {
        if (zipcode != null && !zipcode.equals("null") && !zipcode.equals("")) {
            zipcode = this.zipcodeRemoveStartingZeros(zipcode);
        } else {
            zipcode = "*";
        }

        return String.format("fq=POSTCODE1: %s ", zipcode);
    }

    public String partialQuery(MyAddressNew addr, int trycount) {
        ArrayList<AddressToken> tokenlist = addr.getTokens();
        String zipcode = ((AddressToken)tokenlist.get(AddressFeature.ZIPCODE_ID)).getVal();
        String base_num = ((AddressToken)tokenlist.get(AddressFeature.BASE_NUM_ID)).getVal();
        String building_num = ((AddressToken)tokenlist.get(AddressFeature.BUILDING_NUM_ID)).getVal();
        String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
        String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
        String citycountyfilter = this.towncityQuery(county, city);
        String bnq = "";
        if (base_num == null) {
            bnq = this.buildingNumberQuery("", building_num);
        } else {
            bnq = this.buildingNumberQuery(base_num, building_num);
        }

        String totalquery = "";
        if (trycount == 1) {
            String street_name = ((AddressToken)tokenlist.get(AddressFeature.STREET_NAME_ID)).getVal();
            String prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
            String posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
            String preposquery = this.preposfixQuery(prefix, posfix);
            String exactquery = this.exactMatchStringQuery(street_name);
            totalquery = exactquery + "&" + bnq;
            if (!preposquery.equals("")) {
                totalquery = totalquery + "&" + preposquery;
            }

            if (!citycountyfilter.equals("")) {
                totalquery = totalquery + "&" + citycountyfilter;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 2) {
            String street_name = ((AddressToken)tokenlist.get(AddressFeature.STREET_NAME_ID)).getVal();
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + bnq + "&" + zipcodefilter;
            if (!citycountyfilter.equals("")) {
                totalquery = totalquery + "&" + citycountyfilter;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 3) {
            String street_name = ((AddressToken)tokenlist.get(AddressFeature.STREET_NAME_ID)).getVal();
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery.replace(" ", "%20");
        }

        return totalquery;
    }

    public String totalQuery(MyAddressNew addr) {
        ArrayList<AddressToken> tokenlist = addr.getTokens();
        String street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String prefix = null;
        String posfix = null;
        if (tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID) != null) {
            prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
            if (prefix == null || prefix.equals("null")) {
                prefix = null;
            }
        }

        if (tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID) != null) {
            posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
            if (posfix == null || posfix.equals("null")) {
                posfix = null;
            }
        }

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
        String exactquery = this.exactMatchStringQuery(street_name);
        String preposquery = this.preposfixQuery(prefix, posfix);
        String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
        String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
        String citycountyfilter = this.towncityQuery(county, city);
        String totalquery = exactquery + "&" + zipcodefilter + "&" + bnq;
        if (!citycountyfilter.equals("")) {
            totalquery = totalquery + "&" + citycountyfilter;
        }

        if (!preposquery.equals("")) {
            totalquery = totalquery + "&" + preposquery;
        }

        totalquery = totalquery.replace(" ", "%20");
        return totalquery;
    }

    public String totalQuery2(MyAddressNew inputAddress) {
        return null;
    }
}
