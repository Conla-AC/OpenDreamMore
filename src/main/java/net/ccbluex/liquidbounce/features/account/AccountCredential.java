package net.ccbluex.liquidbounce.features.account;

public final class AccountCredential {
    private final String the;
    private String be;
    private String and;

    public AccountCredential(String text) {
        this.the = text;
    }

    public AccountCredential(String text, String text2) {
        this.the = text;
        this.be = text2;
    }

    public AccountCredential(String text, String text2, String text3) {
        this.the = text;
        this.be = text2;
        this.and = text3;
    }

    public boolean the() {
        if (this.be == null) return true;

        return this.be.isEmpty();
    }

    public String be() {
        return this.the;
    }

    public String and() {
        return this.be;
    }

    public String of() {
        return this.and;
    }

    public void the(String text) {
        this.and = text;
    }
}
