//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyFile;
import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;

public class GazetterProcessor {
    public static HashMap<String, MyGeolocation> county2geo = new HashMap();
    public static HashMap<String, MyGeolocation> zip2geo = new HashMap();
    public static HashMap<String, MyGeolocation> city2geo = new HashMap();

    public GazetterProcessor() throws FileNotFoundException {
        MyFile inputfile = new MyFile("gazetter/2016_Gaz_place_national2.csv");

        while(inputfile.hasNextLine()) {
            String[] inputline = inputfile.getNextLine().split(",");
            MyGeolocation geo = new MyGeolocation();
            geo.setLatitude(Double.parseDouble(inputline[10]));
            geo.setLongitude(Double.parseDouble(inputline[11]));
            city2geo.put(inputline[3].toLowerCase(), geo);
        }

        inputfile.close();
        inputfile = new MyFile("gazetter/Counties2.csv");

        while(inputfile.hasNextLine()) {
            String[] inputline = inputfile.getNextLine().split(",");
            MyGeolocation geo = new MyGeolocation();
            geo.setLatitude(Double.parseDouble(inputline[8]));
            geo.setLongitude(Double.parseDouble(inputline[9]));
            county2geo.put(inputline[3].toLowerCase(), geo);
        }

        inputfile.close();
        inputfile = new MyFile("gazetter/2016_Gaz_zcta_national.csv");

        while(inputfile.hasNextLine()) {
            String[] inputline = inputfile.getNextLine().split(",");
            MyGeolocation geo = new MyGeolocation();
            geo.setLatitude(Double.parseDouble(inputline[5]));
            geo.setLongitude(Double.parseDouble(inputline[6]));
            zip2geo.put(appendzero(inputline[0]), geo);
        }

        inputfile.close();
    }

    public static String appendzero(String line) {
        while(line.length() < 5) {
            line = "0" + line;
        }

        return line;
    }

    public MyGeolocation[] getGeolocations(MyAddressNew myaddress) {
        MyGeolocation[] geos = new MyGeolocation[3];
        ArrayList<AddressToken> tokenlist = myaddress.getTokens();
        String county = ((AddressToken)tokenlist.get(InputAddressToken.COUNTY_ID)).getVal();
        String city = ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).getVal();
        String zipcode = ((AddressToken)tokenlist.get(InputAddressToken.ZIPCODE_ID)).getVal();
        if (county != null & county2geo.containsKey(county)) {
            geos[0] = (MyGeolocation)county2geo.get(county);
        }

        if (city != null & city2geo.containsKey(city)) {
            geos[1] = (MyGeolocation)city2geo.get(city);
        }

        if (zipcode != null & zip2geo.containsKey(zipcode)) {
            geos[2] = (MyGeolocation)zip2geo.get(zipcode);
        }

        return geos;
    }
}
