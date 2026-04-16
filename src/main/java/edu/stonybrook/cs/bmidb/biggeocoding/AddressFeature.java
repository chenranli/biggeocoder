package edu.stonybrook.cs.bmidb.biggeocoding;

public enum AddressFeature {
    APT_NUM(true),
    BASE_NUM(true),
    SPLITCHAR(false),
    BUILDING_NUM(true),
    ADDRESS_COMPLEMENT(false),
    STREET_NAME_PREFIX(false),
    STREET_NAME(false),
    STREET_NAME_POSTFIX(false),
    TOWN(false),
    COUNTY(false),
    COUNTRY(false),
    ZIPCODE(true),
    ZIPCODE_EXTRAFOUR(true),
    FULL_ADDRESS(false),
    INTERSECTION(false);

    public static int APT_NUM_ID = 0;
    public static int BASE_NUM_ID = 1;
    public static int SPLITCHAR_ID = 2;
    public static int BUILDING_NUM_ID = 3;
    public static int ADDRESS_COMPLEMENT_ID = 4;
    public static int STREET_NAME_PREFIX_ID = 5;
    public static int STREET_NAME_ID = 6;
    public static int STREET_NAME_POSTFIX_ID = 7;
    public static int TOWN_ID = 8;
    public static int COUNTY_ID = 9;
    public static int COUNTRY_ID = 10;
    public static int ZIPCODE_ID = 11;
    public static int ZIPCODE_EXTRAFOUR_ID = 12;
    public static int FULL_ADDRESS_ID = 13;
    public static int INTERSECTION_ID = 14;
    private Integer val;
    private String str;
    private boolean isNumber;
    private boolean isSet;

    private AddressFeature(boolean isNumber) {
        this.isNumber = isNumber;
        this.isSet = false;
        this.str = null;
        this.val = null;
    }

    public Boolean empty() {
        if (this.isNumber) {
            return this.val == null ? true : false;
        } else {
            return this.str == null ? true : false;
        }
    }

    public String toString() {
        return this.isNumber ? "" + this.val : this.str;
    }

    public Integer getVal() {
        return this.val;
    }

    public boolean isNumber() {
        return this.isNumber;
    }

    public String getStr() {
        return this.str;
    }

    public void setVal(Integer val) {
        this.val = val;
        this.isSet = true;
    }

    public boolean isSet() {
        return this.isSet;
    }

    public void setStr(String str) {
        this.str = str;
        this.isSet = true;
    }
}
