//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.AddressFeature;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import java.util.ArrayList;

public class TigerQueryPrePosFixBuilder implements QueryBuilder {
    SourceType type;

    public TigerQueryPrePosFixBuilder() {
        this.type = SourceType.TIGER;
    }

    public String buildingNumberQuery(String base, String building) {
        String no_filter1_1 = String.format(" ( ( RFROMHN:[0 TO %s] AND RTOHN:[%s TO * ] ) OR ( RTOHN:[0 TO %s] AND RFROMHN:[%s TO * ] ) )", building, building, building, building);
        String no_filter1_2 = String.format("  AND RHN_BASE: %s ) ", base);
        String no_filter2_1 = String.format(" ( ( LFROMHN:[0 TO %s] AND LTOHN:[%s TO * ] ) OR ( LTOHN:[0 TO %s] AND LFROMHN:[%s TO * ] ) )", building, building, building, building);
        String no_filter2_2 = String.format("  AND LHN_BASE: %s ) ", base);
        String no_filter = "";
        if (!base.equals("")) {
            no_filter = '(' + no_filter1_1 + no_filter1_2 + " OR " + '(' + no_filter2_1 + no_filter2_2;
        } else {
            no_filter = no_filter1_1 + " OR " + no_filter2_1;
        }

        return "fq=" + no_filter;
    }

    public String exactMatchStringQuery(String param) {
        String exactMatchFilter = String.format("q=%s", param);
        return exactMatchFilter;
    }

    public String towncityQuery(String county) {
        String cityfilter = "";
        if (county != null && county != "null" && county != "") {
            cityfilter = String.format("County:\"%s\"", county);
            return "fq=" + cityfilter;
        } else {
            return "";
        }
    }

    public String zipcodeQuery(String zipcode) {
        if (zipcode != null && !zipcode.equals("null") && !zipcode.equals("")) {
            zipcode = this.zipcodeRemoveStartingZeros(zipcode);
        } else {
            zipcode = "*";
        }

        String zip_filter = String.format("ZIPL: %s OR ZIPR: %s", zipcode, zipcode);
        return "fq=" + zip_filter;
    }

    public String preposfixQuery(String prefix, String posfix) {
        String preposfilter = "";
        if (prefix != null) {
            if (posfix != null) {
                preposfilter = String.format("PREFIX:%s AND POSFIX: %s", prefix, posfix);
            } else {
                preposfilter = String.format("PREFIX:%s", prefix);
            }
        } else if (posfix != null) {
            preposfilter = String.format("POSFIX:%s", posfix);
        }

        return preposfilter.equals("") ? "" : "fq=" + preposfilter;
    }

    public String totalQuery(MyAddressNew inputAddress) {
        ArrayList<AddressToken> tokenlist = inputAddress.getTokens();
        String street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
        String posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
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
        String totalquery = exactquery + "&" + zipcodefilter + "&" + bnq;
        if (!preposquery.equals("")) {
            totalquery = totalquery + "&" + preposquery;
        }

        totalquery = totalquery.replace(" ", "%20");
        return totalquery;
    }

    public String partialQuery(MyAddressNew inputAddress, int trycount) {
        ArrayList<AddressToken> tokenlist = inputAddress.getTokens();
        String zipcode = ((AddressToken)tokenlist.get(AddressFeature.ZIPCODE_ID)).getVal();
        String base_num = ((AddressToken)tokenlist.get(AddressFeature.BASE_NUM_ID)).getVal();
        String building_num = ((AddressToken)tokenlist.get(AddressFeature.BUILDING_NUM_ID)).getVal();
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
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + zipcodefilter + "&" + bnq;
            if (!preposquery.equals("")) {
                totalquery = totalquery + "&" + preposquery;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 2) {
            String street_name = ((AddressToken)tokenlist.get(AddressFeature.STREET_NAME_ID)).getVal();
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + zipcodefilter;
            totalquery = totalquery.replace(" ", "%20");
        }

        return totalquery;
    }

    public String totalQuery2(MyAddressNew inputAddress) {
        ArrayList<AddressToken> tokenlist = inputAddress.getTokens();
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
        String exactquery = this.exactMatchStringQuery2(street_name);
        String preposquery = this.preposfixQuery(prefix, posfix);
        String totalquery = exactquery + "&" + zipcodefilter + "&" + bnq;
        if (!preposquery.equals("")) {
            totalquery = totalquery + "&" + preposquery;
        }

        totalquery = totalquery.replace(" ", "%20");
        return totalquery;
    }

    public String exactMatchStringQuery2(String param) {
        String exactMatchFilter = String.format("q=*:*&fq=FULLNAME:\"%s\"", param);
        return exactMatchFilter;
    }
}
