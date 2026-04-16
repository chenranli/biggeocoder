//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.multithreading;

import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.databasehandler.DatabaseFacade;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.OSMSourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.OpenAddressSourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.ParcelSourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.SAMSourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.SourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.TIGERSourceMap;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.BuildingNumberZeroException;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.NoZipCodeException;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.OutofCountryException;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.OutofStateException;
import edu.stonybrook.cs.bmidb.biggeocoding.parser.MyParser;
import edu.stonybrook.cs.bmidb.biggeocoding.parser.MyParser2;
import edu.stonybrook.cs.bmidb.biggeocoding.responsehandler.ResponseFacade;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Semaphore;

public class MyThread extends Thread {
    private String[] components;
    private int counterscanned = 0;
    private int outofstate = 0;
    private int outofcountry = 0;
    private int nozipcode = 0;
    private int parsing = 0;
    private int buildingzero = 0;
    private int retries = 0;
    private int nullnumber = 0;
    private int index = 0;
    private ArrayList<Double> avedistance = new ArrayList();
    private HashSet<Integer> stateskipped = new HashSet();
    private HashMap<String, Integer> typescount = new HashMap();
    private String inputfileString;
    private String outputfileString;
    private int mode;
    private MyParser parser;
    private MyParser2 parser2;
    private DatabaseFacade dbFacade;
    private ResponseFacade rpFacade;
    private MyResponse response = null;
    private Multithreader multithreader;
    private int ID;
    private Semaphore s;
    private FileWriter pw;
    private SourceType[] typesToBeTested;
    private HashMap<SourceType, SourceMap> typeToMap = new HashMap();

    public MyThread(Multithreader multithreader, int i, Semaphore s, SourceType[] typesToBeTested) {
        this.typeToMap.put(SourceType.TIGER, new TIGERSourceMap());
        this.typeToMap.put(SourceType.PARCEL, new ParcelSourceMap());
        this.typeToMap.put(SourceType.OPENSTREETMAP, new OSMSourceMap());
        this.typeToMap.put(SourceType.OpenAddress, new OpenAddressSourceMap());
        this.typeToMap.put(SourceType.SAM, new SAMSourceMap());
        this.multithreader = multithreader;
        this.ID = i;
        this.s = s;
        this.typesToBeTested = typesToBeTested;
    }

    public MyThread(SourceType[] typesToBeTested) {
        this.typeToMap.put(SourceType.TIGER, new TIGERSourceMap());
        this.typeToMap.put(SourceType.PARCEL, new ParcelSourceMap());
        this.typeToMap.put(SourceType.OPENSTREETMAP, new OSMSourceMap());
        this.typeToMap.put(SourceType.OpenAddress, new OpenAddressSourceMap());
        this.typeToMap.put(SourceType.SAM, new SAMSourceMap());
        this.typesToBeTested = typesToBeTested;
    }

    public String[] getComponents() {
        return this.components;
    }

    public void setComponents(String[] components) {
        this.components = components;
    }

    public MyResponse getResponse() {
        return this.response;
    }

