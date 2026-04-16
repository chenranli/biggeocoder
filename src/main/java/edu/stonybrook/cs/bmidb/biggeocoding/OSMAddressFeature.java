package edu.stonybrook.cs.bmidb.biggeocoding;

public enum OSMAddressFeature {
    NAME(false, "name", 0),
    BaseNumber(true, "addr_base_number", 1),
    BuildingNumber(true, "addr_building_number", 2),
    StreetName(false, "addr_street", 3),
    Zipcode(true, "addr_postcode1", 4),
    City(false, "addr_city", 5);

    private Integer val;
    private String str;
    private Integer id;
    private boolean isNumber;
    private boolean isSet;
    private String OSMMapName = null;

    private OSMAddressFeature(boolean isNumber) {
        this.isNumber = isNumber;
        this.isSet = false;
        this.str = null;
        this.val = null;
    }

    private OSMAddressFeature(boolean isNumber, Integer id) {
        this.isNumber = isNumber;
        this.isSet = false;
        this.setId(id);
        this.str = null;
        this.val = null;
    }

    private OSMAddressFeature(boolean isNumber, String name) {
        this.isNumber = isNumber;
        this.isSet = false;
        this.str = null;
        this.val = null;
        this.OSMMapName = name;
    }

    private OSMAddressFeature(boolean isNumber, String name, Integer id) {
        this.isNumber = isNumber;
        this.isSet = false;
        this.setId(id);
        this.str = null;
        this.val = null;
        this.OSMMapName = name;
    }

    public String getOSMMapName() {
        return this.OSMMapName == null ? this.name() : this.OSMMapName;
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
