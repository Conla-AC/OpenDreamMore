package net.ccbluex.liquidbounce.features.account;

public class AccountData {
    private String the;
    private String be;
    private String and;
    private boolean of;
    private AccountInfo a;

    public String the() {
        return this.the;
    }

    public String be() {
        return this.be;
    }

    public String and() {
        return this.and;
    }

    public boolean of() {
        return this.of;
    }

    public AccountInfo a() {
        return this.a;
    }

    public String toString() {
        return String.format("AccountData[%s:%s:%s:%s]", new Object[] {this.the, this.and, this.be, this.of});
    }

    public boolean equals(Object value) {
        AccountData have2;
        if (!(value instanceof AccountData)) {
            return false;
        }

        if (!(have2 = (AccountData) value).and().equals(this.and)) return false;

        return have2.the().equals(this.the);
    }
}
