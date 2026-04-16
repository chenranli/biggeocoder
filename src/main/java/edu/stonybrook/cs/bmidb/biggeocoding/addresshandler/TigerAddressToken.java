package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class TigerAddressToken extends AddressToken {
    public static int STATE_ID = 0;
    public static int COUNTY_ID = 1;
    public static int LHN_BASE_ID = 2;
    public static int LFROMHN_ID = 3;
    public static int LTOHN_ID = 4;
    public static int RHN_BASE_ID = 5;
    public static int RFROMHN_ID = 6;
    public static int RTOHN_ID = 7;
    public static int ZIPL_ID = 8;
    public static int ZIPR_ID = 9;
    public static int FULL_NAME_ID = 10;
    public static int PREFIX_ID = 11;
    public static int POSFIX_ID = 12;
    public static Class<?>[] TIGERArray = new Class[]{TigerAddressState.class, TigerAddressCounty.class, TigerAddressLHN_BASE.class, TigerAddressLFROMHN.class, TigerAddressLTOHN.class, TigerAddressRHN_BASE.class, TigerAddressRFROMHN.class, TigerAddressRTOHN.class, TigerAddressZIPL.class, TigerAddressZIPR.class, TigerAddressFULL_NAME.class, TigerAddressPrefix.class, TigerAddressPosfix.class};

    public TigerAddressToken() {
    }

    public TigerAddressToken(String value, boolean isNum) {
        super(value, isNum);
    }

    public Class<?>[] getAddressTokensClasses() {
        return TIGERArray;
    }
}
