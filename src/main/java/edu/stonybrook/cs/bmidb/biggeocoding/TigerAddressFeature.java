package edu.stonybrook.cs.bmidb.biggeocoding;

public enum TigerAddressFeature {
    STATE(false, "State", 0),
    COUNTY(false, "County", 1),
    LHN_BASE(true, 2),
    LFROMHN(true, 3),
    LTOHN(true, 4),
    RHN_BASE(true, 5),
    RFROMHN(true, 6),
    RTOHN(true, 7),
    ZIPL(true, 8),
    ZIPR(true, 9),
    FULL_NAME(false, "FULLNAME", 10);

    private Integer val;
    private String str;
    private Integer id;
    private boolean isNumber;
    private boolean isSet;
    private String tigerMapName = null;

    private TigerAddressFeature(boolean isNumber) {
        this.isNumber = isNumber;
        this.isSet = false;
        this.str = null;
        this.val = null;
    }

    private TigerAddressFeature(boolean isNumber, Integer id) {
        this.isNumber = isNumber;
        this.isSet = false;
        this.setId(id);
        this.str = null;
        this.val = null;
    }

    private TigerAddressFeature(boolean isNumber, String name) {
        this.isNumber = isNumber;
        this.isSet = false;
        this.str = null;
        this.val = null;
        this.tigerMapName = name;
    }

    private TigerAddressFeature(boolean isNumber, String name, Integer id) {
        this.isNumber = isNumber;
        this.isSet = false;
        this.setId(id);
        this.str = null;
        this.val = null;
        this.tigerMapName = name;
    }

    public String getTigerMapName() {
        return this.tigerMapName == null ? this.name() : this.tigerMapName;
    }

    public String toString() {
        return this.isNumber ? "" + this.val : this.str;
    }

    public Integer getVal() {
        return this.val;
    }

    public boolean isNumber() {
        return this.isNumber;
    }

    public String getStr() {
        return this.str;
    }

    public void setVal(Integer val) {
        this.val = val;
        this.isSet = true;
    }

    public boolean isSet() {
        return this.isSet;
    }

    public void setStr(String str) {
        if (this.isNumber) {
            if (str == null) {
                this.setVal((Integer)null);
            } else {
                this.setVal(Integer.parseInt(str));
            }
        } else {
            this.str = str;
            this.isSet = true;
        }

    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}