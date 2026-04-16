//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.rawdata;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class OSMFilterApplying {
    public OSMFilterApplying() {
    }

    public static void main(String[] args) throws IOException {
        OSMFilterApplying ofa = new OSMFilterApplying();
        String folderAddress = "data/OSM/";
        String[] files = new String[]{"Final-new-york_osm_polygon.csv", "Final-new-york_osm_line.csv", "Final-new-york_osm_point2.csv"};
        String outputFile = "data/OSM/OSM_V1.7.csv";
        BufferedWriter fw = null;
        fw = new BufferedWriter(new FileWriter(new File(outputFile)));
        int skipped = 0;

        for(int i = 0; i < files.length; ++i) {
            skipped += ofa.run(folderAddress + files[i], fw, i);
        }

        System.out.println(skipped);
        fw.close();
    }

    public int run(String file, BufferedWriter fw, int k) throws IOException {
        int skipped = 0;
        BufferedReader br = new BufferedReader(new FileReader(new File(file)));
        String line = br.readLine();
        if (k == 0) {
            fw.write(line + "\n");
        }

        int num = 2;

        while((line = br.readLine()) != null) {
            ++num;
            String[] tokens = line.split(",");

            for(int i = 0; i < tokens.length; ++i) {
                tokens[i] = tokens[i].trim();
            }

            tokens[3] = this.zipcodeCleaner(tokens[3]);
            if (tokens[3] != null && tokens[5].length() != 0) {
                tokens[5] = tokens[5].toLowerCase();
                String outputRow = "";

                for(int i = 0; i < tokens.length; ++i) {
                    outputRow = outputRow + tokens[i];
                    if (i != tokens.length - 1) {
                        outputRow = outputRow + ",";
                    } else {
                        outputRow = outputRow + "\n";
                    }
                }

                fw.write(outputRow);
            } else {
                ++skipped;
            }
        }

        fw.flush();
        br.close();
        return skipped;
    }

    private String zipcodeCleaner(String input) {
        String ans;
        if (input != "" && input.length() >= 5) {
            if (input.length() > 5) {
                System.out.println(input);
                if (input.contains(" ")) {
                    ans = input.split(" ")[1];
                } else {
                    ans = null;
                }
            } else {
                ans = input;
            }
        } else {
            System.out.println(input);
            ans = null;
        }

        for(int i = 0; ans != null && i < ans.length(); ++i) {
            if (Character.isAlphabetic(ans.charAt(i))) {
                ans = null;
            }
        }

        return ans;
    }
}
