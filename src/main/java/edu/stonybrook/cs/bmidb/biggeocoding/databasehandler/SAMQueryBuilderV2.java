//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.AddressFeature;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import java.util.ArrayList;

public class SAMQueryBuilderV2 implements QueryBuilder {
    int searchRange = this.getSearchRange();

    public SAMQueryBuilderV2() {
    }

    public String buildingNumberQuery(String base, String building) {
        int buildingNo = Integer.parseInt(building);
        int floor = Math.max(1, buildingNo - this.searchRange);
        int ceil = buildingNo + this.searchRange;
        String buildingFilter = String.format("AddressNum: [%s TO %s] ", floor, ceil);
        if (base != null && base.length() > 0) {
            String baseFilter = String.format("BaseNum: %s ", base);
            buildingFilter = baseFilter + " AND " + buildingFilter;
        }

        return "(" + buildingFilter + ")";
    }

    public String preposfixQuery(String prefix, String posfix) {
        String preposfilter = "";
        if (prefix != null) {
            if (posfix != null) {
                preposfilter = String.format("(PreDirecti:%s OR PostDirect:%s)AND PostType: %s", prefix, prefix, posfix);
            } else {
                preposfilter = String.format("(PreDirecti:%s OR PostDirect:%s)", prefix, prefix);
            }
        } else if (posfix != null) {
            preposfilter = String.format("PostType:%s", posfix);
        }

        return preposfilter.equals("") ? "" : "(" + preposfilter + ")";
    }

    public String zipcodeQuery(String zipcode) {
        if (zipcode != null && !zipcode.equals("null") && !zipcode.equals("")) {
            zipcode = this.zipcodeRemoveStartingZeros(zipcode);
        } else {
            zipcode = "*";
        }

        return String.format("(ZipCode:%s)", zipcode);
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
            String exactquery = this.exactMatchStringQuery(street_name, building_num);
            totalquery = exactquery + "AND" + bnq;
            if (!preposquery.equals("")) {
                totalquery = totalquery + "AND" + preposquery;
                if (!citycountyfilter.equals("")) {
                    totalquery = totalquery + "AND" + citycountyfilter;
                }
            } else if (!citycountyfilter.equals("")) {
                totalquery = totalquery + " " + citycountyfilter;
            }
        } else if (trycount == 2) {
            String street_name = ((AddressToken)tokenlist.get(AddressFeature.STREET_NAME_ID)).getVal();
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name + "*", building_num);
            totalquery = exactquery + "AND" + bnq + "AND" + zipcodefilter;
            if (!citycountyfilter.equals("")) {
                totalquery = totalquery + " AND " + citycountyfilter;
            }
        } else if (trycount == 3) {
            String street_name = ((AddressToken)tokenlist.get(AddressFeature.STREET_NAME_ID)).getVal();
            String prefix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_PREFIX_ID)).getVal();
            String posfix = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_POSTFIX_ID)).getVal();
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String preposquery = this.preposfixQuery(prefix, posfix);
            String exactquery = this.exactMatchStringQuery(street_name, building_num);
            totalquery = exactquery + "AND" + bnq + "AND" + zipcodefilter;
            if (!preposquery.equals("")) {
                totalquery = totalquery + "AND" + preposquery;
            }
        } else if (trycount == 4) {
            String street_name = ((AddressToken)tokenlist.get(AddressFeature.STREET_NAME_ID)).getVal();
            String exactquery = this.exactMatchStringQuery(street_name + "*", building_num);
            totalquery = exactquery;
        }

        return totalquery;
    }

    public String towncityQuery(String county, String city) {
        String cityfilter = "";
        if (county != null && county.equals("st. lawrence")) {
            county = "st lawrence";
        }

        if (county != null) {
            if (city != null) {
                cityfilter = String.format("CityTownNa:\"%s\" OR PlaceName:\"%s\" OR CountyName:\"%s\"", city, city, county);
            } else {
                cityfilter = String.format("CountyName:\"%s\"", county);
            }
        } else if (city != null) {
            cityfilter = String.format("CityTownNa:\"%s\" OR PlaceName:\"%s\"", city, city);
        }

        return cityfilter.equals("") ? "" : "(" + cityfilter + ")";
    }

    public String totalQuery(MyAddressNew inputAddress) {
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
        String exactquery = this.exactMatchStringQuery(street_name, building_num);
        String preposquery = this.preposfixQuery(prefix, posfix);
        String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
        String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
        String citycountyfilter = this.towncityQuery(county, city);
        String totalquery = exactquery + "AND" + bnq + "AND" + zipcodefilter;
        if (!preposquery.equals("")) {
            totalquery = totalquery + "AND" + preposquery;
            if (!citycountyfilter.equals("")) {
                totalquery = totalquery + " AND" + citycountyfilter;
            }
        } else if (!citycountyfilter.equals("")) {
            totalquery = totalquery + "AND" + citycountyfilter;
        }

        return totalquery;
    }

    public String totalQuery2(MyAddressNew inputAddress) {
        return null;
    }

    public String exactMatchStringQuery(String param) {
        if (param.startsWith("ny-")) {
            param = param.replace("ny-", "state route ");
        } else if (param.startsWith("county rd")) {
            param = param.replace("county rd", "county road");
        } else if (param.startsWith("co rd")) {
            param = param.replace("co rd", "county road");
        } else if (param.startsWith("u.s.")) {
            param = param.replace("u.s.", "state route ");
        } else if (param.startsWith("co hwy")) {
            param = param.replace("co hwy", "county highway");
        } else if (param.startsWith("co rte")) {
            param = param.replace("co rte", "county route");
        } else if (param.startsWith("old rte")) {
            param = param.replace("old rte", "old route");
        }

        String exactMatchFilter = String.format("%s||(StreetName:%s)", param, param);
        return exactMatchFilter;
    }

    public String exactMatchStringQuery(String param, String build) {
        if (param.startsWith("ny-")) {
            param = param.replace("ny-", "state route ");
        } else if (param.startsWith("county rd")) {
            param = param.replace("county rd", "county road");
        } else if (param.startsWith("co rd")) {
            param = param.replace("co rd", "county road");
        } else if (param.startsWith("u.s.")) {
            param = param.replace("u.s.", "state route ");
        } else if (param.startsWith("co hwy")) {
            param = param.replace("co hwy", "county highway");
        } else if (param.startsWith("co rte")) {
            param = param.replace("co rte", "county route");
        } else if (param.startsWith("old rte")) {
            param = param.replace("old rte", "old route");
        }

        String exactMatchFilter = String.format("%s AddressNum:%s||(StreetName:%s)", param, build, param);
        return exactMatchFilter;
    }
}
