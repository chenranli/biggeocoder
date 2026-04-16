//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.databasehandler;

import edu.stonybrook.cs.bmidb.biggeocoding.MyResponse;
import edu.stonybrook.cs.bmidb.biggeocoding.SourceType;
import edu.stonybrook.cs.bmidb.biggeocoding.addresshandler.MyAddressNew;
import edu.stonybrook.cs.bmidb.biggeocoding.mapshandler.SourceMap;

public interface DatabaseHandler {
    MyResponse resendQuery(MyAddressNew var1, SourceMap var2, int var3);

    String queryBuilder(MyAddressNew var1, SourceType var2);

    String queryReBuilder(MyAddressNew var1, SourceType var2, int var3);

    void setParameters(String var1);

    MyResponse sendQuery(MyAddressNew var1, SourceMap var2);

    MyResponse sendQuery(String var1, SourceMap var2, MyAddressNew var3);

    MyResponse sendQuery(String var1, SourceMap var2);
}
