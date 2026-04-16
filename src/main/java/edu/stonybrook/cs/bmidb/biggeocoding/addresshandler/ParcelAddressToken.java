package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class ParcelAddressToken extends AddressToken {
    public static int COUNTY_ID = 0;
    public static int MUNI_NAME_ID = 1;
    public static int CT_NAME_ID = 2;
    public static int PREFIX_ID = 3;
    public static int LOC_STREET_ID = 4;
    public static int POSTFIX_ID = 5;
    public static int LOC_ZIP_ID = 6;
    public static int BASE_NUM_ID = 7;
    public static int BUILD_NUM_ID = 8;
    public static Class<?>[] ParcelArray = new Class[]{ParcelAddressCOUNTY.class, ParcelAddressMUNI_NAME.class, ParcelAddressCT_NAME.class, ParcelAddressPrefix.class, ParcelAddressLOC_STREET.class, ParcelAddressPostfix.class, ParcelAddressLOC_ZIP.class, ParcelAddressBASE_NUM.class, ParcelAddressBUILD_NUM.class};

    public ParcelAddressToken() {
    }

    public ParcelAddressToken(String value, boolean isNum) {
        super(value, isNum);
    }

    public Class<?>[] getAddressTokensClasses() {
        return ParcelArray;
    }
}
