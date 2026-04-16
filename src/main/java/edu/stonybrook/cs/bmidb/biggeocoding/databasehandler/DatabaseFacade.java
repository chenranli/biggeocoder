package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.SourceMap;
import java.io.FileNotFoundException;

public class DatabaseFacade {
    DatabaseHandler solr = new SolrHandler();

    public DatabaseFacade() throws FileNotFoundException {
    }

    public void setSolrParameters(String port) {
        this.solr.setParameters(port);
    }

    public MyResponse sendToSolr(MyAddressNew myaddress, SourceMap source) {
        return this.solr.sendQuery(myaddress, source);
    }

    public MyResponse resendToSolr(MyAddressNew myaddress, SourceMap source, int trycount) {
        return this.solr.resendQuery(myaddress, source, trycount);
    }
}