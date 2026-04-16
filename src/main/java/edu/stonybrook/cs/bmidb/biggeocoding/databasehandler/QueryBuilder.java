//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;

public interface QueryBuilder {
    String buildingNumberQuery(String var1, String var2);

    String exactMatchStringQuery(String var1);

    String zipcodeQuery(String var1);

    String partialQuery(MyAddressNew var1, int var2);

    String totalQuery(MyAddressNew var1);

    default String zipcodeRemoveStartingZeros(String zipcode) {
        int index = 0;

        for(int i = 0; i < zipcode.length() && zipcode.charAt(i) - 48 == 0; ++i) {
            ++index;
        }

        return zipcode.substring(index, zipcode.length());
    }

    String totalQuery2(MyAddressNew var1);

    default int getSearchRange() {
        return 30;
    }
}
