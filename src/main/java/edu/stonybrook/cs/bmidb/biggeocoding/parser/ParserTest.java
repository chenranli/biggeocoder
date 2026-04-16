//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.parser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;

public class ParserTest {
    public ParserTest() {
    }

    public static Object readObject(String path) throws IOException, ClassNotFoundException {
        FileInputStream in = new FileInputStream(path);
        ObjectInputStream objread = new ObjectInputStream(in);
        Object map = objread.readObject();
        objread.close();
        return map;
    }

    public static void writeObject(String path, Object map) throws IOException {
        File f = new File(path);
        f.createNewFile();
        FileOutputStream out = new FileOutputStream(f);
        ObjectOutputStream objwrite = new ObjectOutputStream(out);
        objwrite.writeObject(map);
        objwrite.flush();
        objwrite.close();
    }

    public static void main(String[] args) throws IOException {
        HashMap<String, HashMap<String, HashMap<String, Double>>> ProbCountyZipcodeFullname = null;
        HashMap<String, HashMap<String, HashMap<String, Integer>>> CountyZipcodeFullnameBaseDigits = null;
        HashMap<String, HashMap<String, Double>> ProbZipcodeFullname = null;
        HashMap<String, HashMap<String, Integer>> ZipcodeFullnameBaseDigits = null;
        HashMap<String, HashMap<String, Double>> ProbZipcodeFullname2 = new HashMap();
        HashMap<String, HashMap<String, Integer>> ZipcodeFullnameBaseDigits2 = new HashMap();

        try {
            ProbCountyZipcodeFullname = (HashMap)readObject("supportData/CZF.db");
            CountyZipcodeFullnameBaseDigits = (HashMap)readObject("supportData/CZFB.db");
            ProbZipcodeFullname = (HashMap)readObject("supportData/ZF.db");
            ZipcodeFullnameBaseDigits = (HashMap)readObject("supportData/ZFB.db");
        } catch (Exception e) {
            e.printStackTrace();
        }

        for(String zipcode : ProbZipcodeFullname.keySet()) {
            ProbZipcodeFullname2.put(zipcode, new HashMap());
            ZipcodeFullnameBaseDigits2.put(zipcode, new HashMap());

            for(String fullname : ((HashMap)ProbZipcodeFullname.get(zipcode)).keySet()) {
                System.out.println(zipcode + "," + fullname);
                System.out.println(((Double)((HashMap)ProbZipcodeFullname.get(zipcode)).get(fullname)).getClass().getName());
                if ((Double)((HashMap)ProbZipcodeFullname.get(zipcode)).get(fullname) > 0.95) {
                    ((HashMap)ProbZipcodeFullname2.get(zipcode)).put(fullname, (Double)((HashMap)ProbZipcodeFullname.get(zipcode)).get(fullname));
                    ((HashMap)ZipcodeFullnameBaseDigits2.get(zipcode)).put(fullname, (Integer)((HashMap)ZipcodeFullnameBaseDigits.get(zipcode)).get(fullname));
                }
            }
        }

        writeObject("supportData2/ZF.db", ProbZipcodeFullname2);
        writeObject("supportData2/ZFB.db", ZipcodeFullnameBaseDigits2);
    }
}
