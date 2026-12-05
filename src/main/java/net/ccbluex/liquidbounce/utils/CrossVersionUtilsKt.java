package net.ccbluex.liquidbounce.utils;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CrossVersionUtilsKt extends Throwable {
    public static Throwable W;

    @NotNull
    public static final IPacket createUseItemPacket(
            @Nullable IItemStack iItemStack, @NotNull WEnumHand wEnumHand) {
        Intrinsics.checkParameterIsNotNull((Object) wEnumHand, "");
        return WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
    }

    @NotNull
    public static final IPacket createOpenInventoryPacket() {
        IClassProvider iClassProvider = WrapperImpl.INSTANCE.getClassProvider();

        IEntityPlayerSP player = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        return iClassProvider.createCPacketEntityAction(player, ICPacketEntityAction.WAction.OPEN_INVENTORY);
    }
}
