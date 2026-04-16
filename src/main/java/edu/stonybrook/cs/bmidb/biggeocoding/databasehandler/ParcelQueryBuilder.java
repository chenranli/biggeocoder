//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import java.util.ArrayList;

public class ParcelQueryBuilder implements QueryBuilder {
    public ParcelQueryBuilder() {
    }

    public String buildingNumberQuery(String base, String building) {
        int searchRange = 30;
        int buildingNo = Integer.parseInt(building);
        int floor = Math.max(1, buildingNo - searchRange);
        int ceil = buildingNo + searchRange;
        String buildingFilter = String.format("BUILD_NUM: [%s TO %s] ", floor, ceil);
        if (base != null && base.length() > 0) {
            String baseFilter = String.format("BASE_NUM: %s ", base);
            buildingFilter = baseFilter + " AND " + buildingFilter;
        }

        return "fq=" + buildingFilter;
    }

    public String towncityQuery(String county, String city) {
        String cityfilter = "";
        if (county == null) {
            if (city != null) {
                cityfilter = String.format("(CT_NAME: \"%s\" OR MUNI_NAME: \"%s\") ", city, city);
            }
        } else {
            if (county.equals("st. lawrence")) {
                county = "stlawrence";
            }

            if (city != null) {
                cityfilter = String.format("COUNTY: \"%s\" AND  (CT_NAME: \"%s\" OR MUNI_NAME: \"%s\")", county, city, city);
            } else {
                cityfilter = String.format("COUNTY: \"%s\" ", county);
            }
        }

        return cityfilter.equals("") ? "" : "fq=" + cityfilter;
    }

    public String exactMatchStringQuery(String param) {
        String exactMatchFilter = String.format("q=%s", param);
        return exactMatchFilter;
    }

    public String exactMatchWithZipcodeQuery(String street, String zipcode) {
        if (zipcode == null || zipcode.equals("null") || zipcode.equals("")) {
            zipcode = "*";
        }

        String exactMatchFilter = String.format("q=(%s -LOC_ZIP:*) OR (%s +LOC_ZIP:%s)", street, street, zipcode);
        return exactMatchFilter;
    }

    public String zipcodeQuery(String zipcode) {
        if (zipcode != null && !zipcode.equals("null") && !zipcode.equals("")) {
            zipcode = this.zipcodeRemoveStartingZeros(zipcode);
            return String.format("fq=LOC_ZIP: %s ", zipcode);
        } else {
            return "";
        }
    }

    public String partialQuery(MyAddressNew addr, int trycount) {
        String totalquery = "";
        ArrayList<AddressToken> tokenlist = addr.getTokens();
        String zipcode = ((AddressToken)tokenlist.get(InputAddressToken.ZIPCODE_ID)).getVal();
        String street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String prefix = "";
        String posfix = "";
        if (tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID) != null) {
            prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
            if (prefix != null && !prefix.equals("null")) {
                street_name = prefix + " " + street_name;
            }
        }

        if (tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID) != null) {
            posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
            if (posfix != null && !posfix.equals("null")) {
                street_name = street_name + " " + posfix;
            }
        }

        String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
        String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
        String base_num = ((AddressToken)tokenlist.get(InputAddressToken.BASE_NUM_ID)).getVal();
        String building_num = ((AddressToken)tokenlist.get(InputAddressToken.BUILDING_NUM_ID)).getVal();
        String citycountyfilter = this.towncityQuery(county, city);
        String zipcodefilter = this.zipcodeQuery(zipcode);
        String bnq = "";
        if (base_num == null) {
            bnq = this.buildingNumberQuery("", building_num);
        } else {
            bnq = this.buildingNumberQuery(base_num, building_num);
        }

        if (trycount == 1) {
            String exactquery = this.exactMatchStringQuery(street_name);
            totalquery = exactquery + "&" + bnq;
            if (citycountyfilter != "") {
                totalquery = totalquery + "&" + citycountyfilter;
            }

            if (zipcodefilter != "") {
                totalquery = totalquery + "&" + zipcodefilter;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 2) {
            street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + bnq;
            if (citycountyfilter != "") {
                totalquery = totalquery + "&" + citycountyfilter;
            }

            if (zipcodefilter != "") {
                totalquery = totalquery + "&" + zipcodefilter;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 3) {
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + bnq;
            if (zipcodefilter != "") {
                totalquery = totalquery + "&" + zipcodefilter;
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

    public String totalQuery(MyAddressNew inputAddress) {
        ArrayList<AddressToken> tokenlist = inputAddress.getTokens();
        String street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String prefix = "";
        String posfix = "";
        if (tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID) != null) {
            prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
            if (prefix != null && !prefix.equals("null")) {
                street_name = prefix + " " + street_name;
            }
        }

        if (tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID) != null) {
            posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
            if (posfix != null && !posfix.equals("null")) {
                street_name = street_name + " " + posfix;
            }
        }

        String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
        String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
        String base_num = ((AddressToken)tokenlist.get(InputAddressToken.BASE_NUM_ID)).getVal();
        String building_num = ((AddressToken)tokenlist.get(InputAddressToken.BUILDING_NUM_ID)).getVal();
        String bnq = "";
        if (base_num == null) {
            bnq = this.buildingNumberQuery("", building_num);
        } else {
            bnq = this.buildingNumberQuery(base_num, building_num);
        }

        String citycountyfilter = this.towncityQuery(county, city);
        String exactquery = this.exactMatchStringQuery(street_name);
        String totalquery = exactquery + "&" + bnq;
        if (citycountyfilter != "") {
            totalquery = totalquery + "&" + citycountyfilter;
        }

        totalquery = totalquery.replace(" ", "%20");
        return totalquery;
    }

    public String totalQuery2(MyAddressNew inputAddress) {
        return null;
    }
}
