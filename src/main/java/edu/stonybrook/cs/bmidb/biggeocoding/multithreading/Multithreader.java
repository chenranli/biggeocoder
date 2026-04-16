//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.multithreading;

import edu.stonybrook.cs.bmidb.biggeocoding.MyFile;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.StaticSolrClient;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.DatabaseFacade;
import edu.stonybrook.cs.bmidb.biggeocoding.parser.MyParser;
import edu.stonybrook.cs.bmidb.biggeocoding.parser.MyParser2;
import edu.stonybrook.cs.bmidb.biggeocoding.responsehandler.ResponseFacade;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.Semaphore;

public class Multithreader {
    private int numberOfThreads = 16;
    private final String inputfilename;
    private final String outputfilename;
    private final int mode;
    private int perfects = 0;
    private double perfectsdistance = (double)0.0F;
    private int perfectcorrects = 0;
    double totaldistance = (double)0.0F;
    private double correctdistance = (double)0.0F;
    private int exceptions = 0;
    private long initialtime;
    private ArrayList<Double> avedistance = new ArrayList();
    static long startTime = System.currentTimeMillis();
    private int scanned = 0;
    private double totaltime = (double)0.0F;
    private int counterscanned = 0;
    private int correct = 0;
    private FileWriter out;
    public HashMap<String, Integer> typescount = new HashMap();
    private SourceType[] typesToBeTested;
    private int maxNumber;

    public Multithreader(SourceType[] typesToBeTested, int maxNumber, String inputfilename, String outputfilename, int mode, int numofthreads) {
        this.typesToBeTested = typesToBeTested;
        this.maxNumber = maxNumber;
        this.inputfilename = inputfilename;
        this.outputfilename = outputfilename;
        this.mode = mode;
        this.numberOfThreads = numofthreads;

        for(SourceType sourcetype : typesToBeTested) {
            this.typescount.put(sourcetype.name(), 0);
        }

        System.out.println("InitFinished");
    }

    public MyThread assignThread(Semaphore s) throws InterruptedException {
        s.acquire();
        return new MyThread(this, 10, s, this.typesToBeTested);
    }

    public void run() throws IOException, InterruptedException {
        new Date();
        MyFile inputfile = new MyFile(this.inputfilename);
        this.out = new FileWriter(this.outputfilename);
        System.out.println(this.outputfilename);
        if (this.mode == 4 || this.mode == 5 || this.mode == 6 || this.mode == 7) {
            String[] headers = new String[]{"latitude", "longitude", "address1", "address2", "city", "county", "state", "zipcode", "country"};
            String[] strs = inputfile.getNextLine().split(",");

            for(int i = 0; i < strs.length; ++i) {
                for(int j = 0; j < headers.length; ++j) {
                    if (strs[i].equals(headers[j])) {
                        MyParser2.indexes[j] = i;
                    }
                }
            }
        }

        DatabaseFacade dbFacade = new DatabaseFacade();
        ResponseFacade rpFacade = new ResponseFacade();
        MyParser myparser = new MyParser();
        MyParser2 myparser2 = new MyParser2();
        Semaphore s = new Semaphore(this.numberOfThreads);
        this.initialtime = System.currentTimeMillis() - startTime;
        this.avedistance.add((double)0.0F);
        this.avedistance.add((double)0.0F);
        this.avedistance.add((double)0.0F);
        this.avedistance.add((double)0.0F);
        this.avedistance.add((double)0.0F);
        this.avedistance.add((double)0.0F);

        while(inputfile.hasNextLine() && this.scanned < this.maxNumber) {
            String line = inputfile.getNextLine();
            String[] addresses;
            if (this.mode != 4 && this.mode != 5 && this.mode != 6 && this.mode != 7) {
                addresses = line.split(",");
            } else {
                addresses = new String[]{"", "", "", "", "", "", "", "", ""};
                String[] addressessplited = line.split(",");

                for(int i = 0; i < addressessplited.length; ++i) {
                    addresses[i] = addressessplited[i];
                }
            }

            if (!addresses[4].contains("LOCALITY")) {
                MyThread mythread = this.assignThread(s);
                mythread.setDbFacade(dbFacade);
                mythread.setRpFacade(rpFacade);
                if (this.mode != 4 && this.mode != 5 && this.mode != 6 && this.mode != 7) {
                    mythread.setParser(myparser);
                } else {
                    mythread.setParser2(myparser2);
                }

                mythread.setTypescount(this.typescount);
                mythread.setPrintWriter(this.out);
                mythread.setMode(this.mode);
                mythread.setAvedistance(this.avedistance);
                mythread.setTypesToBeTested(this.typesToBeTested);
                ++this.scanned;
                mythread.setIndex(this.scanned);
                mythread.setComponents(addresses);
                mythread.start();
                ++this.counterscanned;
            }
        }

        while(!s.tryAcquire(this.numberOfThreads)) {
            Thread.sleep(1L);
        }

        System.out.flush();
        this.out.flush();
        StaticSolrClient.close();
        this.printOutput();
    }

