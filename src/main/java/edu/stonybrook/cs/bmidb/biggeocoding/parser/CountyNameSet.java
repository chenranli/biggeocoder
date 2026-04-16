//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.parser;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CountyNameSet {
    static String[] countyString = new String[]{"albany", "allegany", "bronx", "broome", "cattaraugus", "cayuga", "charlotte", "chautauqua", "chemung", "chenango", "clinton", "columbia", "cortland", "delaware", "dutchess", "erie", "essex", "franklin", "fulton", "genesee", "greene", "hamilton", "herkimer", "jefferson", "kings", "lewis", "livingston", "madison", "monroe", "montgomery", "nassau", "niagara", "new york", "oneida", "onondaga", "ontario", "orange", "orleans", "oswego", "otsego", "putnam", "queens", "rensselaer", "richmond", "rockland", "saratoga", "schenectady", "schoharie", "schuyler", "seneca", "st. lawrence", "state level sites", "steuben", "suffolk", "sullivan", "tioga", "tompkins", "tryon", "ulster", "warren", "washington", "wayne", "westchester", "wyoming", "yates"};
    static Set<String> CountiesName;
    static String[] unitDesignators;
    static Set<String> unitDesignatorsName;
    static String[] unitDesignators2;
    static Set<String> unitDesignatorsName2;

    static {
        CountiesName = new HashSet(Arrays.asList(countyString));
        unitDesignators = new String[]{"apartment", "#", "building", "blank", "department", "floor", "hanger", "key", "lot", "pier", "room", "slip", "space", "stop", "suite", "trailer", "unit", "apt", "bldg", "dept", "fl", "hngr", "rm", "spc", "ste", "trlr"};
        unitDesignatorsName = new HashSet(Arrays.asList(unitDesignators));
        unitDesignators2 = new String[]{"basement", "front", "lobby", "lower", "office", "penthouse", "rear", "side", "upper", "bsmt", "frnt", "lbby", "lowr", "ofc", "ph", "uppr"};
        unitDesignatorsName2 = new HashSet(Arrays.asList(unitDesignators2));
    }

    public CountyNameSet() {
    }
}
