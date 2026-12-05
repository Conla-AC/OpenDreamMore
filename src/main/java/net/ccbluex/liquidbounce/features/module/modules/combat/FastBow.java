package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "FastBow",
        description = "Turns your bow into a machine gun.",
        category = ModuleCategory.COMBAT)
public final class FastBow extends Module {
    private final IntegerValue packetsValue;
    private final IntegerValue delayValue;
    private final BoolValue onlyGroundValue;
    @NotNull private final Stopwatch of;

    @NotNull
    public final Stopwatch the() {
        return this.of;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {

        float floatValue;

        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!player.isUsingItem()) return;
        IItemStack iItemStack = player.getInventory().getCurrentItemInHand();
        if (iItemStack == null) return;
        if (!MinecraftInstance.classProvider.isItemBow(iItemStack.getItem())) {
            return;
        }
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketTryUseItem(WEnumHand.MAIN_HAND));
        if (RotationUtils.the != null) {
            RotationUtils.the.the();
        } else {
            float rotationYaw;
            floatValue = rotationYaw = player.getRotationYaw();
        }
        if (RotationUtils.the != null) {
            RotationUtils.the.be();
        } else {
            player.getRotationPitch();
        }

        int intValue = 0;

        int intValue2 = ((Number) ((Value) this.packetsValue).get()).intValue();
        while (true) {
            if (intValue >= intValue2) {
                player.setItemInUseCount(iItemStack.getMaxItemUseDuration() - 1);
                return;
            }

            Stopwatch evidence2 = this.of;

            long l = ((Number) ((Value) this.delayValue).get()).intValue();
            if (evidence2.the(l)) {
                WBlockPos.Companion companion = WBlockPos.Companion;
                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                        ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM,
                                        companion.getORIGIN(),
                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));

                this.of.the();
            }
            ++intValue;
        }
    }

    public FastBow() {
        this.packetsValue = new IntegerValue("Packets", 20, 3, 20);
        this.delayValue = new IntegerValue("Delay", 160, 160, 500);
        this.onlyGroundValue = new BoolValue("OnlyGround", true);
        this.of = new Stopwatch();
    }
}