    public void run() {
        this.clear();
        if (this.index % 1000 == 0) {
            System.out.println(Thread.currentThread());
        }

        boolean exception = false;
        MyAddressNew myaddress = null;
        String exceptionstr = "";

        try {
            if (this.mode != 4 && this.mode != 5 && this.mode != 6 && this.mode != 7) {
                myaddress = this.parser.parse(this.components);
            } else {
                myaddress = this.parser2.parse(this.components);
            }
        } catch (OutofStateException var37) {
            exceptionstr = "Your input address is out of New York State";
            exception = true;
            this.increasException(1, 0, 0, 0);
        } catch (OutofCountryException var38) {
            exceptionstr = "Your input address is out of USA";
            exception = true;
            this.increasException(0, 1, 0, 0);
        } catch (BuildingNumberZeroException var39) {
            exceptionstr = "Your input address doesn't have a meaningful building number";
            exception = true;
            this.increasException(0, 0, 1, 0);
        } catch (NoZipCodeException var40) {
            exceptionstr = "Your input address doesn't have a zip code";
            exception = true;
            this.increasException(0, 0, 0, 1);
        } catch (Exception e) {
            this.increasException(0, 0, 0, 1);
            exceptionstr = "Exception";
            e.printStackTrace();
            exception = true;
        }

        if ((myaddress == null || exception) && this.multithreader != null) {
            String fullAddress = this.index + ",";

            for(int i = 0; i < this.components.length; ++i) {
                fullAddress = fullAddress + this.components[i] + ",";
            }

            if (this.mode == 0) {
                this.usePrintWriter(this.index + "," + exceptionstr + "\n");
            } else if (this.mode == 2 || this.mode == 4 || this.mode == 5 || this.mode == 6) {
                this.usePrintWriter("-1,-1," + this.index + "," + exceptionstr + "\n");
            }

            this.s.release();
        } else if (exception) {
            if (this.mode == 0) {
                this.usePrintWriter(this.index + "," + exceptionstr + "\n");
            } else if (this.mode == 2 || this.mode == 4 || this.mode == 5 || this.mode == 6) {
                this.usePrintWriter("-1," + this.index + "," + exceptionstr + "\n");
            }

            this.s.release();
        } else {
            double minDistance = Double.MAX_VALUE;
            double totaldistance = (double)0.0F;
            double bestdistance = (double)0.0F;
            double perfectdistance = (double)0.0F;
            double total = (double)0.0F;
            double best = (double)0.0F;
            ArrayList<MyResponse> responses = new ArrayList();
            double maxscore1 = (double)0.0F;
            double truemindis = Double.MAX_VALUE;
            Boolean hasresponse = false;
            MyGeolocation geo = null;
            Boolean hasperfect = false;
            String type = "";
            int totalretrycount = 0;
            MyGeolocation inputLocation = myaddress.getGeolocation();
            String outputline = "";

            SourceType[] var31;
            for(SourceType sourceType : var31 = this.typesToBeTested) {
                SourceMap source = (SourceMap)this.typeToMap.get(sourceType);
                this.response = this.dbFacade.sendToSolr(myaddress, source);

                int trycount;
                for(trycount = 0; this.response.getResponseAddress() == null || !source.acceptableAnalyzer(this.response); this.response = this.dbFacade.resendToSolr(myaddress, source, trycount)) {
                    ++trycount;
                    if (trycount > source.getRetryCount()) {
                        break;
                    }
                }

                if (trycount > 0) {
                    ++this.retries;
                }

                double scores = (double)0.0F;
                if (trycount <= source.getRetryCount() && this.response.getResponseAddress() != null) {
                    ++this.counterscanned;
                    source.responseAnalyzer(this.response);
                    scores = source.matchScores(this.response);
                    if (this.mode != 1 && this.mode != 7) {
                        if (this.mode == 0 || this.mode == 6) {
                            outputline = outputline + scores + "," + this.response.getPrintableDistance(this.index, sourceType.name(), this.mode);
                            if (scores > maxscore1) {
                                type = sourceType.name();
                                maxscore1 = scores;
                                geo = this.response.getBestgeolocation();
                                hasresponse = true;
                            }
                        }
                    } else {
                        outputline = outputline + "0," + this.response.getPrintableDistance(this.index, sourceType.name(), this.mode);
                        hasresponse = true;
                        geo = this.response.getBestgeolocation();
                    }

                    MyGeolocation tmpgeo = this.response.getBestgeolocation();
                    totaldistance += this.calculatedist(inputLocation, tmpgeo);
                    ++total;
                    if (this.mode == 2 || this.mode == 3 || this.mode == 4 || this.mode == 5) {
                        if (hasperfect) {
                            break;
                        }

                        if (this.response.getPerfect() && !sourceType.name().equals("TIGER")) {
                            type = sourceType.name();
                            maxscore1 = scores;
                            geo = this.response.getBestgeolocation();
                            hasresponse = true;
                            hasperfect = true;
                            if (this.mode != 2 && this.mode != 4) {
                                outputline = this.response.getPrintableDistance(this.index, sourceType.name(), this.mode);
                            } else {
                                outputline = scores + "," + trycount + "," + this.response.getPrintableDistance(this.index, sourceType.name(), this.mode);
                            }
                        } else if (scores > maxscore1) {
                            type = sourceType.name();
                            maxscore1 = scores;
                            geo = this.response.getBestgeolocation();
                            hasresponse = true;
                            if (this.mode != 2 && this.mode != 4) {
                                outputline = this.response.getPrintableDistance(this.index, sourceType.name(), this.mode);
                            } else {
                                outputline = scores + "," + trycount + "," + this.response.getPrintableDistance(this.index, sourceType.name(), this.mode);
                            }
                        }
                    }
                } else if (this.mode == 1 || this.mode == 7) {
                    outputline = outputline + "-1,-1\n";
                }

                totalretrycount += trycount + 1;
                Double d = this.response.getDistance();
                responses.add(this.response);
                if (d != null && d < truemindis) {
                    truemindis = d;
                }

                if (hasperfect) {
                    break;
                }
            }

            if (hasresponse) {
                this.increaseCount(type);
                double lat = geo.getLatitude();
                double lon = geo.getLongitude();
                MyGeolocation finalgeo = new MyGeolocation();
                finalgeo.setLatitude(lat);
                finalgeo.setLongitude(lon);
                minDistance = this.calculatedist(inputLocation, finalgeo);
                best = (double)1.0F;
                if (hasperfect) {
                    this.multithreader.increasePerfectsDistance(minDistance);
                    this.multithreader.increasePerfects();
                }
            } else if (this.mode == 0) {
                outputline = this.index + "," + "No Response" + "," + myaddress;
                outputline = outputline.replace("\n", ",");
                outputline = outputline + "\n";
            } else if (this.mode != 1) {
                if (this.mode == 2) {
                    outputline = "-1,-1," + this.index + "," + "No Response" + "," + myaddress;
                    outputline = outputline.replace("\n", ",");
                    outputline = outputline + "\n";
                } else if (this.mode == 3 || this.mode == 4 || this.mode == 5) {
                    outputline = this.index + "," + "No Response";
                    outputline = outputline.replace("\n", ",");
                    outputline = outputline + "\n";
                }
            }

            if (this.multithreader != null) {
                this.setAverage(totaldistance, minDistance, total, best);
                this.threadJobFinished(outputline, this.s, minDistance);
            }

        }
    }

