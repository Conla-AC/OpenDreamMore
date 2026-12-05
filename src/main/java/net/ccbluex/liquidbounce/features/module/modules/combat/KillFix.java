package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "HytKillFix", description = "KillFix", category = ModuleCategory.HYT)
public final class KillFix extends Module {
    private final IntegerValue hurttimeValue;
    private final IntegerValue hurttime2Value;
    private final FloatValue airRangeValue;
    private final FloatValue groundRangeValue;
    private final BoolValue debugValue;
    private int ticks;

    public final int getTicks() {
        return this.ticks;
    }

    public final void setTicks(int intValue) {
        this.ticks = intValue;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        KillAura killAura;
        KillAura killAura2;
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.isAirBorne()) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<KillAura> type = KillAura.class;

            Module module2 = he2.getModuleManager().getModule(type);
            if (module2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
            }
            killAura2 = (KillAura) module2;
            KillAura killAura3 = killAura2;

            Object airRange = ((Value) this.airRangeValue).get();

            ((Value) killAura3.getRangeValue()).set(airRange);

            if (((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                ClientUtils.displayChatMessage("Kafix -> set ka range " + String.valueOf(((Number)((Value) this.airRangeValue).getValue()).floatValue()));
            }
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        if (player2.getOnGround()) {
            LiquidBounce he3 = LiquidBounce.INSTANCE;
            Class<KillAura> type2 = KillAura.class;

            Module module3 = he3.getModuleManager().getModule(type2);
            if (module3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
            }
            killAura2 = (KillAura) module3;
            KillAura killAura4 = killAura2;

            Object groundRange = ((Value) this.groundRangeValue).get();

            ((Value) killAura4.getRangeValue()).set(groundRange);

            if (((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                ClientUtils.displayChatMessage("Kafix -> set ka range " + String.valueOf(((Number)((Value) this.groundRangeValue).getValue()).floatValue()));
            }
        }
        this.ticks = this.ticks + 1;
        if (this.ticks == 1) {
            LiquidBounce he4 = LiquidBounce.INSTANCE;
            Class<KillAura> type3 = KillAura.class;

            Module module4 = he4.getModuleManager().getModule(type3);
            if (module4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
            }

            KillAura killAura6 = (KillAura) module4;

            Object hurttime = ((Value) this.hurttimeValue).get();

            ((Value) killAura6.getHurtTimeValue()).set(hurttime);

            if (((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                ClientUtils.displayChatMessage("Kafix -> set ka hurttime " + String.valueOf(((Number)((Value) this.hurttimeValue).getValue()).intValue()));
            }
        }
        if (this.ticks == 2) {
            LiquidBounce he5 = LiquidBounce.INSTANCE;
            Class<KillAura> type4 = KillAura.class;
            Module module5 = he5.getModuleManager().getModule(type4);
            if (module5 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
            }
            KillAura killAura7 = killAura = (KillAura) module5;
            Object hurttime2 = ((Value) this.hurttime2Value).get();
            ((Value) killAura7.getHurtTimeValue()).set(hurttime2);
            if (((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                ClientUtils.displayChatMessage("Kafix -> set ka hurttime " + String.valueOf(((Number)((Value) this.hurttime2Value).getValue()).intValue()));
            }
        }

        if (this.ticks == 3) {
            this.ticks = 0;
        }
    }

    public KillFix() {
        this.hurttimeValue = new IntegerValue("hurttime", 9, 1, 10);
        this.hurttime2Value = new IntegerValue("hurttime2", 10, 1, 10);
        this.airRangeValue = new FloatValue("AirRange", 3.0F, 0.0f, 5.0F);
        this.groundRangeValue = new FloatValue("GroundRange", 3.5F, 0.0f, 5.0F);
        this.debugValue = new BoolValue("Debug", true);
    }
}
