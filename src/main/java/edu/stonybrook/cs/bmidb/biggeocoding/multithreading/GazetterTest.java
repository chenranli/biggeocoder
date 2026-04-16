//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.multithreading;

import edu.stonybrook.cs.bmidb.biggeocoding.MyFile;
import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.GazetterProcessor;
import edu.stonybrook.cs.bmidb.biggeocoding.parser.MyParser;
import java.io.IOException;

public class GazetterTest {
    public GazetterTest() {
    }

    public static void main(String[] args) throws IOException {
        GazetterProcessor gzp = new GazetterProcessor();
        MyParser myparser = new MyParser();
        MyFile inputfile = new MyFile("input/geolocations_4_important_types.csv");

        while(inputfile.hasNextLine()) {
            String line = inputfile.getNextLine();
            String[] addresses = line.split(",");
            MyAddressNew myaddress = null;

            try {
                myaddress = myparser.parse(addresses);
                MyGeolocation[] geos = gzp.getGeolocations(myaddress);
                System.out.println(myaddress);

                for(MyGeolocation geo : geos) {
                    System.out.println(geo);
                }
            } catch (Exception var12) {
            }
        }

        inputfile.close();
    }
}