    private void printOutput() throws IOException {
        if ((this.mode > 1 || this.mode == 0) && this.mode != 5 && this.mode != 7) {
            this.counterscanned = this.scanned - this.exceptions;
            this.out.write("Scanned:" + this.scanned + "\n");
            this.out.write("Counter_scanned:" + this.counterscanned + "\n");
            this.out.write("Correct_number:" + this.correct + "\n");
            this.out.write("accuracy:" + (float)((double)this.correct * (double)100.0F) / (float)this.counterscanned + "%\n");
            long endTime = System.currentTimeMillis();
            this.out.write("Initial_time:" + this.initialtime / 1000L + "s\n");
            this.totaltime = (double)(endTime - startTime);
            this.out.write("Total_time:" + this.totaltime / (double)1000.0F + "s\n");
            this.out.write("Average Distance:" + (Double)this.avedistance.get(0) / (Double)this.avedistance.get(2) + "\n");
            this.out.write("Average Choose Distance:" + (Double)this.avedistance.get(1) / (Double)this.avedistance.get(3) + "\n");
            this.out.write("Average Correct Distance:" + this.correctdistance / (double)this.correct + "\n");
            this.out.write("Perfect_numbers:" + this.perfects + "\n");
            this.out.write("Perfect_Correct_numbers:" + this.perfectcorrects + "\n");
            this.out.write("Average Perfect Distance:" + this.perfectsdistance / (double)this.perfects + "\n");

            for(String key : this.typescount.keySet()) {
                this.out.write(key + ":" + this.typescount.get(key) + "\n");
            }

            System.out.println("Scanned:" + this.scanned + "\n");
            System.out.println("Counter_scanned:" + this.counterscanned + "\n");
            System.out.println("Correct_number:" + this.correct + "\n");
            System.out.println("Total Correct Distance:" + this.correctdistance);
            System.out.println("Correct:" + this.correct);
            System.out.println("Average Correct Distance:" + this.correctdistance / (double)this.correct);
            System.out.println("accuracy:" + (float)((double)this.correct * (double)100.0F) / (float)this.counterscanned + "%");
            System.out.println("Total_time:" + this.totaltime / (double)1000.0F + "s\n");
            String stateskippedstring = "[";
            stateskippedstring = stateskippedstring + "]";
            this.out.write(stateskippedstring + "\n");
        }

        this.out.flush();
        this.out.close();
    }

    public synchronized void increasePerfects() {
        ++this.perfects;
    }

    public synchronized void increasePerfectsDistance(double distance) {
        this.perfectsdistance += distance;
        if (distance < (double)400.0F) {
            ++this.perfectcorrects;
        }

    }

    public synchronized void increaseException() {
        ++this.exceptions;
    }

    public synchronized void increaseCorrect() {
        ++this.correct;
    }

    public synchronized void increaseCorrectDistance(double minDistance) {
        this.correctdistance += minDistance;
    }

    public synchronized void increaseCorrect(String outputline) {
        ++this.correct;

        try {
            this.out.write(outputline + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
