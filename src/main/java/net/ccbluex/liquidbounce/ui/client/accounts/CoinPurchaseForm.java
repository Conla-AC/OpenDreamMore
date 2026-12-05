package net.ccbluex.liquidbounce.ui.client.accounts;

import java.awt.TrayIcon.MessageType;
import javax.swing.JOptionPane;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.auth.OfflineClientSession;
import net.ccbluex.liquidbounce.ui.client.account.AccountScreenBase;
import net.ccbluex.liquidbounce.ui.client.more.MoreStoreMenu;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.system.SystemTrayNotifier;

@EnableDisableMarker(the = "enable")
@ProtectionMarkerOf
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "strong")
public class CoinPurchaseForm extends AccountScreenBase {
    @Override
    public void and() {
        byte byteValue = 2;
        String text = (String) JOptionPane.showInputDialog(null, "请选择您的充值套餐:\n", "套餐选择", -1, null, new Object[] {"一天 1Coin", "一个月 5Coin", "一年 30Coin", "永久 50Coin"}, "一天");
        if (!text.equals("永久 50Coin")
                && JOptionPane.showConfirmDialog(null, "确定要购买非永久套餐外的其他套餐？购买失误不给予退款！", "提示", byteValue)
                        == 1) {
            this.and();
            return;
        }
        int intValue;
        byte byteValue2 = -1;
        intValue = text.hashCode();
        switch (intValue) {
            case -484013505:
                {
                    byte byteValue3 = (byte) (text.equals("永久 50Coin") ? 1 : 0);

                    if ((byteValue3 == 0)) {

                        SystemTrayNotifier.the("错误！", "未知错误", MessageType.ERROR, 3000L);

                    } else {

                        byteValue2 = 3;

                        switch (byteValue2 ^ 961527677) {
                            case 961527676:
                                {
                                    this.the("1month");
                                    break;
                                }
                            case 961527677:
                                {
                                    this.the("1day");
                                    break;
                                }
                            case 961527678:
                                {
                                    this.the("long");

                                    break;
                                }
                            case 961527679:
                                {
                                    this.the("1year");
                                    break;
                                }
                            default:
                                {
                                    SystemTrayNotifier.the("错误！", "未知错误", MessageType.ERROR, 3000L);

                                    break;
                                }
                        }
                    }
                    break;
                }
            default:
                {
                    switch (byteValue2 ^ 961527677) {
                        case 961527676:
                            {
                                this.the("1month");
                                break;
                            }
                        case 961527677:
                            {
                                this.the("1day");
                                break;
                            }
                        case 961527678:
                            {
                                this.the("long");

                                break;
                            }
                        case 961527679:
                            {
                                this.the("1year");
                                break;
                            }
                        default:
                            {
                                SystemTrayNotifier.the("错误！", "未知错误", MessageType.ERROR, 3000L);

                                break;
                            }
                    }
                    break;
                }
            case -1863868486:
                {
                    boolean flag3 = text.equals("一年 30Coin");
                    boolean flag4;
                    if (!(flag3)) {

                        SystemTrayNotifier.the("错误！", "未知错误", MessageType.ERROR, 3000L);

                    } else {

                        this.the("1year");
                    }
                    break;
                }
            case 1486012075:
                {
                    boolean flag5 = text.equals("一天 1Coin");
                    boolean flag6;
                    if (!(flag5)) {

                        SystemTrayNotifier.the("错误！", "未知错误", MessageType.ERROR, 3000L);

                    } else {

                        this.the("1day");
                    }
                    break;
                }
            case 52343268:
                {
                    boolean flag8 = text.equals("一个月 5Coin");
                    boolean flag9;
                    if (!(flag8)) {

                        SystemTrayNotifier.the("错误！", "未知错误", MessageType.ERROR, 3000L);

                    } else {

                        this.the("1month");
                    }
                    break;
                }
        }
        LiquidBounce.the(new MoreStoreMenu());
        return;
    }

    @Override
    public void the(int intValue, int intValue2) {
        ((AccountScreenBase) this).of();
        LiquidBounce.the(new MoreStoreMenu());
    }

    private void the(String text) {
        OfflineClientSession.showOfflineNotice();
        LiquidBounce.the((AccountScreenBase) null);
    }
}
