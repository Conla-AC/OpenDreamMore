package net.ccbluex.liquidbounce.features.module.modules.hyt;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "HytNoLagBack", description = "修复版", category = ModuleCategory.HYT)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HytNoLagBack extends Module {
    private final ListValue modeValue;
    private int be;
    private int and;
    private int of;

    @Override
    public void onEnable() {
        this.be = 0;
    }

    @EventTarget
    public final void onUpdate() {
        int intValue;

        KillAura killAura;

        String mode = (String) ((Value) this.modeValue).get();
        int intValue2;
        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            default:
                {
                    return;
                }
            case "anticheat":
                {
                    if (this.be > 1000) {
                        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                        if (player == null) {
                            Intrinsics.throwNpe();
                        }
                        if (player.isOnLadder()
                                && MinecraftInstance.mc.getGameSettings().getKeyBindJump().getPressed()) {
                            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                            if (player2 == null) {
                                Intrinsics.throwNpe();
                            }
                            player2.setMotionY(0.11D);
                        }
                    }
                    if (this.be > 2000) {
                        this.be = 0;
                        return;
                    }
                    intValue2 = this.be;
                    this.be = intValue2 + 1;
                    return;
                }
            case "aac5":
                {
                    break;
                }
        }

        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<KillAura> type = KillAura.class;
        Module module2 = he2.getModuleManager().requireModule(type);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
        }
        killAura = (KillAura) module2;
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        if (!player3.getOnGround()) {
            this.of = 0;

            if (this.and == 0) {
                KillAura killAura2 = killAura;
                Boolean flag = false;

                ((Value) killAura2.getKeepSprintValue()).set(flag);

                intValue = this.and;

                this.and = intValue + 1;
            }
        } else {

            int intValue3 = this.of;
            if (intValue3 == 0) {

                KillAura killAura3 = killAura;
                Boolean flag2 = true;
                ((Value) killAura3.getKeepSprintValue()).set(flag2);
                intValue = this.of;
                this.of = intValue + 1;
            }
        }

        if (this.be > 250) {
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }
            if (player4.isOnLadder()
                    && MinecraftInstance.mc.getGameSettings().getKeyBindJump().getPressed()) {
                IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                if (player5 == null) {
                    Intrinsics.throwNpe();
                }
                player5.setMotionY(0.11D);
            }
        }

        if (this.be > 500) {
            this.be = 0;
            return;
        }

        intValue = this.be;

        this.be = intValue + 1;
    }

    @Override
    @NotNull
    public String getTag() {
        return ((String) ((Value) this.modeValue).get()).toString();
    }

    public HytNoLagBack() {
        this.modeValue = new ListValue("Mode", new String[] {"AntiCheat", "AAC5"}, "AAC5");
    }
}
