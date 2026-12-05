package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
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
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AutoBow",
        description = "Automatically shoots an arrow whenever your bow is fully loaded.",
        category = ModuleCategory.COMBAT)
public final class AutoBow extends Module {
    private final BoolValue waitForBowAimbotValue;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IEntityPlayerSP player;

        BowAimbot bowAimbot;

        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<BowAimbot> type = BowAimbot.class;

        Module module2 = he2.getModuleManager().getModule(type);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.BowAimbot");
        }
        bowAimbot = (BowAimbot) module2;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        player = player2;

        if (!player.isUsingItem()) {
            return;
        }
        IItemStack iItemStack = player.getHeldItem();

        if (!MinecraftInstance.classProvider.isItemBow(iItemStack != null ? iItemStack.getItem() : null)) {
            return;
        }

        if (player.getItemInUseDuration() <= 20) {
            return;
        }

        if (((Boolean) ((Value) this.waitForBowAimbotValue).get()).booleanValue()
                && ((Module) bowAimbot).getState()
                && !bowAimbot.hasTarget()) {
            return;
        }
        player.stopUsingItem();
        WBlockPos.Companion companion = WBlockPos.Companion;
        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                        MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM,
                                companion.getORIGIN(),
                                MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
    }

    public AutoBow() {
        this.waitForBowAimbotValue = new BoolValue("WaitForBowAimbot", true);
    }
}
