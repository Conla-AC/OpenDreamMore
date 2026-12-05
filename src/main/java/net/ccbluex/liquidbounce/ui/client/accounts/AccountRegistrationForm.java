package net.ccbluex.liquidbounce.ui.client.accounts;

import java.awt.Color;
import java.io.File;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.auth.OfflineClientSession;
import net.ccbluex.liquidbounce.ui.client.account.AccountScreenBase;
import net.ccbluex.liquidbounce.ui.client.account.AccountTextField;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.MoreButton;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.TextButton;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.util.ResourceLocation;

@EnableDisableMarker(the = "enable")
@ProtectionMarkerOf
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "strong")
public class AccountRegistrationForm extends CoinPurchaseForm {
    private final AccountTextField the;
    private final AccountTextField be;
    private final AccountTextField and;
    private final MoreButton of;
    private final TextButton a;
    private final TextButton in;

    public AccountRegistrationForm() {
        this.the =
                new AccountTextField(
                        "账号名称",
                        AccountScreenBase.the() / 2 - 150,
                        AccountScreenBase.be() / 2 - 80,
                        300,
                        20,
                        40);
        this.be =
                new AccountTextField(
                        "密码",
                        AccountScreenBase.the() / 2 - 150,
                        AccountScreenBase.be() / 2 - 50,
                        300,
                        20,
                        40,
                        true);
        this.and =
                new AccountTextField(
                        "验证码",
                        AccountScreenBase.the() / 2 - 150,
                        AccountScreenBase.be() / 2 - 20,
                        190,
                        20,
                        4);
        this.of =
                new MoreButton(
                        AccountScreenBase.the() / 2 + 160, AccountScreenBase.be() / 2 - 20, 20, 20);
        this.a =
                new TextButton(
                        "完成",
                        AccountScreenBase.the() / 2 - 100,
                        AccountScreenBase.be() / 2 + 10,
                        200,
                        20);
        this.in =
                new TextButton(
                        "登录账号",
                        AccountScreenBase.the() / 2 + 50,
                        AccountScreenBase.be() / 2 + 40,
                        100,
                        20);
    }

    @Override
    public void and() {
        OfflineClientSession.showOfflineNotice();
        LiquidBounce.the((AccountScreenBase) null);
    }

    @Override
    public void the(int intValue, int intValue2) {
        ((AccountScreenBase) this).of();
        Color color = new Color(0, 194, 255);
        FontCatalog.to.drawCenteredString(
                "Register", (float) AccountScreenBase.the() / 2.0f, 10.0F, color.getRGB());

        int intValue3 = AccountScreenBase.be() / 2 - 80;
        int intValue4 = AccountScreenBase.the() / 2 - 150;

        this.the.be(intValue4, intValue3);

        int intValue5 = AccountScreenBase.be() / 2 - 50;
        int intValue6 = AccountScreenBase.the() / 2 - 150;

        this.be.be(intValue6, intValue5);

        int intValue7 = AccountScreenBase.be() / 2 - 20;
        int intValue8 = AccountScreenBase.the() / 2 - 150;

        this.and.be(intValue8, intValue7);

        int intValue9 = AccountScreenBase.be() / 2 + 10;
        int intValue10 = AccountScreenBase.the() / 2 - 100;

        this.a.and(intValue10, intValue9);

        int intValue11 = AccountScreenBase.be() / 2 + 40;
        int intValue12 = AccountScreenBase.the() / 2 + 50;

        this.in.and(intValue12, intValue11);

        int intValue13 = AccountScreenBase.be() / 2 - 20;
        int intValue14 = AccountScreenBase.the() / 2 + 160;

        ((TextButton) this.of).and(intValue14, intValue13);

        this.the.the();

        this.be.the();

        this.and.the();

        this.a.the(intValue, intValue2);

        this.in.the(intValue, intValue2);

        ((TextButton) this.of).the(intValue, intValue2);
        RenderUtilities.the(
                AccountScreenBase.the() / 2 + 50,
                AccountScreenBase.be() / 2 - 25,
                100,
                30,
                new ResourceLocation("More", "code/register.png"),
                new File(LiquidBounce.tempFile, "register.png"));

        if (this.a.the()) {
            this.a();
        }

        if (((TextButton) this.of).the()) {
            this.in();
        }

        if (!this.in.the()) {
            return;
        }
        LiquidBounce.the(new CaptchaLoginForm());
        this.in();
    }

    @Override
    public void be(int intValue, int intValue2, int intValue3) {
        this.be.the(intValue, intValue2, intValue3);
    }

    @Override
    public void the(char c, int intValue) {
        this.the.the(c, intValue);

        this.be.the(c, intValue);

        this.and.the(c, intValue);
        if (intValue == 28) {
            this.a();
        }
    }

    @Override
    public void the(int intValue, int intValue2, int intValue3) {
        this.the.the(intValue, intValue2);

        this.be.the(intValue, intValue2);

        this.and.the(intValue, intValue2);

        this.a.be(intValue, intValue2);

        this.in.be(intValue, intValue2);

        ((TextButton) this.of).be(intValue, intValue2);
    }

    private void a() {
        OfflineClientSession.showOfflineNotice();
        LiquidBounce.the((AccountScreenBase) null);
    }

    private void in() {
        OfflineClientSession.showOfflineNotice();
        LiquidBounce.the((AccountScreenBase) null);
    }

    /** Retained private callback ABI; this client service is deliberately retired. */
    private void lambda$in$0() {
        OfflineClientSession.showOfflineNotice();
    }
}
