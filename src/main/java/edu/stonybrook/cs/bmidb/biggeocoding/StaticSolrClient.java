package edu.stonybrook.cs.bmidb.biggeocoding;

import java.io.IOException;
import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.impl.HttpSolrClient;

public class StaticSolrClient {
    public static SolrClient tigersolr;
    public static SolrClient parcelsolr;
    public static SolrClient oasolr;
    public static SolrClient osmsolr;
    public static SolrClient samsolr;
    private static StaticSolrClient ps;

    static {
        StringBuilder var10002 = new StringBuilder("http://localhost:8983/solr/");
        PersonalSettings.getPersonalSettings().getClass();
        tigersolr = (new HttpSolrClient.Builder(var10002.append("tiger_split_shortterm").append("/").toString())).build();
        var10002 = new StringBuilder("http://localhost:8983/solr/");
        PersonalSettings.getPersonalSettings().getClass();
        parcelsolr = (new HttpSolrClient.Builder(var10002.append("Parcel1.0.1").append("/").toString())).build();
        var10002 = new StringBuilder("http://localhost:8983/solr/");
        PersonalSettings.getPersonalSettings().getClass();
        oasolr = (new HttpSolrClient.Builder(var10002.append("OpenAddressShortTerm").append("/").toString())).build();
        var10002 = new StringBuilder("http://localhost:8983/solr/");
        PersonalSettings.getPersonalSettings().getClass();
        osmsolr = (new HttpSolrClient.Builder(var10002.append("OSM_V1.9").append("/").toString())).build();
        var10002 = new StringBuilder("http://localhost:8983/solr/");
        PersonalSettings.getPersonalSettings().getClass();
        samsolr = (new HttpSolrClient.Builder(var10002.append("SAM0.0.6").append("/").toString())).build();
    }

    private StaticSolrClient() {
    }

    public static StaticSolrClient getStaticSolrClient() {
        if (ps == null) {
            ps = new StaticSolrClient();
        }

        return ps;
    }

    public static SolrClient returnClient(String name) {
        PersonalSettings.getPersonalSettings().getClass();
        if (name.equals("tiger_split_shortterm")) {
            return tigersolr;
        } else {
            PersonalSettings.getPersonalSettings().getClass();
            if (name.equals("Parcel1.0.1")) {
                return parcelsolr;
            } else {
                PersonalSettings.getPersonalSettings().getClass();
                if (name.equals("OpenAddressShortTerm")) {
                    return oasolr;
                } else {
                    PersonalSettings.getPersonalSettings().getClass();
                    if (name.equals("OSM_V1.9")) {
                        return osmsolr;
                    } else {
                        PersonalSettings.getPersonalSettings().getClass();
                        return name.equals("SAM0.0.6") ? samsolr : null;
                    }
                }
            }
        }
    }

    public static void close() {
        try {
            tigersolr.close();
            parcelsolr.close();
            oasolr.close();
            osmsolr.close();
            samsolr.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}