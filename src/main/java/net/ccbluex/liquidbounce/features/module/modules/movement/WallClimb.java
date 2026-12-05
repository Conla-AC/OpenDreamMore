package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.block.NonAirBlockPredicate;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "WallClimb",
        description = "Allows you to climb up walls like a spider.",
        category = ModuleCategory.MOVEMENT)
public final class WallClimb extends Module {
    private final ListValue modeValue;
    private final ListValue clipModeValue;
    private final FloatValue checkerClimbMotionValue;
    private boolean glitch;
    private int waited;

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        if (!player.isCollidedHorizontally()) {
            return;
        }

        if (player.isOnLadder()) {
            return;
        }

        if (player.isInWater()) {
            return;
        }

        if (player.isInLava()) {
            return;
        }

        if (!StringsKt__StringsJVMKt.equals("simple", (String)((Value) this.modeValue).get(), true)) {
            return;
        }

        moveEvent.be(0.2D);
        player.setMotionY(0.0);
    }

    @EventTarget
    public final void onUpdate(@NotNull MotionEvent motionEvent) {
        IEntityPlayerSP player;
        int waited;
        Intrinsics.checkParameterIsNotNull(motionEvent, "");
        player = MinecraftInstance.mc.getThePlayer();
        if (motionEvent.be() != EventState.POST) return;
        if (player == null) {
            return;
        }
        String mode = (String) ((Value) this.modeValue).get();
        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            case "aac3.3.12":
                {
                    if (player.isCollidedHorizontally() && !player.isOnLadder()) {
                        waited = this.waited;

                        this.waited = waited + 1;

                        if (this.waited == 1) {
                            player.setMotionY(0.43D);
                        }

                        if (this.waited == 12) {
                            player.setMotionY(0.43D);
                        }

                        if (this.waited == 23) {
                            player.setMotionY(0.43D);
                        }

                        if (this.waited == 29) {
                            player.setPosition(player.getPosX(), player.getPosY() + 0.5D, player.getPosZ());
                        }

                        if (this.waited < 30) return;

                        this.waited = 0;
                        return;
                    }
                    if (!player.getOnGround()) return;

                    this.waited = 0;
                    return;
                }
            case "checkerclimb":
                {
                    waited = BlockUtils.be(player.getEntityBoundingBox(), NonAirBlockPredicate.the) ? 1 : 0;

                    float f = ((Number) ((Value) this.checkerClimbMotionValue).get()).floatValue();
                    if (waited == 0) {
                        return;
                    }
                    if (f == 0.0f) {
                        return;
                    }
                    player.setMotionY(f);
                    return;
                }
            case "clip":
                {
                    break;
                }
            case "aacglide":
                {
                    if (!player.isCollidedHorizontally()) {
                        return;
                    }
                    if (player.isOnLadder()) return;
                    player.setMotionY(-0.19D);
                    return;
                }
            default:
                {
                    if (mode.hashCode() == 1492139162
                            || mode.hashCode() == 1076723744
                            || mode.hashCode() == 375151938) {

                        return;
                    }
                    if (mode.hashCode() == 3056464) {

                        return;
                    }
                    break;
                }
        }
        {
            if (player.getMotionY() < 0.0) {
                this.glitch = true;
            }
            if (!player.isCollidedHorizontally()) return;

            String clipMode = (String) ((Value) this.clipModeValue).get();

            String text3 = clipMode;
            if (text3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text4 = text3.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text4, "");
            clipMode = text4;
            switch (clipMode) {
                case "fast":
                    {
                        break;
                    }
                case "jump":
                    {
                        if (!player.getOnGround()) {
                            return;
                        }
                        player.jump();
                        return;
                    }
                default:
                    {
                        // Preserve unequal strings that collide with an
                        // original hash
                        // bucket.
                        if (clipMode.hashCode() == 3135580) {

                            return;
                        }
                        if (clipMode.hashCode() == 3273774) {

                            return;
                        }
                        break;
                    }
            }
            if (player.getOnGround()) {
                player.setMotionY(0.42D);
                return;
            }
            double d = player.getMotionY() - 0.0;
            double doubleValue = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
            if (doubleValue >= 0) return;
            player.setMotionY(-0.3D);
            return;
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        if (!MinecraftInstance.classProvider.isCPacketPlayer(packetEvent.getPacket())) return;

        ICPacketPlayer iCPacketPlayer = packetEvent.getPacket().asCPacketPlayer();

        if (!this.glitch) {
            return;
        }
        float f = (float) MovementUtils.have();
        double d = iCPacketPlayer.getX();
        ICPacketPlayer iCPacketPlayer2 = iCPacketPlayer;

        float floatValue = (float) Math.sin(f);
        iCPacketPlayer2.setX(d - (double) floatValue * 1.0E-8D);
        d = iCPacketPlayer.getZ();
        iCPacketPlayer2 = iCPacketPlayer;

        floatValue = (float) Math.cos(f);
        iCPacketPlayer2.setZ(d + (double) floatValue * 1.0E-8D);

        this.glitch = false;
    }

    @EventTarget
    public final void onBlockBB(@NotNull BlockBBEvent blockBBEvent) {
        IEntityPlayerSP player;

        String mode;
        Intrinsics.checkParameterIsNotNull(blockBBEvent, "");
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            return;
        }
        player = player2;
        String text = mode = (String) ((Value) this.modeValue).get();
        String text2 = text;
        if (text2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text3 = text2.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text3, "");
        text = text3;
        switch (text) {
            case "checkerclimb":
                {
                    {
                        if (!((double) blockBBEvent.be() > player.getPosY())) {
                            return;
                        }
                        IAxisAlignedBB iAxisAlignedBB = null;

                        blockBBEvent.setBoundingBox(iAxisAlignedBB);
                        return;
                    }
                }
            case "clip":
                {
                    break;
                }
            default:
                {
                    if (text.hashCode() == 1076723744) {

                        return;
                    }
                    if (text.hashCode() == 3056464) {

                        return;
                    }
                    {
                        if (!((double) blockBBEvent.be() > player.getPosY())) {
                            return;
                        }
                        IAxisAlignedBB iAxisAlignedBB = null;

                        blockBBEvent.setBoundingBox(iAxisAlignedBB);
                        return;
                    }
                }
        }

        if (blockBBEvent.getBlock() == null || MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }

        if (!MinecraftInstance.classProvider.isBlockAir(blockBBEvent.getBlock())) {
            return;
        }

        if (!((double) blockBBEvent.be() < player.getPosY())) {
            return;
        }

        if (!player.isCollidedHorizontally()) {
            return;
        }

        if (player.isOnLadder()) {
            return;
        }

        if (player.isInWater()) {
            return;
        }

        if (player.isInLava()) {
            return;
        }

        blockBBEvent.setBoundingBox(
                MinecraftInstance.classProvider.createAxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).offset(player.getPosX(), (double)((int) player.getPosY()) - 1.0, player.getPosZ()));
    }

    public WallClimb() {
        String[] stringArray = new String[] {"Simple", "CheckerClimb", "Clip", "AAC3.3.12", "AACGlide"};

        this.modeValue = new ListValue("Mode", stringArray, "Simple");
        this.clipModeValue = new ListValue("ClipMode", new String[] {"Jump", "Fast"}, "Fast");
        this.checkerClimbMotionValue = new FloatValue("CheckerClimbMotion", 0.0f, 0.0f, 1.0f);
    }
}
