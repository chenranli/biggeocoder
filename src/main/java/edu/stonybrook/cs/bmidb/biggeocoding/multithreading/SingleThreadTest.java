//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.multithreading;

import edu.stonybrook.cs.bmidb.biggeocoding.MyFile;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.DatabaseFacade;
import edu.stonybrook.cs.bmidb.biggeocoding.parser.MyParser;
import edu.stonybrook.cs.bmidb.biggeocoding.responsehandler.ResponseFacade;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

public class SingleThreadTest {
    public SingleThreadTest() {
    }

    public static void main(String[] args) throws IOException {
        Date date = new Date();
        DatabaseFacade dbFacade = new DatabaseFacade();
        ResponseFacade rpFacade = new ResponseFacade();
        MyParser myparser = new MyParser();
        MyFile inputfile = new MyFile("input/Google_merged2.csv");
        String outputfile = String.format("output/%s_%d.%d.%d.%d.%d.%d.csv", inputfile.getNameWithoutExtension(), date.getYear() + 1900, date.getMonth() + 1, date.getDate(), date.getHours(), date.getMinutes(), date.getSeconds());
        PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(outputfile)));
        System.out.println(outputfile);
        MyThread mythread = new MyThread(new SourceType[]{SourceType.TIGER});
        mythread.setDbFacade(dbFacade);
        mythread.setRpFacade(rpFacade);
        mythread.setParser(myparser);
        int scanned = 0;
        int correct = 0;

        while(inputfile.hasNextLine()) {
            ++scanned;
            String line = inputfile.getNextLine();
            String[] addresses = line.split(",");
            mythread.setIndex(scanned);
            mythread.setComponents(addresses);
            mythread.run();
            MyResponse response = mythread.getResponse();
            if (response == null) {
                String outputline = scanned + "," + line;
                out.println(",ERROR," + outputline);
            } else if (response.getResponseAddress() == null) {
                String outputline = response.getInputAddress().toString();
                outputline = outputline.replace('\n', ',');
                out.println(outputline);
            } else {
                String outputline = response.getInputAddress().toString() + ",," + response.getResponseAddress().toString() + ",," + response.getHigherLevelGeolocations().toString();
                outputline = outputline.replace('\n', ',');
                out.print(outputline);
                Double d = response.getDistance();
                out.print("," + response.getBestgeolocation());
                out.print("," + d);
                out.println("," + (d < (double)400.0F));
                if (d < (double)400.0F) {
                    ++correct;
                }
            }
        }

        out.println("Scanned:" + scanned);
        out.println("Counter_scanned:" + mythread.getCounterscanned());
        System.out.println("Counter_scanned:" + mythread.getCounterscanned());
        System.out.println("Scanned: " + scanned);
        out.println("Correct_number:" + correct);
        System.out.println("Correct_number:" + correct);
        System.out.println("accuracy:" + (float)correct / (float)mythread.getCounterscanned());
        System.out.println("accuracy:" + (double)((float)correct) / ((double)(scanned - mythread.getOutofstate()) + (double)0.0F));
        out.println("accuracy:" + (float)correct / (float)mythread.getCounterscanned());
        String stateskippedstring = "[";

        for(Integer skipped : mythread.getStateskipped()) {
            stateskippedstring = stateskippedstring + skipped + ",";
        }

        stateskippedstring = stateskippedstring + "]";
        out.println(stateskippedstring);
        System.out.println(stateskippedstring);
        out.println("State Skiped:" + mythread.getOutofstate());
        System.out.println("State Skiped:" + mythread.getOutofstate());
        out.println("parsing_problem:" + mythread.getParsing());
        System.out.println("parsing_problem:" + mythread.getParsing());
        out.println("building_num_zero:" + mythread.getBuildingzero());
        System.out.println("building_num_zero:" + mythread.getBuildingzero());
        out.println("retris:" + mythread.getRetries());
        System.out.println("retris:" + mythread.getRetries());
        out.println("no response:" + mythread.getNullnumber());
        System.out.println("no response:" + mythread.getNullnumber());
        out.close();
    }
}
