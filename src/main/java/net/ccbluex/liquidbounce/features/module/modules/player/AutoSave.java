package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.block.BlockAir;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "AutoSave", description = "pureland.", category = ModuleCategory.PLAYER)
public final class AutoSave extends Module {
    private final FloatValue maxFallDistValue;
    private final BoolValue onlyVoidValue;
    private boolean and;
    private boolean of;
    private boolean a;
    private boolean in;
    private boolean to;
    private double have;
    private double it;
    private double I;

    @Override
    public void onEnable() {
        this.and = false;

        this.of = false;

        this.a = false;

        this.in = false;

        this.to = false;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.getOnGround()) {
            this.in = false;

            this.to = false;
        }
        IMinecraft iMinecraft = MinecraftInstance.mc;
        if (iMinecraft == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP player2 = iMinecraft.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        if (player2.getOnGround()) {
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }
            double d = player3.getPosX();
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }
            double posY = player4.getPosY() - 1.0;
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }
            if (!(BlockUtils.getBlock(new WBlockPos(d, posY, player5.getPosZ()))
                    instanceof BlockAir)) {
                IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                if (player6 == null) {
                    Intrinsics.throwNpe();
                }

                this.have = player6.getPrevPosX();
                IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                if (player7 == null) {
                    Intrinsics.throwNpe();
                }

                this.it = player7.getPrevPosY();
                IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                if (player8 == null) {
                    Intrinsics.throwNpe();
                }

                this.I = player8.getPrevPosZ();
            }
        }

        if (((Boolean) ((Value) this.onlyVoidValue).get()).booleanValue() && !this.the()) {
            return;
        }
        IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
        if (player9 == null) {
            Intrinsics.throwNpe();
        }

        Number number = (Number) ((Value) this.maxFallDistValue).get();
        float f = player9.getFallDistance() - number.floatValue();
        float floatValue = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
        if (floatValue <= 0) {
            return;
        }

        if (this.in) {
            return;
        }
        IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
        if (player10 == null) {
            Intrinsics.throwNpe();
        }
        int currentItem = player10.getInventory().getCurrentItem();
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(this.findSlot()));
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketTryUseItem(WEnumHand.MAIN_HAND));
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(currentItem));
        IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
        if (player11 == null) {
            Intrinsics.throwNpe();
        }
        player11.getInventory().setCurrentItem(currentItem);
        MinecraftInstance.mc.getPlayerController().updateController();

        this.in = true;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    private final boolean the() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        int intValue = (int) (-(player.getPosY() - 1.4857625D));
        boolean empty = true;
        boolean flag = true;
        do {
            if (!flag || (flag = false) || !true) {}

            if (intValue > 0) {
                return empty;
            }
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            IAxisAlignedBB iAxisAlignedBB = player2.getEntityBoundingBox();
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }
            double d = player3.getMotionX() * 0.5D;
            double doubleValue = intValue;
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }
            empty = iWorldClient.getCollisionBoxes(iAxisAlignedBB.offset(d, doubleValue, player4.getMotionZ() * 0.5D)).isEmpty();
            ++intValue;
        } while (empty);
        return empty;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    private final int findSlot() {
        int intValue = 0;

        for (; (intValue <= 8); intValue++) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            IItemStack iItemStack = player.getInventory().getStackInSlot(intValue);
            if (iItemStack == null) {
                Intrinsics.throwNpe();
            }
            String unlocalizedName = iItemStack.getUnlocalizedName();
            if (unlocalizedName == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String text = unlocalizedName.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            if (StringsKt__StringsKt.contains((CharSequence) text, "blaze", false)) {
                return intValue;
            }
        }
        return 0;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        IPacket iPacket2 = packetEvent.getPacket();
        if (iPacket2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
        }

        ((PacketImpl) iPacket2).getWrapped();
    }

    public AutoSave() {
        this.maxFallDistValue = new FloatValue("MaxFallDistance", 5.0F, 5.0F, 20.0F);
        this.onlyVoidValue = new BoolValue("OnlyVoid", true);
    }
}
