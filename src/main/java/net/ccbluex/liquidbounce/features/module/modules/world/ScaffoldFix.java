package net.ccbluex.liquidbounce.features.module.modules.world;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "HytScaffoldFix", description = "KillFix", category = ModuleCategory.HYT)
public final class ScaffoldFix extends Module {
    @NotNull private final ListValue modeValue;
    private int a;

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    public final int getA() {
        return this.a;
    }

    public final void setA(int intValue) {
        this.a = intValue;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");

        Module killAuraModule = LiquidBounce.INSTANCE.getModuleManager().getModule(KillAura.class);
        if (killAuraModule == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
        }

        KillAura killAuraModule2 = (KillAura) killAuraModule;

        String mode = (String) this.modeValue.get();

        if (mode == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text = mode.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        mode = text;
        int intValue = mode.hashCode();

        switch (intValue) {
            case 3387192:
                boolean flag = mode.equals("none");
                byte byteValue = 0;
                if (flag) {

                    ClientUtils.displayChatMessage("idan chou sha bi");
                }
                break;
            case 70645:
                boolean flag2 = mode.equals("Fix");
                byte byteValue2 = 0;
                if (flag2) {

                    if (this.a == 40) {
                        ClientUtils.displayChatMessage("ScaffoldFix");
                        ClientUtils.displayChatMessage("idan fuck you");
                        byte byteValue3 = 0;
                        this.a = byteValue3;
                    }

                    IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                    if (player == null) {
                        Intrinsics.throwNpe();
                    }

                    if (player.getOnGround()) {
                        killAuraModule2.setState(false);
                        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        player2.jump();
                    } else {
                        killAuraModule2.setState(true);
                    }
                }
        }
    }

    public ScaffoldFix() {
        this.modeValue = new ListValue("Mode", new String[] {"Fix", "none"}, "Fix");
        this.a = 1;
    }
}
