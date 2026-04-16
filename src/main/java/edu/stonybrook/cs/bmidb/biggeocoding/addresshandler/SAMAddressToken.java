package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public class SAMAddressToken extends AddressToken {
    public static int BaseNum_ID = 0;
    public static int AddressNum_ID = 1;
    public static int PreDirecti_ID = 2;
    public static int StreetName_ID = 3;
    public static int PostType_ID = 4;
    public static int PostDirect_ID = 5;
    public static int State_ID = 6;
    public static int ZipCode_ID = 7;
    public static int PlaceName_ID = 8;
    public static int CountyName_ID = 9;
    public static int CityTownName_ID = 10;
    public static Class<?>[] SAMArray = new Class[]{SAMAddressTokenBaseNum.class, SAMAddressTokenAddressNum.class, SAMAddressTokenPreDirecti.class, SAMAddressTokenStreetName.class, SAMAddressTokenPostType.class, SAMAddressTokenPostDirect.class, SAMAddressTokenState.class, SAMAddressTokenZipCode.class, SAMAddressTokenPlaceName.class, SAMAddressTokenCountyName.class, SAMAddressTokenCityTownName.class};

    public SAMAddressToken(String value, boolean isNum) {
        super(value, isNum);
    }

    public Class<?>[] getAddressTokensClasses() {
        return SAMArray;
    }
}
