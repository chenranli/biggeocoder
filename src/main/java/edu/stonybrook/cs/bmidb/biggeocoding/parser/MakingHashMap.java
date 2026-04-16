//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.parser;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;

public class MakingHashMap {
    public MakingHashMap() {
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

    public static Object readObject(String path) throws IOException, ClassNotFoundException {
        FileInputStream in = new FileInputStream(path);
        ObjectInputStream objread = new ObjectInputStream(in);
        Object map = objread.readObject();
        objread.close();
        return map;
    }

    public static void main(String[] args) throws IOException {
        HashMap<Integer, String> countycode = new HashMap();
        HashMap<String, HashMap<String, HashMap<String, int[]>>> CountyZipcodeFullname = new HashMap();
        HashMap<String, HashMap<String, HashMap<String, HashMap<Integer, Integer>>>> CountyZipcodeFullnameBaseNumber = new HashMap();
        HashMap<String, HashMap<String, int[]>> ZipcodeFullname = new HashMap();
        HashMap<String, HashMap<String, HashMap<Integer, Integer>>> ZipcodeFullnameBaseNumber = new HashMap();
        HashMap<String, int[]> Zipcode = new HashMap();
        HashMap<String, HashMap<Integer, Integer>> ZipcodeBaseNumber = new HashMap();
        BufferedReader f = new BufferedReader(new FileReader("NY_County_Code.txt"));

        for(String line = f.readLine(); line != null; line = f.readLine()) {
            line = line.trim();
            String[] lines = line.split(",");
            countycode.put(Integer.parseInt(lines[2]), lines[3].split(" ")[0]);
        }

        f.close();
        System.out.println("Countyname finish");

        for(int i = 1; i <= 123; i += 2) {
            String filename = "";
            System.out.println(i);
            if (i < 10) {
                filename = "V1.3/tl_2016_3600" + i + "_addrfeat_filtered_V1.3.csv";
            } else if (i < 100) {
                filename = "V1.3/tl_2016_360" + i + "_addrfeat_filtered_V1.3.csv";
            } else {
                filename = "V1.3/tl_2016_36" + i + "_addrfeat_filtered_V1.3.csv";
            }

            f = new BufferedReader(new FileReader(filename));
            f.readLine();
            String var30 = f.readLine();
            String county = (String)countycode.get(i);
            CountyZipcodeFullname.put(county, new HashMap());
            CountyZipcodeFullnameBaseNumber.put(county, new HashMap());

            while(var30 != null) {
                var30 = var30.trim();
                String[] tokens = var30.split(",");
                String fullname = tokens[2];
                String LHNBASE = tokens[3];
                String RHNBASE = tokens[4];
                String ZIPL = tokens[9];
                String ZIPR = tokens[10];
                var30 = f.readLine();
                if (!ZIPL.equals("")) {
                    if (((HashMap)CountyZipcodeFullname.get(county)).containsKey(ZIPL)) {
                        if (((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPL)).containsKey(fullname)) {
                            int var10002 = ((int[])((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPL)).get(fullname))[1]++;
                        } else {
                            ((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPL)).put(fullname, new int[]{0, 1});
                            ((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPL)).put(fullname, new HashMap());
                        }
                    } else {
                        ((HashMap)CountyZipcodeFullname.get(county)).put(ZIPL, new HashMap());
                        ((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).put(ZIPL, new HashMap());
                        ((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPL)).put(fullname, new int[]{0, 1});
                        ((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPL)).put(fullname, new HashMap());
                    }

                    if (ZipcodeFullname.containsKey(ZIPL)) {
                        if (((HashMap)ZipcodeFullname.get(ZIPL)).containsKey(fullname)) {
                            int var63 = ((int[])((HashMap)ZipcodeFullname.get(ZIPL)).get(fullname))[1]++;
                        } else {
                            ((HashMap)ZipcodeFullname.get(ZIPL)).put(fullname, new int[]{0, 1});
                            ((HashMap)ZipcodeFullnameBaseNumber.get(ZIPL)).put(fullname, new HashMap());
                        }
                    } else {
                        ZipcodeFullname.put(ZIPL, new HashMap());
                        ((HashMap)ZipcodeFullname.get(ZIPL)).put(fullname, new int[]{0, 1});
                        ZipcodeFullnameBaseNumber.put(ZIPL, new HashMap());
                        ((HashMap)ZipcodeFullnameBaseNumber.get(ZIPL)).put(fullname, new HashMap());
                    }

                    if (Zipcode.containsKey(ZIPL)) {
                        int var64 = ((int[])Zipcode.get(ZIPL))[1]++;
                    } else {
                        Zipcode.put(ZIPL, new int[]{0, 1});
                        ZipcodeBaseNumber.put(ZIPL, new HashMap());
                    }

                    if (!LHNBASE.equals("")) {
                        int digits = LHNBASE.length();
                        int var65 = ((int[])((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPL)).get(fullname))[0]++;
                        var65 = ((int[])Zipcode.get(ZIPL))[0]++;
                        var65 = ((int[])((HashMap)ZipcodeFullname.get(ZIPL)).get(fullname))[0]++;
                        if (((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(ZIPL)).get(fullname)).containsKey(digits)) {
                            ((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(ZIPL)).get(fullname)).replace(digits, (Integer)((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(ZIPL)).get(fullname)).get(digits) + 1);
                        } else {
                            ((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(ZIPL)).get(fullname)).put(digits, 1);
                        }

                        if (((HashMap)ZipcodeBaseNumber.get(ZIPL)).containsKey(digits)) {
                            ((HashMap)ZipcodeBaseNumber.get(ZIPL)).replace(digits, (Integer)((HashMap)ZipcodeBaseNumber.get(ZIPL)).get(digits) + 1);
                        } else {
                            ((HashMap)ZipcodeBaseNumber.get(ZIPL)).put(digits, 1);
                        }

                        if (((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPL)).get(fullname)).containsKey(digits)) {
                            ((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPL)).get(fullname)).replace(digits, (Integer)((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPL)).get(fullname)).get(digits) + 1);
                        } else {
                            ((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPL)).get(fullname)).put(digits, 1);
                        }
                    }
                }

                if (!ZIPR.equals("")) {
                    if (((HashMap)CountyZipcodeFullname.get(county)).containsKey(ZIPR)) {
                        if (((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPR)).containsKey(fullname)) {
                            int var68 = ((int[])((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPR)).get(fullname))[1]++;
                        } else {
                            ((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPR)).put(fullname, new int[]{0, 1});
                            ((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPR)).put(fullname, new HashMap());
                        }
                    } else {
                        ((HashMap)CountyZipcodeFullname.get(county)).put(ZIPR, new HashMap());
                        ((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).put(ZIPR, new HashMap());
                        ((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPR)).put(fullname, new int[]{0, 1});
                        ((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPR)).put(fullname, new HashMap());
                    }

                    if (ZipcodeFullname.containsKey(ZIPR)) {
                        if (((HashMap)ZipcodeFullname.get(ZIPR)).containsKey(fullname)) {
                            int var69 = ((int[])((HashMap)ZipcodeFullname.get(ZIPR)).get(fullname))[1]++;
                        } else {
                            ((HashMap)ZipcodeFullname.get(ZIPR)).put(fullname, new int[]{0, 1});
                            ((HashMap)ZipcodeFullnameBaseNumber.get(ZIPR)).put(fullname, new HashMap());
                        }
                    } else {
                        ZipcodeFullname.put(ZIPR, new HashMap());
                        ((HashMap)ZipcodeFullname.get(ZIPR)).put(fullname, new int[]{0, 1});
                        ZipcodeFullnameBaseNumber.put(ZIPR, new HashMap());
                        ((HashMap)ZipcodeFullnameBaseNumber.get(ZIPR)).put(fullname, new HashMap());
                    }

                    if (Zipcode.containsKey(ZIPR)) {
                        int var70 = ((int[])Zipcode.get(ZIPR))[1]++;
                    } else {
                        Zipcode.put(ZIPR, new int[]{0, 1});
                        ZipcodeBaseNumber.put(ZIPR, new HashMap());
                    }

                    if (!RHNBASE.equals("")) {
                        int digits = RHNBASE.length();
                        int var71 = ((int[])((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(ZIPR)).get(fullname))[0]++;
                        var71 = ((int[])Zipcode.get(ZIPR))[0]++;
                        var71 = ((int[])((HashMap)ZipcodeFullname.get(ZIPR)).get(fullname))[0]++;
                        if (((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(ZIPR)).get(fullname)).containsKey(digits)) {
                            ((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(ZIPR)).get(fullname)).replace(digits, (Integer)((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(ZIPR)).get(fullname)).get(digits) + 1);
                        } else {
                            ((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(ZIPR)).get(fullname)).put(digits, 1);
                        }

                        if (((HashMap)ZipcodeBaseNumber.get(ZIPR)).containsKey(digits)) {
                            ((HashMap)ZipcodeBaseNumber.get(ZIPR)).replace(digits, (Integer)((HashMap)ZipcodeBaseNumber.get(ZIPR)).get(digits) + 1);
                        } else {
                            ((HashMap)ZipcodeBaseNumber.get(ZIPR)).put(digits, 1);
                        }

                        if (((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPR)).get(fullname)).containsKey(digits)) {
                            ((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPR)).get(fullname)).replace(digits, (Integer)((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPR)).get(fullname)).get(digits) + 1);
                        } else {
                            ((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(ZIPR)).get(fullname)).put(digits, 1);
                        }
                    }
                }
            }

            f.close();
        }

        HashMap<String, HashMap<String, HashMap<String, Double>>> ProbCountyZipcodeFullname = new HashMap();
        HashMap<String, HashMap<String, HashMap<String, Integer>>> CountyZipcodeFullnameBaseDigits = new HashMap();
        HashMap<String, HashMap<String, Double>> ProbZipcodeFullname = new HashMap();
        HashMap<String, HashMap<String, Integer>> ZipcodeFullnameBaseDigits = new HashMap();
        HashMap<String, Double> ProbZipcode = new HashMap();
        HashMap<String, Integer> ZipcodeBaseDigits = new HashMap();

        for(String zipcode : Zipcode.keySet()) {
            Double probs = (double)((int[])Zipcode.get(zipcode))[0] / (double)((int[])Zipcode.get(zipcode))[1];
            if (probs >= 0.95) {
                ProbZipcode.put(zipcode, probs);
                int maxd = 0;
                int md = 0;

                for(Integer d : ((HashMap)ZipcodeBaseNumber.get(zipcode)).keySet()) {
                    if ((Integer)((HashMap)ZipcodeBaseNumber.get(zipcode)).get(d) > maxd) {
                        maxd = (Integer)((HashMap)ZipcodeBaseNumber.get(zipcode)).get(d);
                        md = d;
                    }
                }

                ZipcodeBaseDigits.put(zipcode, md);
            }
        }

        for(String zipcode : ZipcodeFullname.keySet()) {
            ProbZipcodeFullname.put(zipcode, new HashMap());
            ZipcodeFullnameBaseDigits.put(zipcode, new HashMap());

            for(String fullname : ((HashMap)ZipcodeFullname.get(zipcode)).keySet()) {
                Double probs = (double)((int[])((HashMap)ZipcodeFullname.get(zipcode)).get(fullname))[0] / (double)((int[])((HashMap)ZipcodeFullname.get(zipcode)).get(fullname))[1];
                if (probs >= 0.95) {
                    ((HashMap)ProbZipcodeFullname.get(zipcode)).put(fullname, probs);
                    int maxd = 0;
                    int md = 0;

                    for(Integer d : ((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(zipcode)).get(fullname)).keySet()) {
                        if ((Integer)((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(zipcode)).get(fullname)).get(d) > maxd) {
                            maxd = (Integer)((HashMap)((HashMap)ZipcodeFullnameBaseNumber.get(zipcode)).get(fullname)).get(d);
                            md = d;
                        }
                    }

                    ((HashMap)ZipcodeFullnameBaseDigits.get(zipcode)).put(fullname, md);
                }
            }
        }

        for(String county : CountyZipcodeFullname.keySet()) {
            ProbCountyZipcodeFullname.put(county, new HashMap());
            CountyZipcodeFullnameBaseDigits.put(county, new HashMap());

            for(String zipcode : ((HashMap)CountyZipcodeFullname.get(county)).keySet()) {
                ((HashMap)ProbCountyZipcodeFullname.get(county)).put(zipcode, new HashMap());
                ((HashMap)CountyZipcodeFullnameBaseDigits.get(county)).put(zipcode, new HashMap());

                for(String fullname : ((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(zipcode)).keySet()) {
                    Double probs = (double)((int[])((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(zipcode)).get(fullname))[0] / (double)((int[])((HashMap)((HashMap)CountyZipcodeFullname.get(county)).get(zipcode)).get(fullname))[1];
                    if (probs >= 0.95) {
                        ((HashMap)((HashMap)ProbCountyZipcodeFullname.get(county)).get(zipcode)).put(fullname, probs);
                        int maxd = 0;
                        int md = 0;

                        for(Integer d : ((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(zipcode)).get(fullname)).keySet()) {
                            if ((Integer)((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(zipcode)).get(fullname)).get(d) > maxd) {
                                maxd = (Integer)((HashMap)((HashMap)((HashMap)CountyZipcodeFullnameBaseNumber.get(county)).get(zipcode)).get(fullname)).get(d);
                                md = d;
                            }
                        }

                        ((HashMap)((HashMap)CountyZipcodeFullnameBaseDigits.get(county)).get(zipcode)).put(fullname, md);
                    }
                }
            }
        }

        for(String e : ((HashMap)((HashMap)CountyZipcodeFullname.get("Queens")).get("11413")).keySet()) {
            ;
        }

        System.out.println(ProbZipcode.get("11413"));
        System.out.println(ProbZipcode.get("11378"));

        try {
            writeObject("supportData3/Z.db", ProbZipcode);
            writeObject("supportData3/ZB.db", ZipcodeBaseDigits);
            writeObject("supportData3/ZF.db", ZipcodeFullname);
            writeObject("supportData3/ZFB.db", ZipcodeFullnameBaseDigits);
            writeObject("supportData3/CZF.db", ProbCountyZipcodeFullname);
            writeObject("supportData3/CZFB.db", CountyZipcodeFullnameBaseDigits);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
ss