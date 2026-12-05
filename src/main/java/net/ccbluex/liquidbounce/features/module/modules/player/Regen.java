package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Regen",
        description = "Regenerates your health much faster.",
        category = ModuleCategory.PLAYER)
public final class Regen extends Module {
    private final ListValue modeValue;
    private final IntegerValue healthValue;
    private final IntegerValue foodValue;
    private final IntegerValue speedValue;
    private final BoolValue noAirValue;
    private final BoolValue potionEffectValue;
    private boolean resetTimer;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IEntityPlayerSP player;

        Intrinsics.checkParameterIsNotNull(updateEvent, "");

        if (this.resetTimer) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        }

        this.resetTimer = false;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            return;
        }
        player = player2;

        if (((Boolean) ((Value) this.noAirValue).get()).booleanValue() && !player.getOnGround()) {
            return;
        }
        if (player.getCapabilities().isCreativeMode()) {
            return;
        }

        Number number = (Number) ((Value) this.foodValue).get();
        if (player.getFoodStats().getFoodLevel() <= number.intValue()) {
            return;
        }
        if (!player.isEntityAlive()) {
            return;
        }

        Number number2 = (Number) ((Value) this.healthValue).get();
        if (!(player.getHealth() < number2.floatValue())) {
            return;
        }

        if (((Boolean) ((Value) this.potionEffectValue).get()).booleanValue()
                && !player.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.REGENERATION))) {
            return;
        }

        String mode = (String) ((Value) this.modeValue).get();
        int intValue;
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
            case "spartan":
                {
                    break;
                }
            case "vanilla":
                {
                    intValue = ((Number) ((Value) this.speedValue).get()).intValue();

                    int intValue2;
                    intValue2 = 0;
                    int intValue3 = intValue;
                    while (intValue2 < intValue3) {
                        int intValue4 = intValue2++;

                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(player.getOnGround()));
                    }
                    return;
                }
        }
        if (MovementUtils.of()) {
            return;
        }
        if (!player.getOnGround()) {
            return;
        }
        intValue = 9;

        int intValue5;
        intValue5 = 0;
        int intValue6 = intValue;
        while (true) {
            if (intValue5 >= intValue6) {
                MinecraftInstance.mc.getTimer().setTimerSpeed(0.45F);

                this.resetTimer = true;
                return;
            }

            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(player.getOnGround()));
            intValue5++;
        }
    }

    public Regen() {
        this.modeValue = new ListValue("Mode", new String[] {"Vanilla", "Spartan"}, "Vanilla");
        this.healthValue = new IntegerValue("Health", 18, 0, 20);
        this.foodValue = new IntegerValue("Food", 18, 0, 20);
        this.speedValue = new IntegerValue("Speed", 100, 1, 100);
        this.noAirValue = new BoolValue("NoAir", false);
        this.potionEffectValue = new BoolValue("PotionEffect", false);
    }
}
