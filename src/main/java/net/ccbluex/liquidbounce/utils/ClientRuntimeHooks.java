package net.ccbluex.liquidbounce.utils;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.account.AccountCredentials;
import net.ccbluex.liquidbounce.features.auth.OfflineClientSession;
import net.ccbluex.liquidbounce.ui.client.account.AccountScreenBase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClientRuntimeHooks {
    public static final ClientRuntimeHooks the;

    @JvmStatic
    public static final void the() {
        LiquidBounce.INSTANCE.startClient();
    }

    @JvmStatic
    public static final void the(
            @NotNull GuiScreen guiScreen, int intValue, int intValue2, int intValue3) {
        Intrinsics.checkParameterIsNotNull(guiScreen, "");
        guiScreen.field_146287_f = intValue3;
        guiScreen.field_146288_g = Minecraft.func_71386_F();
        if (LiquidBounce.we() == null) return;
        AccountScreenBase create2 = LiquidBounce.we();
        if (create2 == null) {
            Intrinsics.throwNpe();
        }

        create2.the(intValue, intValue2, guiScreen.field_146287_f);
    }

    @JvmStatic
    public static final void be(
            @NotNull GuiScreen guiScreen, int intValue, int intValue2, int intValue3) {
        Intrinsics.checkParameterIsNotNull(guiScreen, "");
        guiScreen.field_146287_f = -1;
        if (LiquidBounce.we() != null) {
            AccountScreenBase create2 = LiquidBounce.we();
            if (create2 == null) {
                Intrinsics.throwNpe();
            }

            create2.be(intValue, intValue2, intValue3);
        }
    }

    @JvmStatic
    public static final boolean the(int intValue) {
        return intValue == 0;
    }

    public final void be() {
        LiquidBounce.INSTANCE.getCombatManager().setInCombat(false);
        LiquidBounce.INSTANCE.getCombatManager().setTarget(null);
        if (LiquidBounce.INSTANCE.getCombatManager().of().the(1000000L)) {
            LiquidBounce.INSTANCE.getCombatManager().of().the();
        }
    }

    @JvmStatic
    public static final boolean the(@Nullable AccountCredentials others2) {
        return OfflineClientSession.isReady();
    }

    private ClientRuntimeHooks() {}

    static {
        ClientRuntimeHooks you2;
        the = you2 = new ClientRuntimeHooks();
    }
}
