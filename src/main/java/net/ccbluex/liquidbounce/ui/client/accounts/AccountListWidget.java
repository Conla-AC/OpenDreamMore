package net.ccbluex.liquidbounce.ui.client.accounts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiSlot;
import net.ccbluex.liquidbounce.features.account.AccountCredential;
import net.ccbluex.liquidbounce.file.configs.AccountsConfig;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;

class AccountListWidget extends WrappedGuiSlot {
    private List<AccountCredential> be;
    private int and;
    final AltAccountManagerScreen the;

    AccountListWidget(AltAccountManagerScreen person2, IGuiScreen iGuiScreen) {
        super(MinecraftInstance.mc, iGuiScreen.getWidth(), iGuiScreen.getHeight(), 40, iGuiScreen.getHeight() - 40, 30, true);
        this.the = person2;
        this.completeDeferredWrap();
        this.the((String) null);
    }

    private void the(String text) {
        if (text != null && !text.isEmpty()) {
            text = text.toLowerCase();

            this.be = new ArrayList();

            AccountsConfig have = LiquidBounce.it.have;

            for (AccountCredential accountCredential :
                    (List<AccountCredential>) have.getAccounts()) {
                if (!(accountCredential.be() != null
                        && accountCredential.be().toLowerCase().contains(text))) {
                    if (accountCredential.of() == null) {
                        continue;
                    }

                    if (!accountCredential.of().toLowerCase().contains(text)) {
                        continue;
                    }
                }

                this.be.add(accountCredential);
            }
        } else {
            this.be = LiquidBounce.it.have.getAccounts();
        }
    }

    @Override
    public boolean isSelected(int intValue) {
        return this.and == intValue;
    }

    int the() {
        if (this.and > this.be.size()) {
            this.and = -1;
        }

        return this.and;
    }

    public void the(int intValue) {
        this.and = intValue;
    }

    @Override
    public int getSize() {
        return this.be.size();
    }

    @Override
    public void elementClicked(int intValue, boolean flag, int intValue2, int intValue3) {
        this.and = intValue;

        if (flag) {
            while (true) {
                int intValue4 = AltAccountManagerScreen.the(this.the).the();
                int size = -1;

                size = (byte) -1;

                if (intValue4 == -1) {
                    break;
                }

                if ((flag ? 1 : 0) >= 0) {
                    intValue4 = AltAccountManagerScreen.the(this.the).the();

                    size = AltAccountManagerScreen.the(this.the).getSize();

                    if (intValue4 >= size) {
                        break;
                    }

                    if ((flag ? 1 : 0) >= 0) {
                        if (!AltAccountManagerScreen.be(this.the).getEnabled()) {
                            break;
                        }

                        AltAccountManagerScreen.be(this.the).setEnabled(false);

                        AltAccountManagerScreen.and(this.the).setEnabled(false);
                    }
                } else {
                    AltAccountManagerScreen.and(this.the).setEnabled(false);
                }

                while (true) {
                    new Thread(this::be, "AltManagerLogin").start();

                    return;
                }
            }

            AltAccountManagerScreen altAccountManagerScreen = this.the;
            altAccountManagerScreen.statusMessage = "§cSelect an account.";
        }
    }

    @Override
    public void drawSlot(
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            int intValue6) {
        int rgb;
        float f;
        float floatValue;
        String text;

        AccountCredential couple2;

        String text2;
        couple2 = this.be.get(intValue);
        if (couple2.of() != null) {
            text2 = couple2.of();
        } else {
            text2 = couple2.be();
        }
        AltAccountManagerScreen person2 = this.the;
        Color color = Color.WHITE;
        FontCatalog.and.drawCenteredString(text2, ((WrappedGuiScreen) person2).representedScreen.getWidth() / 2, intValue3 + 2, color.getRGB(), true);
        if (!couple2.the()) {
            if (couple2.of() == null) {
                text = "Premium";

            } else {
                text = couple2.be();
            }
        } else {
            text = "Cracked";
        }

        floatValue = ((WrappedGuiScreen) this.the).representedScreen.getWidth() / 2;
        f = intValue3 + 15;
        if (!couple2.the()) {
            if (couple2.of() == null) {
                rgb = Color.GREEN.getRGB();

            } else {
                rgb = Color.LIGHT_GRAY.getRGB();
            }
        } else {
            rgb = Color.GRAY.getRGB();
        }

        FontCatalog.and.drawCenteredString(text, floatValue, f, rgb, true);
    }

    @Override
    public void drawBackground() {}

    private void be() {
        AccountListWidget person$the4 = AltAccountManagerScreen.the(this.the);
        AccountCredential couple2 = this.be.get(person$the4.the());

        AltAccountManagerScreen person2 = this.the;
        person2.statusMessage = "§aLogging in...";

        String text = "§c" + AltAccountManagerScreen.the(couple2);
        AltAccountManagerScreen person3 = this.the;
        person3.statusMessage = text;

        AltAccountManagerScreen.be(this.the).setEnabled(true);

        AltAccountManagerScreen.and(this.the).setEnabled(true);
    }

    static List the(AccountListWidget person$the) {
        return person$the.be;
    }

    static void the(AccountListWidget person$the, String text) {
        person$the.the(text);
    }

    static int the(AccountListWidget person$the, int intValue) {
        person$the.and = intValue;
        return intValue;
    }
}
