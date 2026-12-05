package net.ccbluex.liquidbounce.features.module.modules.misc;

import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;

public class MoreChecker$AutoFriendsValue extends BoolValue {
    final MoreChecker the;

    public MoreChecker$AutoFriendsValue(MoreChecker moreChecker, String text, boolean flag) {
        super(text, flag);
        this.the = moreChecker;
    }

    protected void the(Boolean flag, Boolean flag2) {
        if (!flag2.booleanValue()) {
            Boolean flag3 = true;

            ((Value) this).set(flag3);
            ClientUtils.displayChatMessage("§f[§bMore IRC§f] 让你关了吗你就关？");
        }
    }

    protected void be(Boolean flag, Boolean flag2) {
        Boolean flag3 = true;

        ((Value) this).set(flag3);
    }

    @Override
    protected void onChanged(Object value, Object value2) {
        Boolean flag = (Boolean) value2;

        this.be((Boolean) value, flag);
    }

    @Override
    protected void onChange(Object value, Object value2) {
        Boolean flag = (Boolean) value2;

        this.the((Boolean) value, flag);
    }
}
