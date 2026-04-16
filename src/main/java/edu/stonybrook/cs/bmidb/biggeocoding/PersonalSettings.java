package edu.stonybrook.cs.bmidb.biggeocoding;

public class PersonalSettings {
    private static PersonalSettings ps;
    public final String coreName = "shortterm";
    public final String portNumber = "8983";
    public final String coreNameTigerSplit = "tiger_split_shortterm";
    public final String coreNameTiger = "shortterm";
    public final String coreNameOSM = "OSM_V1.9";
    public final String coreNameParcel = "parcel0.0.6";
    public final String coreNameParcelnew = "Parcel1.0.1";
    public final String coreNameOpenAddress = "OpenAddressShortTerm";
    public final String coreNameSAM = "SAM0.0.6";

    private PersonalSettings() {
    }

    public static PersonalSettings getPersonalSettings() {
        if (ps == null) {
            ps = new PersonalSettings();
        }

        return ps;
    }
}
