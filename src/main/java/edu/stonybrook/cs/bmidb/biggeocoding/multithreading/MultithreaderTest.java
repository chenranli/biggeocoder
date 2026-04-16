//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.multithreading;

import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import java.io.IOException;

public class MultithreaderTest {
    public MultithreaderTest() {
    }

    public static void main(String[] args) {
        SourceType[] typesToBeTested = new SourceType[]{SourceType.OpenAddress, SourceType.PARCEL, SourceType.SAM, SourceType.TIGER};
        int mode = 0;
        mode = 2;
        mode = 4;
        mode = 5;
        mode = 7;
        String inputfilename = "input/Google2.csv";
        String outputfilename = "output/Google2.csv";
        int not = 16;
        int maxNumber = 200;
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
