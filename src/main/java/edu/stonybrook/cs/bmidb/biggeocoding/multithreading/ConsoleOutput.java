//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.multithreading;

import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.DatabaseFacade;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.OSMSourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.ParcelSourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.SourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.TIGERSourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.BuildingNumberZeroException;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.OutofCountryException;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.OutofStateException;
import edu.stonybrook.cs.bmidb.biggeocoding.parser.MyParser;
import edu.stonybrook.cs.bmidb.biggeocoding.responsehandler.ResponseFacade;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ConsoleOutput {
    public ConsoleOutput() {
    }

    public static void main(String[] args) throws FileNotFoundException {
        MyParser parser = new MyParser();
        DatabaseFacade dbFacade = new DatabaseFacade();
        new ResponseFacade();
        SourceType[] typesToBeTested = new SourceType[]{SourceType.TIGER};
        HashMap<SourceType, SourceMap> typeToMap = new HashMap();
        typeToMap.put(SourceType.TIGER, new TIGERSourceMap());
        typeToMap.put(SourceType.PARCEL, new ParcelSourceMap());
        typeToMap.put(SourceType.OPENSTREETMAP, new OSMSourceMap());
        Scanner s = new Scanner(System.in);

        while(s.hasNextLine()) {
            String line = s.nextLine();
            if (line.charAt(0) != '#') {
                String[] tokens = line.split(",");
                String[] components = new String[]{"", "", "0.0", "0.0", "", "", "", "", "", "USA"};

                for(int i = 0; i < 4; ++i) {
                    tokens[0].trim();
                }

                components[6] = tokens[0];
                components[7] = tokens[2];
                components[8] = tokens[3];
                MyAddressNew myaddress = null;

                try {
                    myaddress = parser.parse(components);
                    ArrayList<AddressToken> tokenlist = myaddress.getTokens();
                    ((AddressToken)tokenlist.get(InputAddressToken.TOWN_ID)).setVal(tokens[1]);
                    System.out.println(myaddress);
                } catch (OutofStateException var18) {
                    System.out.println("out of state");
                } catch (OutofCountryException var19) {
                    System.out.println("out of country");
                } catch (BuildingNumberZeroException var20) {
                    System.out.println("building number zero");
                } catch (Exception e) {
                    e.printStackTrace();
                    System.out.println("parsing error");
                }

                MyResponse response = null;

                for(SourceType sourceType : typesToBeTested) {
                    SourceMap source = (SourceMap)typeToMap.get(sourceType);
                    System.out.println(source);
                    response = dbFacade.sendToSolr(myaddress, source);

                    int trycount;
                    for(trycount = 0; response.getResponseAddress() == null; response = dbFacade.resendToSolr(myaddress, source, trycount)) {
                        ++trycount;
                        if (trycount > 3) {
                            break;
                        }
                    }

                    if (trycount <= 3 && response.getResponseAddress() != null) {
                        source.responseAnalyzer(response);
                        System.out.println(response.getResponseAddress());
                        System.out.println(response.getBestgeolocation());
                    } else {
                        System.out.println(myaddress);
                        System.out.println("------------------------------------------------------");
                    }
                }
            }
        }

    }
}
