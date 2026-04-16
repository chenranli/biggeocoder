//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyFile;
import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import java.io.IOException;
import java.util.HashMap;

public class ProcessTest {
    public static HashMap<String, MyGeolocation> county2geo = new HashMap();
    public static HashMap<String, MyGeolocation> zip2geo = new HashMap();
    public static HashMap<String, MyGeolocation> city2geo = new HashMap();

    public ProcessTest() {
    }

    public static void main(String[] args) throws IOException {
        MyFile inputfile = new MyFile("gazetter/2016_Gaz_place_national.csv");

        while(inputfile.hasNextLine()) {
            String[] inputline = inputfile.getNextLine().split(",");
            MyGeolocation geo = new MyGeolocation();
            geo.setLatitude(Double.parseDouble(inputline[10]));
            geo.setLongitude(Double.parseDouble(inputline[11]));
            city2geo.put(inputline[3], geo);
        }

        inputfile.close();
        inputfile = new MyFile("gazetter/Counties.csv");

        while(inputfile.hasNextLine()) {
            String[] inputline = inputfile.getNextLine().split(",");
            MyGeolocation geo = new MyGeolocation();
            geo.setLatitude(Double.parseDouble(inputline[8]));
            geo.setLongitude(Double.parseDouble(inputline[9]));
            county2geo.put(inputline[3], geo);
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

        for(String zip : zip2geo.keySet()) {
            System.out.println(zip + ":" + zip2geo.get(zip));
        }

    }

    public static String appendzero(String line) {
        while(line.length() < 5) {
            line = "0" + line;
        }

        return line;
    }
}
