//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import java.util.ArrayList;
import java.util.HashSet;

public class OSMQueryBuilderV2 implements QueryBuilder {
    public HashSet<String> cityset = new HashSet();
    int searchRange = this.getSearchRange();

    public OSMQueryBuilderV2() {
        this.cityset.add("madison");
        this.cityset.add("bergenfield");
        this.cityset.add("perth amboy");
        this.cityset.add("queen");
        this.cityset.add("bloomfield");
        this.cityset.add("morris plains");
        this.cityset.add("hasbrouck heights");
        this.cityset.add("east hanover");
        this.cityset.add("port monmouth");
        this.cityset.add("bethpage");
        this.cityset.add("sparkill");
        this.cityset.add("farmingdal");
        this.cityset.add("harrison");
        this.cityset.add("roslyn");
        this.cityset.add("merric");
        this.cityset.add("westwood");
        this.cityset.add("hastings-on-hudson");
        this.cityset.add("baldwin");
        this.cityset.add("valley stream");
        this.cityset.add("long island city");
        this.cityset.add("west hills");
        this.cityset.add("piscataway");
        this.cityset.add("levittown");
        this.cityset.add("parlin");
        this.cityset.add("avenel");
        this.cityset.add("tarrytown");
        this.cityset.add("caldwell");
        this.cityset.add("syosset");
        this.cityset.add("locust valley");
        this.cityset.add("old tappan");
        this.cityset.add("union city");
        this.cityset.add("flushing");
        this.cityset.add("plainfield");
        this.cityset.add("wayne");
        this.cityset.add("warren township");
        this.cityset.add("orange");
        this.cityset.add("deer park");
        this.cityset.add("riverside");
        this.cityset.add("brookly");
        this.cityset.add("arverne");
        this.cityset.add("west caldwell");
        this.cityset.add("oyster bay");
        this.cityset.add("north plainfield");
        this.cityset.add("lake success");
        this.cityset.add("woodside");
        this.cityset.add("somerse");
        this.cityset.add("woodbury");
        this.cityset.add("nanue");
        this.cityset.add("new york city");
        this.cityset.add("bay shore");
        this.cityset.add("old bethpage");
        this.cityset.add("cold spring harbor");
        this.cityset.add("rockville centre");
        this.cityset.add("paterso");
        this.cityset.add("east elmhurst");
        this.cityset.add("ardsley");
        this.cityset.add("roseland");
        this.cityset.add("ridgefield");
        this.cityset.add("hewlett");
        this.cityset.add("glen cove");
        this.cityset.add("wyckoff");
        this.cityset.add("jamesburg");
        this.cityset.add("bellerose");
        this.cityset.add("ho-ho-kus");
        this.cityset.add("bergenfiel");
        this.cityset.add("forest hills");
        this.cityset.add("plainview");
        this.cityset.add("ozone par");
        this.cityset.add("englewood cliffs");
        this.cityset.add("pompton plain");
        this.cityset.add("east norwalk");
        this.cityset.add("middle village");
        this.cityset.add("washington township");
        this.cityset.add("fairfield");
        this.cityset.add("hollis");
        this.cityset.add("farmingdale");
        this.cityset.add("north bergen");
        this.cityset.add("dix hills");
        this.cityset.add("new yor");
        this.cityset.add("glendale");
        this.cityset.add("cedar grov");
        this.cityset.add("warren");
        this.cityset.add("oak beach");
        this.cityset.add("north brunswick");
        this.cityset.add("melville");
        this.cityset.add("jamaica");
        this.cityset.add("stamford ct");
        this.cityset.add("tribeca");
        this.cityset.add("old westbury");
        this.cityset.add("stirling");
        this.cityset.add("woodbridge");
        this.cityset.add("jamaic");
        this.cityset.add("whippany");
        this.cityset.add("south plainfield");
        this.cityset.add("glen rock");
        this.cityset.add("elwood");
        this.cityset.add("stamford");
        this.cityset.add("port chester");
        this.cityset.add("island park");
        this.cityset.add("college point");
        this.cityset.add("kenilworth");
        this.cityset.add("cedarhurst");
        this.cityset.add("brookklyn");
        this.cityset.add("hastings on hudson");
        this.cityset.add("edison");
        this.cityset.add("norwalk");
        this.cityset.add("hempstead");
        this.cityset.add("lindenhurst");
        this.cityset.add("clifwood beach");
        this.cityset.add("bellmore");
        this.cityset.add("elmont");
        this.cityset.add("west babylon");
        this.cityset.add("manhasset");
        this.cityset.add("newark");
        this.cityset.add("dobbs ferry");
        this.cityset.add("closter");
        this.cityset.add("flushin");
        this.cityset.add("spotswood");
        this.cityset.add("winfield");
        this.cityset.add("new rochelle");
        this.cityset.add("hazlet");
        this.cityset.add("hauppauge");
        this.cityset.add("inwood");
        this.cityset.add("glendal");
        this.cityset.add("old greenwich");
        this.cityset.add("lodi");
        this.cityset.add("east farmingdale");
        this.cityset.add("east northport");
        this.cityset.add("jersey city");
        this.cityset.add("lawrence");
        this.cityset.add("millburn");
        this.cityset.add("berkeley heights");
        this.cityset.add("rahway");
        this.cityset.add("hawthorne");
        this.cityset.add("south amboy");
        this.cityset.add("new milford");
        this.cityset.add("merrick");
        this.cityset.add("ramsey");
        this.cityset.add("franklin lakes");
        this.cityset.add("cos cob");
        this.cityset.add("dumont");
        this.cityset.add("mamaroneck");
        this.cityset.add("chatham");
        this.cityset.add("roselle");
        this.cityset.add("short hills");
        this.cityset.add("hackensack");
        this.cityset.add("staten island");
        this.cityset.add("cranford");
        this.cityset.add("demarest");
        this.cityset.add("matawan");
        this.cityset.add("huntingto");
        this.cityset.add("scarsdale");
        this.cityset.add("brooklyn");
        this.cityset.add("ridgefield park");
        this.cityset.add("maspeth");
        this.cityset.add("belleville");
        this.cityset.add("livingston");
        this.cityset.add("fair lawn");
        this.cityset.add("weehawken");
        this.cityset.add("jericho");
        this.cityset.add("bronx");
        this.cityset.add("hauppaug");
        this.cityset.add("south ozone park");
        this.cityset.add("white plaine");
        this.cityset.add("white plains");
        this.cityset.add("bethpate");
        this.cityset.add("old bridge");
        this.cityset.add("saddle brook");
        this.cityset.add("west hempstead");
        this.cityset.add("huntington station");
        this.cityset.add("clark");
        this.cityset.add("harrington park");
        this.cityset.add("eastchester");
        this.cityset.add("wantagh");
        this.cityset.add("mountainside");
        this.cityset.add("port washington");
        this.cityset.add("upper montclair");
        this.cityset.add("fort salonga");
        this.cityset.add("greenlaw");
        this.cityset.add("irvington");
        this.cityset.add("s plainfield");
        this.cityset.add("roosevelt island");
        this.cityset.add("oakland");
        this.cityset.add("new brunswick");
        this.cityset.add("sea cliff");
        this.cityset.add("commack");
        this.cityset.add("rego park");
        this.cityset.add("queens village");
        this.cityset.add("chestnut ridge");
        this.cityset.add("new york ny");
        this.cityset.add("gillette");
        this.cityset.add("union");
        this.cityset.add("parsippany");
        this.cityset.add("oradell");
        this.cityset.add("north arlington");
        this.cityset.add("ridgewood");
        this.cityset.add("fire island");
        this.cityset.add("valley strea");
        this.cityset.add("new york");
        this.cityset.add("paterson");
        this.cityset.add("fresh meadows ny");
        this.cityset.add("brentwood");
        this.cityset.add("somerset");
        this.cityset.add("blauvelt");
        this.cityset.add("far rockaway");
        this.cityset.add("cedar knolls");
        this.cityset.add("garwood");
        this.cityset.add("iselin");
        this.cityset.add("ozone park");
        this.cityset.add("yonkers");
        this.cityset.add("maplewood");
        this.cityset.add("baysid");
        this.cityset.add("ardsley-on-hudson");
        this.cityset.add("denville");
        this.cityset.add("waterbury");
        this.cityset.add("astoria");
        this.cityset.add("south orange");
        this.cityset.add("west harrison");
        this.cityset.add("metuchen");
        this.cityset.add("elmhurst");
        this.cityset.add("greenlawn");
        this.cityset.add("sleepy hollow");
        this.cityset.add("north brunswick township");
        this.cityset.add("amityville");
        this.cityset.add("copiague");
        this.cityset.add("laurence harbor");
        this.cityset.add("town");
        this.cityset.add("hicksville");
        this.cityset.add("fort lee");
        this.cityset.add("clifton");
        this.cityset.add("howard beach");
        this.cityset.add("pearl river");
        this.cityset.add("eatons neck");
        this.cityset.add("rutherford");
        this.cityset.add("old bridg");
        this.cityset.add("rockaway park");
        this.cityset.add("long beach");
        this.cityset.add("east brunswick");
        this.cityset.add("floral park");
        this.cityset.add("massapequa");
        this.cityset.add("kings park");
        this.cityset.add("garden city");
        this.cityset.add("east brunswic");
        this.cityset.add("montclair");
        this.cityset.add("pelham");
        this.cityset.add("west new york");
        this.cityset.add("highland park");
        this.cityset.add("north massapequa");
        this.cityset.add("great neck");
        this.cityset.add("watchung");
        this.cityset.add("fresh meadows");
        this.cityset.add("westbury");
        this.cityset.add("tenafly");
        this.cityset.add("dunellen");
        this.cityset.add("east rutherford");
        this.cityset.add("greenwich");
        this.cityset.add("north haledon");
        this.cityset.add("blissville");
        this.cityset.add("west orange");
        this.cityset.add("bron");
        this.cityset.add("monroe township");
        this.cityset.add("briarwood");
        this.cityset.add("hazlet township");
        this.cityset.add("syosse");
        this.cityset.add("edgewater");
        this.cityset.add("river vale");
        this.cityset.add("huntington");
        this.cityset.add("passaic");
        this.cityset.add("levittiwn");
        this.cityset.add("west milford");
        this.cityset.add("uniondale");
        this.cityset.add("bayside");
        this.cityset.add("williston park");
        this.cityset.add("middlesex");
        this.cityset.add("mill neck");
        this.cityset.add("asharoken");
        this.cityset.add("colonia");
        this.cityset.add("sunnyside");
        this.cityset.add("rye");
        this.cityset.add("lloyd harbor");
        this.cityset.add("wyandanch");
        this.cityset.add("valhalla");
        this.cityset.add("mahwah");
        this.cityset.add("morristown");
        this.cityset.add("larchmont");
        this.cityset.add("smithtown");
        this.cityset.add("east meadow");
        this.cityset.add("piermont");
        this.cityset.add("oakland gardens");
        this.cityset.add("centerport");
        this.cityset.add("new providence");
        this.cityset.add("babylon");
        this.cityset.add("mount vernon");
        this.cityset.add("springfield");
        this.cityset.add("bowery ba");
        this.cityset.add("leonia");
        this.cityset.add("columbia");
        this.cityset.add("elizabeth");
        this.cityset.add("oceanside");
        this.cityset.add("rye brook");
        this.cityset.add("northport");
        this.cityset.add("south river");
        this.cityset.add("park ridge");
        this.cityset.add("turnpike");
        this.cityset.add("roselle park");
        this.cityset.add("montville");
        this.cityset.add("elmsford");
        this.cityset.add("red bank");
        this.cityset.add("cambria heights");
        this.cityset.add("north merrick");
        this.cityset.add("mineola");
        this.cityset.add("darien");
        this.cityset.add("lynbrook");
        this.cityset.add("massapequa park");
        this.cityset.add("queens");
        this.cityset.add("purchase");
        this.cityset.add("woodmere");
        this.cityset.add("riverdale");
        this.cityset.add("hazle");
        this.cityset.add("upper saddle river");
        this.cityset.add("hartsdale");
        this.cityset.add("paramus");
        this.cityset.add("corona");
        this.cityset.add("keyport");
        this.cityset.add("scotch plains");
        this.cityset.add("jackson heights");
        this.cityset.add("summit");
        this.cityset.add("franklin township");
        this.cityset.add("bronxville");
        this.cityset.add("melvill");
        this.cityset.add("hoboken");
        this.cityset.add("carteret");
        this.cityset.add("westfield");
        this.cityset.add("st albans");
        this.cityset.add("woodhaven");
        this.cityset.add("kew gardens");
        this.cityset.add("nanuet");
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
        if (county != null && this.cityset.contains(county)) {
            cityfilter = String.format("addr_city:\"%s\"", county);
        } else if (city != null && this.cityset.contains(city)) {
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

    public String totalQuery(MyAddressNew inputAddress) {
        ArrayList<AddressToken> tokenlist = inputAddress.getTokens();
        String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
        String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
        String street_name = "%2B" + ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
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

        totalquery = totalquery.replace(" ", "%20");
        return totalquery;
    }

    public String partialQuery(MyAddressNew addr, int trycount) {
        ArrayList<AddressToken> tokenlist = addr.getTokens();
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

        String zipcode = ((AddressToken)tokenlist.get(InputAddressToken.ZIPCODE_ID)).getVal();
        String base_num = ((AddressToken)tokenlist.get(InputAddressToken.BASE_NUM_ID)).getVal();
        String building_num = ((AddressToken)tokenlist.get(InputAddressToken.BUILDING_NUM_ID)).getVal();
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
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name);
            totalquery = exactquery + "&" + zipcodefilter + "&" + bnq;
            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 2) {
            street_name = ((AddressToken)tokenlist.get(InputAddressToken.STREET_NAME_ID)).getVal();
            String zipcodefilter = this.zipcodeQuery(zipcode);
            String exactquery = this.exactMatchStringQuery(street_name + "*");
            totalquery = exactquery + "&" + zipcodefilter;
            if (!citycountyfilter.equals("")) {
                totalquery = totalquery + "&" + citycountyfilter;
            }

            totalquery = totalquery.replace(" ", "%20");
        } else if (trycount == 3) {
            String exactquery = this.exactMatchStringQuery(street_name);
            String zipcodefilter = this.zipcodeQuery(zipcode);
            totalquery = exactquery + "&" + bnq + "&" + zipcodefilter;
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
