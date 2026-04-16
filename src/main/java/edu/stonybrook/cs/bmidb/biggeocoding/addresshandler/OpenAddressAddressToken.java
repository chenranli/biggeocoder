package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class OpenAddressAddressToken extends AddressToken {
    public static int PREFIX_ID = 0;
    public static int SRTEET_ID = 1;
    public static int POSFIX_ID = 2;
    public static int CITY_ID = 3;
    public static int DISTRICT_ID = 4;
    public static int REGION_ID = 5;
    public static int BASENUM_ID = 6;
    public static int BUILDNUM_ID = 7;
    public static int POSTCODE1_ID = 8;
    public static int POSTCODE2_ID = 9;
    public static Class<?>[] OpenAddressArray = new Class[]{OpenAddressPrefix.class, OpenAddressStreet.class, OpenAddressPosfix.class, OpenAddressCity.class, OpenAddressDISTRICT.class, OpenAddressRegion.class, OpenAddressBASENUM.class, OpenAddressBUILDNUM.class, OpenAddressPOSTCODE1.class, OpenAddressPOSTCODE2.class};

    public OpenAddressAddressToken() {
    }

    public OpenAddressAddressToken(String value, boolean isNum) {
        super(value, isNum);
    }

    public Class<?>[] getAddressTokensClasses() {
        return null;
    }
}
