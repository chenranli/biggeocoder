//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.PersonalSettings;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.StaticSolrClient;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.SourceMap;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.SolrQuery;
import org.apache.solr.client.solrj.response.QueryResponse;
import org.apache.solr.common.SolrDocument;
import org.apache.solr.common.SolrDocumentList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class SolrHandler implements DatabaseHandler {
    private String port;
    private String coreTemplate;
    private String urlTemplate;
    private GazetterProcessor gazetter;

    public SolrHandler() throws FileNotFoundException {
        PersonalSettings.getPersonalSettings().getClass();
        this.port = "8983";
        this.coreTemplate = "http://localhost:%s/solr/%s/";
        this.urlTemplate = "http://localhost:%s/solr/%s/query?tw=json&commit=true&%s";
        this.gazetter = new GazetterProcessor();
    }

    public void choosePerfectMatch() {
    }

    public void generate_geolocation_list(SourceMap sourceMap, JSONArray jsona, MyAddressNew myaddress, ArrayList<MyGeolocation> mygeos, ArrayList<Integer> builds, String streetname_tag, String buildnum_tag, String basenum_tag, String county_tag, String city_tag, String zip_tag) {
        ArrayList<AddressToken> inputtokens = myaddress.getTokens();
        String streetname = ((AddressToken)inputtokens.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String basenum = null;
        if (myaddress.getTokens().get(InputAddressToken.BASE_NUM_ID) != null) {
            basenum = ((AddressToken)inputtokens.get(InputAddressToken.BASE_NUM_ID)).getVal();
        }

        String city = ((AddressToken)inputtokens.get(InputAddressToken.TOWN_ID)).getVal() != null ? ((AddressToken)inputtokens.get(InputAddressToken.TOWN_ID)).getVal() : "null";
        String zipcode = ((AddressToken)inputtokens.get(InputAddressToken.ZIPCODE_ID)).getVal() != null ? ((AddressToken)inputtokens.get(InputAddressToken.ZIPCODE_ID)).getVal() : "null";
        int length = jsona.length();

        for(int i = 0; i < length; ++i) {
            try {
                JSONObject jsoni = (JSONObject)jsona.get(i);
                if (jsoni.has(buildnum_tag)) {
                    String build_num = jsoni.getJSONArray(buildnum_tag).get(0).toString();
                    if (jsoni.has(streetname_tag)) {
                        String street_name = jsoni.getJSONArray(streetname_tag).get(0).toString();
                        if (street_name.indexOf(streetname) >= 0) {
                            if (jsoni.has(basenum_tag)) {
                                if (basenum == null) {
                                    continue;
                                }

                                String base_num = jsoni.getJSONArray(basenum_tag).get(0).toString();
                                if (!basenum.equals(base_num)) {
                                    continue;
                                }
                            }

                            Boolean output = true;
                            if (sourceMap.getSourceType().equals(SourceType.SAM)) {
                                String res_zip = "null";
                                if (jsoni.has("ZipCode")) {
                                    res_zip = jsoni.getJSONArray("ZipCode").get(0).toString();
                                }

                                String res_place = "null";
                                if (jsoni.has("PlaceName")) {
                                    res_place = jsoni.getJSONArray("PlaceName").get(0).toString();
                                }

                                String res_city = "null";
                                if (jsoni.has("CityTownName")) {
                                    res_city = jsoni.getJSONArray("CityTownName").get(0).toString();
                                }

                                if (!res_zip.equals(zipcode) && !res_city.equals(city) && !res_place.equals(city)) {
                                    output = false;
                                }
                            } else {
                                String res_zip = "null";
                                if (jsoni.has(zip_tag)) {
                                    res_zip = jsoni.getJSONArray(zip_tag).get(0).toString();
                                }

                                String res_city = "null";
                                if (jsoni.has(city_tag)) {
                                    res_city = jsoni.getJSONArray(city_tag).get(0).toString();
                                }

                                if (!res_zip.equals(zipcode) && !res_city.equals(city)) {
                                    output = false;
                                }
                            }

                            if (output) {
                                builds.add(Integer.parseInt(build_num));
                                mygeos.add(sourceMap.getGeolocations(jsoni)[0]);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.err.println(myaddress);
                e.printStackTrace();
            }
        }

    }

    public MyResponse sendQuery(String query, SourceMap sourceMap, MyAddressNew myaddress) {
        JSONArray jsona = null;

        try {
            jsona = this.getJSONArray(query, sourceMap.getCoreName());
        } catch (IOException e1) {
            e1.printStackTrace();
        } catch (JSONException e1) {
            e1.printStackTrace();
        }

        if (jsona == null) {
            return new MyResponse();
        } else {
            JSONObject json0 = null;

            try {
                json0 = (JSONObject)jsona.get(0);
            } catch (JSONException e4) {
                e4.printStackTrace();
            }

            ArrayList<AddressToken> tokenlist = null;
            tokenlist = sourceMap.getAddressTokens();
            int i = 0;

            for(AddressToken taf : tokenlist) {
                if (json0.has(taf.getName())) {
                    String token = null;

                    try {
                        token = json0.getJSONArray(taf.getName()).get(0).toString();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }

                    ((AddressToken)tokenlist.get(i)).setVal(token);
                } else {
                    ((AddressToken)tokenlist.get(i)).setVal((String)null);
                }

                ++i;
            }

            MyAddressNew address = sourceMap.getMyAddressNew();
            address.setTokens(tokenlist);
            MyResponse response = sourceMap.getResponseInstance();
            MyGeolocation[] geos = null;
            Integer[] buildingnums = null;

            try {
                if (sourceMap.getSourceType().equals(SourceType.TIGER)) {
                    geos = sourceMap.getGeolocations(json0);
                } else if (sourceMap.getSourceType().equals(SourceType.OPENSTREETMAP)) {
                    String street_name = "addr_street";
                    String buildingnum = "addr_building_number";
                    String basenum = "addr_base_number";
                    String city = "addr_city";
                    String county = "";
                    String zipcode = "addr_postcode1";
                    ArrayList<MyGeolocation> mygeos = new ArrayList();
                    ArrayList<Integer> builds = new ArrayList();
                    this.generate_geolocation_list(sourceMap, jsona, myaddress, mygeos, builds, street_name, buildingnum, basenum, city, county, zipcode);
                    if (mygeos.size() == 0) {
                        geos = sourceMap.getGeolocations(json0);
                    } else {
                        geos = new MyGeolocation[mygeos.size()];
                        buildingnums = new Integer[builds.size()];
                        mygeos.toArray(geos);
                        builds.toArray(buildingnums);
                        response.setBuildingnums(buildingnums);
                    }
                } else if (sourceMap.getSourceType().equals(SourceType.PARCEL)) {
                    String street_name = "LOC_STREET";
                    String buildingnum = "BUILD_NUM";
                    String basenum = "BASE_NUM";
                    String city = "CT_NAME";
                    String county = "COUNTY";
                    String zipcode = "LOC_ZIP";
                    ArrayList<MyGeolocation> mygeos = new ArrayList();
                    ArrayList<Integer> builds = new ArrayList();
                    this.generate_geolocation_list(sourceMap, jsona, myaddress, mygeos, builds, street_name, buildingnum, basenum, city, county, zipcode);
                    if (mygeos.size() == 0) {
                        geos = sourceMap.getGeolocations(json0);
                    } else {
                        geos = new MyGeolocation[mygeos.size()];
                        buildingnums = new Integer[builds.size()];
                        mygeos.toArray(geos);
                        builds.toArray(buildingnums);
                        response.setBuildingnums(buildingnums);
                    }
                } else if (sourceMap.getSourceType().equals(SourceType.OpenAddress)) {
                    String street_name = "STREET";
                    String buildingnum = "BUILD_NUM";
                    String basenum = "BASE_NUM";
                    String city = "CITY";
                    String county = "DISTRICT";
                    String zipcode = "POSTCODE1";
                    ArrayList<MyGeolocation> mygeos = new ArrayList();
                    ArrayList<Integer> builds = new ArrayList();
                    this.generate_geolocation_list(sourceMap, jsona, myaddress, mygeos, builds, street_name, buildingnum, basenum, city, county, zipcode);
                    if (mygeos.size() == 0) {
                        geos = sourceMap.getGeolocations(json0);
                    } else {
                        geos = new MyGeolocation[mygeos.size()];
                        buildingnums = new Integer[builds.size()];
                        mygeos.toArray(geos);
                        builds.toArray(buildingnums);
                        response.setBuildingnums(buildingnums);
                    }
                } else if (sourceMap.getSourceType().equals(SourceType.SAM)) {
                    String street_name = "StreetName";
                    String buildingnum = "AddressNum";
                    String basenum = "BaseNum";
                    String city = "CityTownName";
                    String county = "CountyName";
                    String zipcode = "ZipCode";
                    ArrayList<MyGeolocation> mygeos = new ArrayList();
                    ArrayList<Integer> builds = new ArrayList();
                    this.generate_geolocation_list(sourceMap, jsona, myaddress, mygeos, builds, street_name, buildingnum, basenum, city, county, zipcode);
                    if (mygeos.size() == 0) {
                        geos = sourceMap.getGeolocations(json0);
                    } else {
                        geos = new MyGeolocation[mygeos.size()];
                        buildingnums = new Integer[builds.size()];
                        mygeos.toArray(geos);
                        builds.toArray(buildingnums);
                        response.setBuildingnums(buildingnums);
                    }
                }

                response.setResponseAddress(address);
                response.setGeolocations(geos);
            } catch (Exception e) {
                response.setResponseAddress((MyAddressNew)null);
                e.printStackTrace();
                System.err.println("ERROR");
            }

            return response;
        }
    }

    public MyResponse sendQuery2(String query, SourceMap sourceMap, MyAddressNew myaddress) {
        SolrDocumentList jsona = null;

        try {
            jsona = this.getJSONArray2(query, sourceMap.getCoreName());
        } catch (IOException e1) {
            e1.printStackTrace();
        } catch (JSONException e1) {
            e1.printStackTrace();
        }

        if (jsona != null && jsona.size() != 0) {
            SolrDocument json0 = null;
            json0 = (SolrDocument)jsona.get(0);
            ArrayList<AddressToken> tokenlist = null;
            tokenlist = sourceMap.getAddressTokens();
            int i = 0;

            for(AddressToken taf : tokenlist) {
                if (json0.containsKey(taf.getName())) {
                    String token = null;
                    token = json0.get(taf.getName()).toString().replace("[", "").replace("]", "").toLowerCase();
                    ((AddressToken)tokenlist.get(i)).setVal(token);
                } else {
                    ((AddressToken)tokenlist.get(i)).setVal((String)null);
                }

                ++i;
            }

            MyAddressNew address = sourceMap.getMyAddressNew();
            address.setTokens(tokenlist);
            MyResponse response = sourceMap.getResponseInstance();
            MyGeolocation[] geos = null;
            Integer[] buildingnums = null;

            try {
                if (sourceMap.getSourceType().equals(SourceType.TIGER)) {
                    geos = sourceMap.getGeolocations(json0);
                } else if (sourceMap.getSourceType().equals(SourceType.OPENSTREETMAP)) {
                    String street_name = "addr_street";
                    String buildingnum = "addr_building_number";
                    String basenum = "addr_base_number";
                    String city = "addr_city";
                    String county = "";
                    String zipcode = "addr_postcode1";
                    ArrayList<MyGeolocation> mygeos = new ArrayList();
                    ArrayList<Integer> builds = new ArrayList();
                    this.generate_geolocation_list(sourceMap, jsona, myaddress, mygeos, builds, street_name, buildingnum, basenum, city, county, zipcode);
                    if (mygeos.size() == 0) {
                        geos = sourceMap.getGeolocations(json0);
                    } else {
                        geos = new MyGeolocation[mygeos.size()];
                        buildingnums = new Integer[builds.size()];
                        mygeos.toArray(geos);
                        builds.toArray(buildingnums);
                        response.setBuildingnums(buildingnums);
                    }
                } else if (sourceMap.getSourceType().equals(SourceType.PARCEL)) {
                    String street_name = "LOC_STREET";
                    String buildingnum = "BUILD_NUM";
                    String basenum = "BASE_NUM";
                    String city = "CT_NAME";
                    String county = "COUNTY";
                    String zipcode = "LOC_ZIP";
                    ArrayList<MyGeolocation> mygeos = new ArrayList();
                    ArrayList<Integer> builds = new ArrayList();
                    this.generate_geolocation_list(sourceMap, jsona, myaddress, mygeos, builds, street_name, buildingnum, basenum, city, county, zipcode);
                    if (mygeos.size() == 0) {
                        geos = sourceMap.getGeolocations(json0);
                    } else {
                        geos = new MyGeolocation[mygeos.size()];
                        buildingnums = new Integer[builds.size()];
                        mygeos.toArray(geos);
                        builds.toArray(buildingnums);
                        response.setBuildingnums(buildingnums);
                    }
                } else if (sourceMap.getSourceType().equals(SourceType.OpenAddress)) {
                    String street_name = "STREET";
                    String buildingnum = "BUILD_NUM";
                    String basenum = "BASE_NUM";
                    String city = "CITY";
                    String county = "DISTRICT";
                    String zipcode = "POSTCODE1";
                    ArrayList<MyGeolocation> mygeos = new ArrayList();
                    ArrayList<Integer> builds = new ArrayList();
                    this.generate_geolocation_list(sourceMap, jsona, myaddress, mygeos, builds, street_name, buildingnum, basenum, city, county, zipcode);
                    if (mygeos.size() == 0) {
                        geos = sourceMap.getGeolocations(json0);
                    } else {
                        geos = new MyGeolocation[mygeos.size()];
                        buildingnums = new Integer[builds.size()];
                        mygeos.toArray(geos);
                        builds.toArray(buildingnums);
                        response.setBuildingnums(buildingnums);
                    }
                } else if (sourceMap.getSourceType().equals(SourceType.SAM)) {
                    String street_name = "StreetName";
                    String buildingnum = "AddressNum";
                    String basenum = "BaseNum";
                    String city = "CityTownName";
                    String county = "CountyName";
                    String zipcode = "ZipCode";
                    ArrayList<MyGeolocation> mygeos = new ArrayList();
                    ArrayList<Integer> builds = new ArrayList();
                    this.generate_geolocation_list(sourceMap, jsona, myaddress, mygeos, builds, street_name, buildingnum, basenum, city, county, zipcode);
                    if (mygeos.size() == 0) {
                        geos = sourceMap.getGeolocations(json0);
                    } else {
                        geos = new MyGeolocation[mygeos.size()];
                        buildingnums = new Integer[builds.size()];
                        mygeos.toArray(geos);
                        builds.toArray(buildingnums);
                        response.setBuildingnums(buildingnums);
                    }
                }

                response.setResponseAddress(address);
                response.setGeolocations(geos);
            } catch (Exception e) {
                response.setResponseAddress((MyAddressNew)null);
                e.printStackTrace();
                System.err.println("ERROR");
            }

            return response;
        } else {
            return new MyResponse();
        }
    }

    private void generate_geolocation_list(SourceMap sourceMap, SolrDocumentList jsona, MyAddressNew myaddress, ArrayList<MyGeolocation> mygeos, ArrayList<Integer> builds, String streetname_tag, String buildnum_tag, String basenum_tag, String county_tag, String city_tag, String zip_tag) {
        ArrayList<AddressToken> inputtokens = myaddress.getTokens();
        String streetname = ((AddressToken)inputtokens.get(InputAddressToken.STREET_NAME_ID)).getVal();
        String basenum = null;
        if (myaddress.getTokens().get(InputAddressToken.BASE_NUM_ID) != null) {
            basenum = ((AddressToken)myaddress.getTokens().get(InputAddressToken.BASE_NUM_ID)).getVal();
        }

        String city = ((AddressToken)inputtokens.get(InputAddressToken.TOWN_ID)).getVal() != null ? ((AddressToken)inputtokens.get(InputAddressToken.TOWN_ID)).getVal() : "null";
        String zipcode = ((AddressToken)inputtokens.get(InputAddressToken.ZIPCODE_ID)).getVal() != null ? ((AddressToken)inputtokens.get(InputAddressToken.ZIPCODE_ID)).getVal() : "null";
        int length = jsona.size();

        for(int i = 0; i < length; ++i) {
            try {
                SolrDocument jsoni = (SolrDocument)jsona.get(i);
                if (jsoni.containsKey(buildnum_tag)) {
                    String build_num = jsoni.get(buildnum_tag).toString().replace("[", "").replace("]", "");
                    if (jsoni.containsKey(streetname_tag)) {
                        String street_name = jsoni.get(streetname_tag).toString();
                        if (street_name.indexOf(streetname) >= 0) {
                            if (jsoni.containsKey(basenum_tag)) {
                                if (basenum == null) {
                                    continue;
                                }

                                String base_num = jsoni.get(basenum_tag).toString().replace("[", "").replace("]", "");
                                if (!basenum.equals(base_num)) {
                                    continue;
                                }
                            }

                            Boolean output = true;
                            if (sourceMap.getSourceType().equals(SourceType.SAM)) {
                                String res_zip = "null";
                                if (jsoni.containsKey("ZipCode")) {
                                    res_zip = jsoni.get("ZipCode").toString().replace("[", "").replace("]", "");
                                }

                                String res_place = "null";
                                if (jsoni.containsKey("PlaceName")) {
                                    res_place = jsoni.get("PlaceName").toString().replace("[", "").replace("]", "");
                                }

                                String res_city = "null";
                                if (jsoni.containsKey("CityTownName")) {
                                    res_city = jsoni.get("CityTownName").toString().replace("[", "").replace("]", "");
                                }

                                if (!res_zip.equals(zipcode) && !res_city.equals(city) && !res_place.equals(city)) {
                                    output = false;
                                }
                            } else {
                                String res_zip = "null";
                                if (jsoni.containsKey(zip_tag)) {
                                    res_zip = jsoni.get(zip_tag).toString().replace("[", "").replace("]", "");
                                }

                                String res_city = "null";
                                if (jsoni.containsKey(city_tag)) {
                                    res_city = jsoni.get(city_tag).toString().replace("[", "").replace("]", "");
                                }

                                if (res_zip.equals("null")) {
                                    if (!res_city.equals("null") && !res_city.equals(city)) {
                                        output = false;
                                    }
                                } else if (res_city.equals("null")) {
                                    if (!res_zip.equals(zipcode)) {
                                        output = false;
                                    }
                                } else if (!res_zip.equals(zipcode) && !res_city.equals(city)) {
                                    output = false;
                                }
                            }

                            if (output) {
                                builds.add(Integer.parseInt(build_num));
                                mygeos.add(sourceMap.getGeolocations(jsoni)[0]);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.err.println(myaddress);
                e.printStackTrace();
            }
        }

    }

    public MyResponse sendQuery(String query, SourceMap sourceMap) {
        return null;
    }

    public String queryBuilder(MyAddressNew addr, SourceType map) {
        QueryBuilder sqb = null;
        if (map.equals(SourceType.TIGER)) {
            sqb = new TigerQueryPrePosFixBuilder();
        } else if (map.equals(SourceType.OPENSTREETMAP)) {
            sqb = new OSMQueryBuilder();
        } else if (map.equals(SourceType.PARCEL)) {
            sqb = new ParcelQueryBuilder();
        } else if (map.equals(SourceType.OpenAddress)) {
            sqb = new OpenAddressQueryBuilder();
        } else if (map.equals(SourceType.SAM)) {
            sqb = new SAMQueryBuilder();
        }

        return sqb.totalQuery(addr);
    }

    public void setParameters(String port) {
        this.port = port;
    }

    private SolrDocumentList getJSONArray2(String querys, String core) throws IOException, JSONException {
        SolrClient solr = StaticSolrClient.returnClient(core);
        SolrQuery query = new SolrQuery();
        String[] querystr = querys.split("\\|\\|");
        query.setQuery(querystr[0]).setRows(50);
        if (querystr.length == 2) {
            query.addFilterQuery(new String[]{querystr[1]});
        }

        System.out.println(Thread.currentThread() + "  " + query.getQuery());
        QueryResponse response = null;
        SolrDocumentList list = null;

        try {
            response = solr.query(query);
            list = response.getResults();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    private JSONArray getJSONArray(String query, String core) throws IOException, JSONException {
        String queryURLString = String.format(this.urlTemplate, this.port, core, query);
        URL url = new URL(queryURLString);
        System.out.println(Thread.currentThread() + "  " + url.toString());
        URLConnection urlConnection = url.openConnection();
        HttpURLConnection connection = null;
        if (urlConnection instanceof HttpURLConnection) {
            connection = (HttpURLConnection)urlConnection;
        }

        String urlString = "";

        String current;
        BufferedReader in;
        for(in = new BufferedReader(new InputStreamReader(connection.getInputStream())); (current = in.readLine()) != null; urlString = urlString + current) {
        }

        in.close();
        JSONObject string_to_json = new JSONObject(urlString);
        JSONObject response_json = string_to_json.getJSONObject("response");
        int numfound = Integer.parseInt(response_json.get("numFound").toString());
        return numfound == 0 ? null : response_json.getJSONArray("docs");
    }

    private JSONObject getJSON(String query, String core) throws IOException, JSONException {
        String queryURLString = String.format(this.urlTemplate, this.port, core, query);
        URL url = new URL(queryURLString);
        System.out.println(Thread.currentThread() + "  " + url.toString());
        URLConnection urlConnection = url.openConnection();
        HttpURLConnection connection = null;
        if (urlConnection instanceof HttpURLConnection) {
            connection = (HttpURLConnection)urlConnection;
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));

        String urlString;
        String current;
        for(urlString = ""; (current = in.readLine()) != null; urlString = urlString + current) {
        }

        JSONObject string_to_json = new JSONObject(urlString);
        JSONObject response_json = string_to_json.getJSONObject("response");
        int numfound = Integer.parseInt(response_json.get("numFound").toString());
        if (numfound == 0) {
            return null;
        } else {
            JSONArray jsona = response_json.getJSONArray("docs");
            JSONObject json1 = (JSONObject)jsona.get(0);
            return json1;
        }
    }

    public MyResponse resendQuery(MyAddressNew myaddress, SourceMap source, int trycount) {
        String query = source.buildPartialQuery(myaddress, trycount);
        MyResponse res = this.sendQuery2(query, source, myaddress);
        res.setInputAddress(myaddress);
        res.setHigherLevelGeolocations(this.gazetter.getGeolocations(myaddress));
        return res;
    }

    public String queryReBuilder(MyAddressNew addr, SourceType map, int trycount) {
        QueryBuilder sqb = null;
        if (map.equals(SourceType.TIGER)) {
            sqb = new TigerQueryPrePosFixBuilder();
        } else if (map.equals(SourceType.OPENSTREETMAP)) {
            sqb = new OSMQueryBuilder();
        } else if (map.equals(SourceType.PARCEL)) {
            sqb = new ParcelQueryBuilder();
        } else if (map.equals(SourceType.OpenAddress)) {
            sqb = new OpenAddressQueryBuilder();
        } else if (map.equals(SourceType.SAM)) {
            sqb = new SAMQueryBuilder();
        }

        return sqb.partialQuery(addr, trycount);
    }

    public MyResponse sendQuery(MyAddressNew myaddress, SourceMap source) {
        String query = source.buildQuery(myaddress);
        MyResponse res = this.sendQuery2(query, source, myaddress);
        res.setInputAddress(myaddress);
        res.setHigherLevelGeolocations(this.gazetter.getGeolocations(myaddress));
        return res;
    }
}