    public double calculatedist(MyGeolocation input, MyGeolocation response) {
        Double lat = Math.toRadians(response.getLatitude());
        Double lat2 = Math.toRadians(input.getLatitude());
        Double dlon = Math.toRadians(response.getLongitude() - input.getLongitude());
        Double dlat = lat - lat2;
        Double a = Math.sin(dlat / (double)2.0F) * Math.sin(dlat / (double)2.0F) + Math.cos(lat) * Math.cos(lat2) * Math.sin(dlon / (double)2.0F) * Math.sin(dlon / (double)2.0F);
        Double c = (double)2.0F * Math.atan2(Math.sqrt(a), Math.sqrt((double)1.0F - a));
        int R = 6371000;
        Double d = (double)R * c;
        return d;
    }

    public synchronized void threadJobFinished(String responsesString, Semaphore s, double minDistance) {
        if (minDistance < (double)400.0F) {
            this.multithreader.increaseCorrectDistance(minDistance);
            this.multithreader.increaseCorrect();
        }

        this.usePrintWriter(responsesString);
        s.release();
    }

    public void clear() {
        this.response = null;
    }

    public int getOutofstate() {
        return this.outofstate;
    }

    public void setOutofstate(int outofstate) {
        this.outofstate = outofstate;
    }

    public int getOutofcountry() {
        return this.outofcountry;
    }

