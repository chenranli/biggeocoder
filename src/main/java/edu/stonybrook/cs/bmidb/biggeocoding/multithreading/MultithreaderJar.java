//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.multithreading;

import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import java.io.IOException;
import java.util.HashMap;

public class MultithreaderJar {
    public MultithreaderJar() {
    }

    public static void main(String[] args) {
        SourceType[] typesToBeTested = new SourceType[]{SourceType.OpenAddress, SourceType.PARCEL, SourceType.SAM, SourceType.TIGER};
        int length = args.length;
        HashMap<String, SourceType> sourcedic = new HashMap();
        sourcedic.put("SAM", SourceType.SAM);
        sourcedic.put("Tiger", SourceType.TIGER);
        sourcedic.put("Parcel", SourceType.PARCEL);
        sourcedic.put("OpenAddress", SourceType.OpenAddress);
        int mode = 0;
        mode = 2;
        mode = 4;
        mode = 5;
        String inputfilename = args[0];
        String outputfilename = args[1];
        int not = 16;
        int maxNumber = 200000;
        int i = 2;

        while(i < length) {
            if (args[i].equals("-thread")) {
                not = Integer.parseInt(args[i + 1]);
                i += 2;
            } else if (args[i].equals("-max")) {
                maxNumber = Integer.parseInt(args[i + 1]);
                i += 2;
            } else if (args[i].equals("-mode")) {
                mode = Integer.parseInt(args[i + 1]);
                i += 2;
            } else if (args[i].equals("-core")) {
                int j;
                for(j = i + 1; j < length && !args[j].contains("-"); ++j) {
                }

                int size = j - i - 1;
                typesToBeTested = new SourceType[size];

                for(int k = i + 1; i < j; ++k) {
                    typesToBeTested[k - i - 1] = (SourceType)sourcedic.get(args[k]);
                }

                i = j;
            }
        }

        if (mode <= 4) {
            mode += 3;
        }

        Multithreader multithreader = new Multithreader(typesToBeTested, maxNumber, inputfilename, outputfilename, mode, not);

        try {
            multithreader.run();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
