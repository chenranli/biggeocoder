//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.parser;

import edu.stonybrook.cs.bmidb.biggeocoding.AddressFeature;
import edu.stonybrook.cs.bmidb.biggeocoding.MyGeolocation;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.AddressToken;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressADDRESS_COMPLEMENT;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressAPT_NUM;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressBASE_NUM;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressBUILDING_NUM;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressCOUNTRY;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressCOUNTY;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressFULL_ADDRESS;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressINTERSECTION;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressSPLITCHAR;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressSTREET_NAME;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressSTREET_NAME_POSTFIX;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressSTREET_NAME_PREFIX;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressTOWN;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressZIPCODE;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.InputAddressZIPCODE_EXTRAFOUR;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.BuildingNumberZeroException;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.NoZipCodeException;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.OutofCountryException;
import edu.stonybrook.cs.bmidb.biggeocoding.myexceptions.OutofStateException;
import java.util.ArrayList;

public class MyParser2 {
    public static int[] indexes = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1};
    public static int streetindex = -1;
    public static CountyNameSet countynameset = new CountyNameSet();
    public static Reformat reformat = new Reformat();

    public MyParser2() {
    }

    public MyAddressNew parse(String[] addressString) throws OutofStateException, OutofCountryException, BuildingNumberZeroException, NumberFormatException, NoZipCodeException {
        MyAddressNew myaddress = new MyAddressNew();
        myaddress.setGeolocation(this.getGeolocation(addressString));

        for(int i = 0; i < addressString.length; ++i) {
            addressString[i] = addressString[i].trim().toLowerCase().replaceAll("[^a-z#-.& 0-9]", "");
        }

        ArrayList<AddressToken> tokenlist = new ArrayList();
        tokenlist.add(new InputAddressAPT_NUM((String)null));
        tokenlist.add(new InputAddressBASE_NUM((String)null));
        tokenlist.add(new InputAddressSPLITCHAR((String)null));
        tokenlist.add(new InputAddressBUILDING_NUM((String)null));
        tokenlist.add(new InputAddressADDRESS_COMPLEMENT((String)null));
        tokenlist.add(new InputAddressSTREET_NAME_PREFIX((String)null));
        tokenlist.add(new InputAddressSTREET_NAME((String)null));
        tokenlist.add(new InputAddressSTREET_NAME_POSTFIX((String)null));
        tokenlist.add(new InputAddressTOWN((String)null));
        tokenlist.add(new InputAddressCOUNTY((String)null));
        tokenlist.add(new InputAddressCOUNTRY((String)null));
        tokenlist.add(new InputAddressZIPCODE((String)null));
        tokenlist.add(new InputAddressZIPCODE_EXTRAFOUR((String)null));
        tokenlist.add(new InputAddressFULL_ADDRESS((String)null));
        tokenlist.add(new InputAddressINTERSECTION((String)null));
        this.tokenizer(addressString, tokenlist);
        String AddressLine = "";
        Boolean start = true;

        for(int i = 2; i < 9; ++i) {
            if (indexes[i] > 0) {
                if (start) {
                    AddressLine = addressString[indexes[i]];
                    start = false;
                } else {
                    AddressLine = AddressLine.concat(" " + addressString[indexes[i]]);
                }
            }
        }

        ((AddressToken)tokenlist.get(AddressFeature.FULL_ADDRESS_ID)).setVal(AddressLine);
        myaddress.setTokens(tokenlist);
        reformat.ReformatOnAddress(myaddress);
        return myaddress;
    }

    public void tokenizer(String[] addressString, ArrayList<AddressToken> tokenlist) throws OutofStateException, OutofCountryException, NumberFormatException, BuildingNumberZeroException, NoZipCodeException {
        Boolean intersection = false;
        ((AddressToken)tokenlist.get(AddressFeature.INTERSECTION_ID)).setVal("false");
        int streetindex = indexes[2];
        if (!addressString[indexes[3]].equals("")) {
            streetindex = indexes[3];
        }

        if (addressString[streetindex].contains("&")) {
            intersection = true;
            ((AddressToken)tokenlist.get(AddressFeature.INTERSECTION_ID)).setVal("true");
            throw new BuildingNumberZeroException((String)null, 0);
        } else {
            this.tokenize_address(addressString, streetindex, intersection, tokenlist);
        }
    }

    public MyGeolocation getGeolocation(String[] addressString) {
        MyGeolocation mg = new MyGeolocation();
        if (indexes[0] < 0) {
            mg.setLatitude((double)0.0F);
            mg.setLongitude((double)0.0F);
        } else if (!addressString[indexes[0]].equals("") && !addressString[indexes[1]].equals("")) {
            Double latitude = Double.parseDouble(addressString[indexes[0]]);
            Double longitude = Double.parseDouble(addressString[indexes[1]]);
            mg.setLatitude(latitude);
            mg.setLongitude(longitude);
        } else {
            mg.setLatitude((double)0.0F);
            mg.setLongitude((double)0.0F);
        }

        return mg;
    }

    public String dealWithLetterNumberCase(String buildingNumber) {
        String temp = "";

        for(int i = 0; i < buildingNumber.length(); ++i) {
            char tmpchar = buildingNumber.charAt(i);
            if (tmpchar >= 'a' && tmpchar <= 'z') {
                temp = temp.concat(String.valueOf(tmpchar - 97));
            } else {
                temp = temp.concat(String.valueOf(tmpchar));
            }
        }

        return temp;
    }

    public String[] break_building_no(String buildingNumber, ArrayList<AddressToken> tokenlist) {
        String[] output = new String[]{"", ""};
        String all_digits_building_no = buildingNumber.replace("(", "").replace(")", "");
        Boolean split_flag = false;
        String[] newlist = new String[2];
        String[] split_list = new String[]{"-", "/", "."};
        ((AddressToken)tokenlist.get(AddressFeature.SPLITCHAR_ID)).setVal((String)null);

        for(String split : split_list) {
            if (all_digits_building_no.contains(split)) {
                split_flag = true;
                ((AddressToken)tokenlist.get(AddressFeature.SPLITCHAR_ID)).setVal(split);
                newlist = all_digits_building_no.split(split);
                if (split.equals(".")) {
                    newlist = all_digits_building_no.split("\\.");
                }
                break;
            }
        }

        if (split_flag) {
            output[0] = this.dealWithLetterNumberCase(newlist[0]);
            output[1] = this.dealWithLetterNumberCase(newlist[1]);
        } else {
            output[1] = this.dealWithLetterNumberCase(all_digits_building_no);
        }

        output[0] = output[0].trim();
        output[1] = output[1].trim();
        return output;
    }

    public void streetNameProcess(String[] temp_list, ArrayList<AddressToken> tokenlist) {
        String street_name = "";
        String apt_num = "";
        int[] ignores = new int[]{-1, -1};
        int state = 0;

        for(int i = 1; i < temp_list.length; ++i) {
            String tmp = temp_list[i];
            if (state == 0) {
                if (CountyNameSet.unitDesignatorsName.contains(tmp)) {
                    state = 1;
                    ignores[0] = i;
                } else if (CountyNameSet.unitDesignatorsName2.contains(tmp)) {
                    state = 2;
                    ignores[0] = i;
                } else if (tmp.charAt(0) == '#') {
                    apt_num = tmp.substring(1);
                    state = 3;
                    ignores[1] = i;
                }
            } else if (state == 1) {
                if (tmp.charAt(0) >= '0' && tmp.charAt(0) <= '9') {
                    apt_num = tmp;
                    state = 3;
                    ignores[1] = i;
                } else if (CountyNameSet.unitDesignatorsName2.contains(tmp)) {
                    state = 3;
                    ignores[0] = i;
                } else if (tmp.charAt(0) == '#') {
                    apt_num = tmp.substring(1);
                    state = 3;
                    ignores[1] = i;
                } else {
                    state = 0;
                    ignores[0] = -1;
                }
            } else if (state == 2) {
                if (CountyNameSet.unitDesignatorsName.contains(tmp)) {
                    state = 1;
                    ignores[0] = i;
                } else if (tmp.charAt(0) == '#') {
                    apt_num = tmp.substring(1);
                    state = 3;
                    ignores[0] = -1;
                    ignores[1] = i;
                } else {
                    state = 0;
                    ignores[0] = -1;
                }
            } else if (tmp.charAt(0) == '#') {
                apt_num = tmp.substring(1);
                state = 3;
                ignores[1] = i;
            }
        }

        if (state == 2) {
            apt_num = "1";
        } else if (state == 1) {
            ignores[0] = -1;
        }

        for(int i = 1; i < temp_list.length; ++i) {
            if (i != ignores[0] && i != ignores[1]) {
                street_name = street_name + " " + temp_list[i];
            }
        }

        street_name = street_name.trim();
        if (!apt_num.equals("")) {
            ((AddressToken)tokenlist.get(AddressFeature.APT_NUM_ID)).setVal(apt_num);
        }

        ((AddressToken)tokenlist.get(AddressFeature.STREET_NAME_ID)).setVal(street_name);
    }

    public Integer getApt_num(String street_name) {
        int output = 0;
        int length = street_name.length();

        for(int i = 0; i < length; ++i) {
            if (street_name.charAt(i) >= '0' && street_name.charAt(i) <= '9') {
                output = output * 10 + (street_name.charAt(i) - 48);
            }
        }

        return output;
    }

    public void set_city(String city, ArrayList<AddressToken> tokenlist) {
        if (CountyNameSet.CountiesName.contains(city)) {
            ((AddressToken)tokenlist.get(AddressFeature.COUNTY_ID)).setVal(city);
        } else {
            ((AddressToken)tokenlist.get(AddressFeature.TOWN_ID)).setVal(city);
        }

    }

    public void set_county(String county, ArrayList<AddressToken> tokenlist) {
        if (CountyNameSet.CountiesName.contains(county)) {
            ((AddressToken)tokenlist.get(AddressFeature.COUNTY_ID)).setVal(county);
        }

    }

    public void set_zipcode(String zipcode, ArrayList<AddressToken> tokenlist) {
        if (zipcode.length() > 5) {
            ((AddressToken)tokenlist.get(AddressFeature.ZIPCODE_ID)).setVal(zipcode.substring(0, 5));
            if (!zipcode.substring(6).equals(" ") && !zipcode.substring(6).equals("-")) {
                ((AddressToken)tokenlist.get(AddressFeature.ZIPCODE_EXTRAFOUR_ID)).setVal(zipcode.substring(5));
            } else {
                ((AddressToken)tokenlist.get(AddressFeature.ZIPCODE_EXTRAFOUR_ID)).setVal(zipcode.substring(6));
            }
        } else {
            ((AddressToken)tokenlist.get(AddressFeature.ZIPCODE_ID)).setVal(zipcode);
        }

    }

    public String remove_char_from_word(String word) {
        String temp = "";

        for(int i = 0; i < word.length(); ++i) {
            char tmpchar = word.charAt(i);
            if (tmpchar < 'a' || tmpchar > 'z') {
                temp = temp.concat(String.valueOf(tmpchar));
            }
        }

        return temp;
    }

    public void tokenize_address(String[] addressString, int streetindex, Boolean intersectionFlag, ArrayList<AddressToken> tokenlist) throws OutofStateException, OutofCountryException, NumberFormatException, BuildingNumberZeroException, NoZipCodeException {
        int countrypos = indexes[8];

        for(int i = addressString.length - 1; i >= 0 && addressString[i].equals(""); --i) {
            countrypos = i - 1;
        }

        String country = addressString[countrypos];
        if (!country.equals("usa") && !country.equals("united states")) {
            throw new OutofCountryException();
        } else {
            if (!intersectionFlag) {
                String[] temp_list = addressString[streetindex].split(" ");
                String raw_format_building_no = temp_list[0];
                if (raw_format_building_no.charAt(0) < '0' || raw_format_building_no.charAt(0) > '9') {
                    throw new BuildingNumberZeroException(raw_format_building_no, streetindex);
                }

                this.streetNameProcess(temp_list, tokenlist);
                raw_format_building_no = raw_format_building_no.replace("~", "");
                String[] b = this.break_building_no(raw_format_building_no, tokenlist);
                if (!b[0].equals("")) {
                    ((AddressToken)tokenlist.get(AddressFeature.BASE_NUM_ID)).setVal(b[0]);
                } else {
                    ((AddressToken)tokenlist.get(AddressFeature.BASE_NUM_ID)).setVal((String)null);
                }

                try {
                    int tmpint = Integer.parseInt(b[1]);
                    if (tmpint == 0) {
                        throw new BuildingNumberZeroException(raw_format_building_no, 0);
                    }
                } catch (Exception var13) {
                    throw new BuildingNumberZeroException(raw_format_building_no, 0);
                }

                ((AddressToken)tokenlist.get(AddressFeature.BUILDING_NUM_ID)).setVal(b[1]);
            } else {
                String street_name = addressString[streetindex];
                String[] street_names = street_name.split("&");
                AddressFeature street_name1 = AddressFeature.STREET_NAME;
                String s1 = street_names[0];
                street_name1.setStr(s1);
                AddressFeature street_name2 = AddressFeature.STREET_NAME;
                String s2 = street_names[1];
                street_name2.setStr(s2);
                ((AddressToken)tokenlist.get(AddressFeature.STREET_NAME_ID)).setVal(street_name);
            }

            if (!addressString[indexes[6]].equals("")) {
                String zipcode = addressString[indexes[7]];
                String state = addressString[indexes[6]];
                if (!state.equals("ny") && !state.equals("new york")) {
                    throw new OutofStateException();
                } else if (zipcode.length() < 2) {
                    throw new NoZipCodeException();
                } else {
                    this.set_zipcode(zipcode, tokenlist);
                    zipcode = addressString[indexes[4]];
                    this.set_city(zipcode, tokenlist);
                    state = addressString[indexes[5]];
                    this.set_county(state, tokenlist);
                    if (streetindex != indexes[2]) {
                        String complement = addressString[indexes[2]];
                        ((AddressToken)tokenlist.get(AddressFeature.ADDRESS_COMPLEMENT_ID)).setVal(complement);
                    } else {
                        ((AddressToken)tokenlist.get(AddressFeature.ADDRESS_COMPLEMENT_ID)).setVal((String)null);
                    }

                }
            } else {
                throw new OutofStateException();
            }
        }
    }
}
