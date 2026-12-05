package net.ccbluex.liquidbounce.ui.client.more;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.auth.OfflineClientSession;
import net.ccbluex.liquidbounce.ui.client.account.AccountScreenBase;
import net.ccbluex.liquidbounce.ui.client.account.AccountTextField;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.MoreButton;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.TextButton;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;

@EnableDisableMarker(the = "enable")
@ProtectionMarkerOf
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "strong")
public class RedeemCodeForm extends AccountScreenBase {
    private final AccountTextField the;
    private final AccountTextField be;
    private final MoreButton and;
    private final TextButton of;

    public RedeemCodeForm() {
        this.the =
                new AccountTextField(
                        "卡密",
                        AccountScreenBase.the() / 2 - 150,
                        AccountScreenBase.be() / 2 - 50,
                        300,
                        20,
                        40);
        this.be =
                new AccountTextField(
                        "验证码",
                        AccountScreenBase.the() / 2 - 150,
                        AccountScreenBase.be() / 2 - 20,
                        190,
                        20,
                        4);
        this.and =
                new MoreButton(
                        AccountScreenBase.the() / 2 + 160, AccountScreenBase.be() / 2 - 20, 20, 20);
        this.of =
                new TextButton(
                        "完成",
                        AccountScreenBase.the() / 2 - 50,
                        AccountScreenBase.be() / 2 + 10,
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
        OfflineClientSession.showOfflineNotice();
        LiquidBounce.the((AccountScreenBase) null);
    }

    @Override
    public void the(int intValue, int intValue2, int intValue3) {
        this.the.the(intValue, intValue2);

        this.of.be(intValue, intValue2);

        ((TextButton) this.and).be(intValue, intValue2);

        this.be.the(intValue, intValue2);
    }

    @Override
    public void the(char c, int intValue) {
        this.the.the(c, intValue);

        this.be.the(c, intValue);
        if (intValue == 1) {
            LiquidBounce.the(new MoreStoreMenu());
        }
        if (intValue == 28) {
            this.a();
        }
    }

    private void a() {
        OfflineClientSession.showOfflineNotice();
        LiquidBounce.the((AccountScreenBase) null);
    }

    /** Retained private callback ABI; this client service is deliberately retired. */
    private void lambda$the$0() {
        OfflineClientSession.showOfflineNotice();
    }
}
