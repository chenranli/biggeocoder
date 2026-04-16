package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class InputAddressToken extends AddressToken {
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

    public InputAddressToken(String value, boolean isNum) {
        super(value, isNum);
    }

    public Class<?>[] getAddressTokensClasses() {
        return null;
    }
}
