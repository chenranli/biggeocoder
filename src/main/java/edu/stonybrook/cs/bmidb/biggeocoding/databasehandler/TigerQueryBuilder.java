//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import java.util.ArrayList;

public class TigerQueryBuilder implements QueryBuilder {
    SourceType type;

    public TigerQueryBuilder() {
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

    public String zipcodeQuery(String zipcode) {
        zipcode = this.zipcodeRemoveStartingZeros(zipcode);
        String zip_filter = String.format("ZIPL: %s OR ZIPR: %s", zipcode, zipcode);
        return "fq=" + zip_filter;
    }

    public String totalQuery(MyAddressNew inputAddress) {
        ArrayList<AddressToken> tokenlist = inputAddress.getTokens();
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

        String zipcodefilter = this.zipcodeQuery(zipcode);
        String exactquery = this.exactMatchStringQuery(street_name);
        String totalquery = exactquery + "&" + zipcodefilter + "&" + bnq;
        totalquery = totalquery.replace(" ", "%20");
        return totalquery;
    }

    public String partialQuery(MyAddressNew inputAddress, int trycount) {
        ArrayList<AddressToken> tokenlist = inputAddress.getTokens();
        String street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String zipcode = ((AddressToken)tokenlist.get(InputAddressToken.ZIPCODE_ID)).getVal();
        String base_num = ((AddressToken)tokenlist.get(InputAddressToken.BASE_NUM_ID)).getVal();
        String building_num = ((AddressToken)tokenlist.get(InputAddressToken.BUILDING_NUM_ID)).getVal();
        String totalquery = "";
        if (trycount == 1) {
            String bnq = "";
            if (base_num == null) {
                bnq = this.buildingNumberQuery("", building_num);
            } else {
                bnq = this.buildingNumberQuery(base_num, building_num);
            }

            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + zipcodefilter + "&" + bnq;
            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 2) {
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name);
            totalquery = exactquery + "&" + zipcodefilter;
            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 3) {
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + zipcodefilter;
            totalquery = totalquery.replace(" ", "%20");
        }

        return totalquery;
    }

    public String totalQuery2(MyAddressNew inputAddress) {
        return null;
    }
}
