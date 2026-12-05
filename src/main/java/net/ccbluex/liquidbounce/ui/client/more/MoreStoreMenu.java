package net.ccbluex.liquidbounce.ui.client.more;

import java.awt.Color;
import java.awt.TrayIcon;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.auth.OfflineClientSession;
import net.ccbluex.liquidbounce.features.auth.RemoteCredentialValidator;
import net.ccbluex.liquidbounce.ui.client.account.AccountScreenBase;
import net.ccbluex.liquidbounce.ui.client.accounts.CoinPurchaseForm;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.MoreButton;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.TextButton;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.system.SystemTrayNotifier;

@EnableDisableMarker(the = "enable")
@ProtectionMarkerOf
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "strong")
public class MoreStoreMenu extends AccountScreenBase {
    private final TextButton the;
    private final TextButton be;
    private final TextButton and;
    private final MoreButton of;
    private long a;
    private String in;
    private long to;
    private boolean have;
    private long it;

    public MoreStoreMenu() {
        this.the = new TextButton("卡密充值", AccountScreenBase.the() / 2 - 150, AccountScreenBase.be() / 2 - 30, 300, 20);
        this.be = new TextButton("套餐选择", AccountScreenBase.the() / 2 - 150, AccountScreenBase.be() / 2, 300, 20);
        this.and = new TextButton("我几把不要充钱", AccountScreenBase.the() / 2 - 150, AccountScreenBase.be() / 2 + 30, 300, 20);
        this.of = new MoreButton(0, 0, 20, 20);
        this.a = 0L;
        this.in = "没有套餐";
        this.to = 0L;
        this.have = true;
        this.it = 0L;
    }

    @Override
    public void and() {
        this.have = true;

        this.it = System.currentTimeMillis() + 1000L;
    }

    private int the(
            float floatValue, float floatValue2, int intValue, int intValue2, int intValue3) {
        if (LiquidBounce.getAccountCredentials() == null) {
            throw new NullPointerException("Error");
        }

        float floatValue3;
        IFontRenderer recoveredField_a259f1e4e610;
        String text;
        float floatValue4;
        int intValue4;

        String text2 = "User:" + LiquidBounce.getAccountCredentials().the + " Coin:" + this.a + " Expiration time" + this.in;
        float floatValue5 = floatValue - FontCatalog.recoveredField_a259f1e4e610.getStringWidth(text2) / 2.0F;
        FontCatalog.recoveredField_a259f1e4e610.drawString("User:", floatValue5, floatValue2, intValue);
        recoveredField_a259f1e4e610 = FontCatalog.recoveredField_a259f1e4e610;
        recoveredField_a259f1e4e610.drawString(
                LiquidBounce.getAccountCredentials().the,
                floatValue5 + FontCatalog.recoveredField_a259f1e4e610.getStringWidth("User:"),
                floatValue2,
                intValue2);
        floatValue3 = floatValue5 + FontCatalog.recoveredField_a259f1e4e610.getStringWidth("User:" + LiquidBounce.getAccountCredentials().the);
        FontCatalog.recoveredField_a259f1e4e610.drawString(" Coin:", floatValue3, floatValue2, intValue);
        recoveredField_a259f1e4e610 = FontCatalog.recoveredField_a259f1e4e610;
        text = String.valueOf(this.a);
        floatValue4 = floatValue3 + FontCatalog.recoveredField_a259f1e4e610.getStringWidth(" Coin:");
        long longValue;
        intValue4 = (longValue = this.a - 0L) == 0L ? 0 : (longValue < 0L ? -1 : 1);
        if (this.a != 0L && intValue4 != 0) {
            intValue4 = intValue2;
        } else {
            intValue4 = intValue3;
        }

        recoveredField_a259f1e4e610.drawString(text, floatValue4, floatValue2, intValue4);
        IFontRenderer recoveredField_a259f1e4e6102 = FontCatalog.recoveredField_a259f1e4e610;

        StringBuilder textBuilder = new StringBuilder().append(" Coin:");
        long longValue2 = this.a;

        floatValue3 += recoveredField_a259f1e4e6102.getStringWidth(textBuilder.append(longValue2).toString());
        FontCatalog.recoveredField_a259f1e4e610.drawString(" Expiration time:", floatValue3, floatValue2, intValue);
        recoveredField_a259f1e4e610 = FontCatalog.recoveredField_a259f1e4e610;
        text = this.in;
        floatValue4 = floatValue3 + FontCatalog.recoveredField_a259f1e4e610.getStringWidth(" Expiration time:");

        recoveredField_a259f1e4e610.drawString(text, floatValue4, floatValue2 + (!this.in.contains("套餐") ? 0 : 3), !this.in.contains("没有套餐") ? intValue2 : intValue3);

        return (int) floatValue3 + FontCatalog.recoveredField_a259f1e4e610.getStringWidth(" Expiration time:" + this.in) + 10;
    }

