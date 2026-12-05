package net.ccbluex.liquidbounce.features.account;

import com.google.gson.annotations.SerializedName;

public class LicenseData {
    private String the;
    private boolean be;

    @SerializedName(value = "premium_name")
    private String and;

    @SerializedName(value = "expires")
    private String of;

    public String the() {
        return this.the;
    }

    public boolean be() {
        return this.be;
    }

    public String and() {
        return this.and;
    }

    public String of() {
        return this.of;
    }

    public String toString() {
        return String.format("LicenseData[%s:%s:%s:%s]", new Object[] {this.the, this.be, this.and, this.of});
    }

    public boolean equals(Object value) {
        LicenseData it2;
        if (!(value instanceof LicenseData)) {
            return false;
        }

        if (!(it2 = (LicenseData) value).of().equals(this.of())) return false;

        if (!it2.and().equals(this.and())) return false;

        if (it2.be() != this.be()) return false;

        return it2.the().equals(this.the());
    }
}
