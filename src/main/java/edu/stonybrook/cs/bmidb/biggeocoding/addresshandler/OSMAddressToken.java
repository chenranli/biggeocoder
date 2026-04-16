package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OSMAddressToken extends AddressToken {
    public static int NAME_ID = 0;
    public static int BaseNumber_ID = 1;
    public static int BuildingNumber_ID = 2;
    public static int Prefix_ID = 3;
    public static int StreetName_ID = 4;
    public static int Postfix_ID = 5;
    public static int Zipcode_ID = 6;
    public static int City_ID = 7;
    public static Class[] OSMArray = new Class[]{OSMAddressNAME.class, OSMAddressBaseNumber.class, OSMAddressBuildingNumber.class, OSMAddressPrefix.class, OSMAddressStreetName.class, OSMAddressPostfix.class, OSMAddressZipcode.class, OSMAddressCity.class};

    public OSMAddressToken() {
    }

    public OSMAddressToken(String value, boolean isNum) {
        super(value, isNum);
    }

    public Class<?>[] getAddressTokensClasses() {
        return OSMArray;
    }
}
