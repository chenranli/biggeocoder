//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import java.util.ArrayList;

public class ParcelQueryBuilderV3 implements QueryBuilder {
    int searchRange = this.getSearchRange();

    public ParcelQueryBuilderV3() {
    }

    public String buildingNumberQuery(String base, String building) {
        int buildingNo = Integer.parseInt(building);
        int floor = Math.max(1, buildingNo - this.searchRange);
        int ceil = buildingNo + this.searchRange;
        String buildingFilter = String.format("BUILD_NUM: [%s TO %s] ", floor, ceil);
        if (base != null && base.length() > 0) {
            String baseFilter = String.format("BASE_NUM: %s ", base);
            buildingFilter = baseFilter + "AND " + buildingFilter;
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
            return String.format("fq=LOC_ZIP: %s ", zipcode);
        } else {
            return "";
        }
    }

    public String partialQuery(MyAddressNew addr, int trycount) {
        String totalquery = "";
        ArrayList<AddressToken> tokenlist = addr.getTokens();
        String street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String base_num = ((AddressToken)tokenlist.get(InputAddressToken.BASE_NUM_ID)).getVal();
        String building_num = ((AddressToken)tokenlist.get(InputAddressToken.BUILDING_NUM_ID)).getVal();
        String bnq = "";
        if (base_num == null) {
            bnq = this.buildingNumberQuery("", building_num);
        } else {
            bnq = this.buildingNumberQuery(base_num, building_num);
        }

        if (trycount == 1) {
            String exactquery = this.exactMatchStringQuery(street_name);
            totalquery = exactquery + "&" + bnq;
            String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
            String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
            String citycountyfilter = this.towncityQuery(county, city);
            String prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
            String posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
            String preposquery = this.preposfixQuery(prefix, posfix);
            if (!citycountyfilter.equals("")) {
                totalquery = totalquery + "&" + citycountyfilter;
            }

            if (!preposquery.equals("")) {
                totalquery = totalquery + "&" + preposquery;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 2) {
            String zipcode = ((AddressToken)tokenlist.get(InputAddressToken.ZIPCODE_ID)).getVal();
            String exactquery = this.exactMatchWithZipcodeQuery(street_name + "*", zipcode);
            String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
            String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
            String citycountyfilter = this.towncityQuery(county, city);
            totalquery = exactquery + "&" + bnq;
            if (citycountyfilter != "") {
                totalquery = totalquery + "&" + citycountyfilter;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 3) {
            String zipcode = ((AddressToken)tokenlist.get(InputAddressToken.ZIPCODE_ID)).getVal();
            String prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
            String posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
            String preposquery = this.preposfixQuery(prefix, posfix);
            String exactquery = this.exactMatchWithZipcodeQuery(street_name, zipcode);
            totalquery = exactquery + "&" + bnq;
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

    public String totalQuery(MyAddressNew inputAddress) {
        ArrayList<AddressToken> tokenlist = inputAddress.getTokens();
        String zipcode = ((AddressToken)tokenlist.get(InputAddressToken.ZIPCODE_ID)).getVal();
        String street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
        String posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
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
        String exactquery = this.exactMatchWithZipcodeQuery(street_name, zipcode);
        String totalquery = exactquery + "&" + bnq;
        if (citycountyfilter != "") {
            totalquery = totalquery + "&" + citycountyfilter;
        }

        String preposquery = this.preposfixQuery(prefix, posfix);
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