    @Override
    public void the(int intValue, int intValue2) {
        if (System.currentTimeMillis() > this.it && this.have) {
            this.in();

            this.have = false;
        }
        ((AccountScreenBase) this).of();
        int intValue3 = AccountScreenBase.be() / 2 - 30;
        int intValue4 = AccountScreenBase.the() / 2 - 150;
        this.the.and(intValue4, intValue3);
        int intValue5 = AccountScreenBase.be() / 2;
        int intValue6 = AccountScreenBase.the() / 2 - 150;
        this.be.and(intValue6, intValue5);
        int intValue7 = AccountScreenBase.be() / 2 + 30;
        int intValue8 = AccountScreenBase.the() / 2 - 150;
        this.and.and(intValue8, intValue7);
        Color color = new Color(255, 255, 255);
        Color color2 = new Color(85, 253, 0);
        Color color3 = new Color(255, 0, 0);
        int intValue9 = this.the((float) AccountScreenBase.the() / 2.0f, 20.0F, color.getRGB(), color2.getRGB(), color3.getRGB()) + 10;
        ((TextButton) this.of).and(intValue9, 20);
        this.the.the(intValue, intValue2);
        this.be.the(intValue, intValue2);
        if (!(this.to != -1L && this.to * 1000L < System.currentTimeMillis())) {
            this.and.the(intValue, intValue2);
        }

        ((TextButton) this.of).the(intValue, intValue2);

        if (this.the.the()) {
            LiquidBounce.the(new RedeemCodeForm());
        }

        if (this.be.the()) {
            LiquidBounce.the(new CoinPurchaseForm());
        }

        if (!(!this.and.the() || this.to != -1L && this.to * 1000L < System.currentTimeMillis())) {
            if (LiquidBounce.getAccountCredentials() == null) {
                throw new NullPointerException("Error");
            }

            SystemTrayNotifier.the("欢迎用户 " + LiquidBounce.getAccountCredentials().the + "！", "Welcome", TrayIcon.MessageType.INFO, 2500L);
            RemoteCredentialValidator.checkAccountEntitlement(true);
            LiquidBounce.the((AccountScreenBase) null);
        }

        if (!((TextButton) this.of).the()) {
            return;
        }
        this.in();
    }

    @Override
    public void the(int intValue, int intValue2, int intValue3) {
        this.the.be(intValue, intValue2);

        this.be.be(intValue, intValue2);

        if (!(this.to != -1L && this.to * 1000L < System.currentTimeMillis())) {
            this.and.be(intValue, intValue2);
        }

        ((TextButton) this.of).be(intValue, intValue2);
    }

    private void in() {
        this.a = MoreStoreMenu.the("Coin");
        long longValue = MoreStoreMenu.the("Timer");
        Date date = new Date(longValue * 1000L);
        if (longValue * 1000L < System.currentTimeMillis()) {
            if (longValue == -1L) {
                this.in = "永久套餐";
            } else {
                this.in = "没有套餐";
            }
        } else {
            this.in = ((DateFormat) new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(date);
        }

        this.to = longValue;
    }

    public static long the(String text) {
        return "Timer".equals(text) ? -1L : 0L;
    }

    public static boolean a() {
        return OfflineClientSession.isReady();
    }
}
