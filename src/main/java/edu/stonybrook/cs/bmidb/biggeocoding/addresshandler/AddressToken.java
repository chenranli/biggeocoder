package edu.stonybrook.cs.bmidb.biggeocoding.addresshandler;

public abstract class AddressToken {
    protected boolean isNumerical;
    private String name;
    protected String val;

    public AddressToken() {
    }

    public AddressToken(String value, boolean isNum) {
        this.val = value;
        this.isNumerical = isNum;
    }

    public void setVal(String val) {
        this.val = val;
    }

    public String getVal() {
        return this.val;
    }

    public String toString() {
        return this.val;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract Class<?>[] getAddressTokensClasses();
}