    public void setOutofcountry(int outofcountry) {
        this.outofcountry = outofcountry;
    }

    public int getBuildingzero() {
        return this.buildingzero;
    }

    public void setBuildingzero(int buildingzero) {
        this.buildingzero = buildingzero;
    }

    public HashSet<Integer> getStateskipped() {
        return this.stateskipped;
    }

    public void setStateskipped(HashSet<Integer> stateskipped) {
        this.stateskipped = stateskipped;
    }

    public void setResponse(MyResponse response) {
        this.response = response;
    }

    public ResponseFacade getRpFacade() {
        return this.rpFacade;
    }

    public void setRpFacade(ResponseFacade rpFacade) {
        this.rpFacade = rpFacade;
    }

    public DatabaseFacade getDbFacade() {
        return this.dbFacade;
    }

    public void setDbFacade(DatabaseFacade dbFacade) {
        this.dbFacade = dbFacade;
    }

    public String getInputfileString() {
        return this.inputfileString;
    }

    public void setInputfileString(String inputfileString) {
        this.inputfileString = inputfileString;
    }

    public String getOutputfileString() {
        return this.outputfileString;
    }

    public void setOutputfileString(String outputfileString) {
        this.outputfileString = outputfileString;
    }

    public int getParsing() {
        return this.parsing;
    }

    public void setParsing(int parsing) {
        this.parsing = parsing;
    }

    public int getNullnumber() {
        return this.nullnumber;
    }

    public void setNullnumber(int nullnumber) {
        this.nullnumber = nullnumber;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public int getRetries() {
        return this.retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getMyID() {
        return this.ID;
    }

    public int getCounterscanned() {
        return this.counterscanned;
    }

    public void setCounterscanned(int counterscanned) {
        this.counterscanned = counterscanned;
    }

    public void setPrintWriter(FileWriter pw) {
        this.pw = pw;
    }

    public synchronized void increaseCount(String str) {
        if (this.mode == 2) {
            this.typescount.put(str, (Integer)this.typescount.get(str) + 1);
        }

    }

    public synchronized void setAverage(double totalave, double bestave, double total, double best) {
        if (this.mode != 1) {
            this.avedistance.set(0, (Double)this.avedistance.get(0) + totalave);
            this.avedistance.set(1, (Double)this.avedistance.get(1) + bestave);
            this.avedistance.set(2, (Double)this.avedistance.get(2) + total);
            this.avedistance.set(3, (Double)this.avedistance.get(3) + best);
        }

    }

    public synchronized void increasException(int outofstate, int outofcountry, int zerobuild, int nozip) {
        this.outofstate += outofstate;
        this.outofcountry += outofcountry;
        this.buildingzero += zerobuild;
        this.nozipcode += nozip;
        this.multithreader.increaseException();
    }

    public synchronized void usePrintWriter(String str) {
        try {
            this.pw.write(str);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void setTypesToBeTested(SourceType[] typesToBeTested) {
        this.typesToBeTested = typesToBeTested;
    }

    public int getMode() {
        return this.mode;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    public HashMap<String, Integer> getTypescount() {
        return this.typescount;
    }

    public void setTypescount(HashMap<String, Integer> typescount) {
        this.typescount = typescount;
    }

    public ArrayList<Double> getAvedistance() {
        return this.avedistance;
    }

    public void setAvedistance(ArrayList<Double> avedistance) {
        this.avedistance = avedistance;
    }

    public void setParser(MyParser myparser) {
        this.parser = myparser;
    }

    public MyParser2 getParser2() {
        return this.parser2;
    }

    public void setParser2(MyParser2 parser2) {
        this.parser2 = parser2;
    }
}
