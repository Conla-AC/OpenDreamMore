package net.ccbluex.liquidbounce.features.account;

import com.google.gson.annotations.SerializedName;

public class AccountInfo {
    @SerializedName(value = "hypixel.lvl")
    private int the;

    @SerializedName(value = "hypixel.rank")
    private String be;

    @SerializedName(value = "mineplex.lvl")
    private int and;

    @SerializedName(value = "mineplex.rank")
    private String of;

    @SerializedName(value = "labymod.cape")
    private boolean a;

    @SerializedName(value = "5zig.cape")
    private boolean in;

    public int the() {
        return this.the;
    }

    public String be() {
        return this.be;
    }

    public int and() {
        return this.and;
    }

    public String of() {
        return this.of;
    }

    public boolean a() {
        return this.a;
    }

    public boolean in() {
        return this.in;
    }

    public String toString() {
        return String.format("AccountInfo[%s:%s:%s:%s:%s:%s]", new Object[] {this.the, this.be, this.and, this.of, this.a, this.in});
    }
}
