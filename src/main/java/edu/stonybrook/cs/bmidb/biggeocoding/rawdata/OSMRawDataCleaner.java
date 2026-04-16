//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.rawdata;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class OSMRawDataCleaner {
    public OSMRawDataCleaner() {
    }

    public static void main(String[] args) {
        String file = "data/OSM/new-york_osm_point.csv";
        String outputFile = "data/OSM/Final-new-york_osm_point.csv";
        Scanner sc = null;
        BufferedWriter fw = null;

        try {
            sc = new Scanner(new File(file), "UTF-8");
            fw = new BufferedWriter(new FileWriter(new File(outputFile)));
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            System.out.println("ERROR");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("ERROR");
        }

        for(int num = 1; sc.hasNextLine(); ++num) {
            try {
                String line = sc.nextLine();
                System.out.println(num + " " + line);
                if (line.contains(";")) {
                    boolean flag = true;
                    String temp = "";

                    for(int i = 0; i < line.length(); ++i) {
                        char ch = line.charAt(i);
                        if (ch == ';') {
                            flag = false;
                        } else {
                            if (!flag && ch == ',') {
                                flag = true;
                            }

                            if (flag) {
                                temp = temp + ch;
                            }
                        }
                    }

                    fw.write(temp + "\n");
                } else {
                    fw.write(line + "\n");
                }

                fw.flush();
            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("ERROR");
            }
        }

        try {
            fw.flush();
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("ERROR");
        }

        sc.close();
    }
}
