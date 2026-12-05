package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.MaterialType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockLiquidFunctionReference05;
import net.ccbluex.liquidbounce.utils.block.BlockLiquidFunctionReference06;
import net.ccbluex.liquidbounce.utils.block.BlockLiquidFunctionReference07;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "LiquidWalk",
        description = "Allows you to walk on water.",
        category = ModuleCategory.MOVEMENT,
        keyBind = 36)
public final class LiquidWalk extends Module {
    @NotNull private final ListValue modeValue;
    private final BoolValue noJumpValue;
    private final FloatValue aacFlyValue;
    private boolean nextTick;

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if ((player != null) && (!(player.isSneaking()))) {
            String mode = (String) this.modeValue.get();
            if (mode == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String text = mode.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            mode = text;
            switch (mode) {
                case "aac3.3.11":
                    {
                        if (player.isInWater()) {
                            double motionX = player.getMotionX();
                            long longValue = -501165721;

                            player.setMotionX(motionX * Double.longBitsToDouble(longValue << 6272 >>> 14464 ^ -4607948030918406177L));

                            player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble((9215896064638417494L >>> 14593) - 1582538355L));
                            if (!player.isCollidedHorizontally()) {
                                IWorldClient world = MinecraftInstance.mc.getTheWorld();
                                if (world == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (!Intrinsics.areEqual(
                                        world.getBlockState(new WBlockPos(player.getPosX(), player.getPosY() + 1.0, player.getPosZ())).getBlock(),
                                        MinecraftInstance.classProvider.getBlockEnum(BlockType.AIR))) {
                                    player.setMotionY(player.getMotionY() + Double.longBitsToDouble((1668863172L ^ 4585925429483143046L) - (-703654201L >>> 20160)));
                                    return;
                                }
                            } else {
                                player.setMotionY(0.24D);
                            }

                            return;
                        }
                        return;
                    }
                case "dolphin":
                    {
                        if (player.isInWater()) {
                            player.setMotionY(player.getMotionY() + 0.03999999910593033D);
                        }
                        return;
                    }
                case "vanilla":

                case "ncp":
                    {
                        break;
                    }
                case "aac":
                    {
                        WBlockPos blockPos = player.getPosition().down();
                        if (!(player.getOnGround())) {
                            byte byteValue = (byte)(Intrinsics.areEqual(BlockUtils.getBlock(blockPos), MinecraftInstance.classProvider.getBlockEnum(BlockType.WATER)) ? 1 : 0);
                            if (!((byteValue == 0) && (!(player.isInWater())))) {

                                if (player.getSprinting()) {
                                    player.setMotionX(player.getMotionX() * Double.longBitsToDouble(-18014758797452172L >>> 1858));
                                    player.setMotionY(player.getMotionY() * 0.0);

                                    player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble((4607182330256761481L << 26368) - 1528736620L));
                                    if (player.isCollidedHorizontally()) {
                                        float floatValue = (int)(player.getPosY() - (int)(player.getPosY() - 1));

                                        player.setMotionY(floatValue / 8.0F);
                                    }
                                } else {
                                    player.setMotionX(player.getMotionX() * 0.99999D);
                                    player.setMotionY(player.getMotionY() * 0.0);

                                    player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(-18014758797452172L >>> 17665 >>> 24385));
                                    if (player.isCollidedHorizontally()) {
                                        float floatValue2 = (int)(player.getPosY() - (int)(player.getPosY() - 1));

                                        player.setMotionY(floatValue2 / 8.0F);
                                    }
                                }

                                if (!(player.getFallDistance() >= 4)) {
                                    if (player.isInWater()) {
                                        player.setMotionY(Double.longBitsToDouble(2295574802063289221L << 22337));
                                    }
                                } else {
                                    player.setMotionY(-0.004D);
                                }
                            }
                        } else {
                            if (((player.isInWater()))) {

                                if (player.getSprinting()) {
                                    player.setMotionX(player.getMotionX() * Double.longBitsToDouble(-18014758797452172L >>> 1858));
                                    player.setMotionY(player.getMotionY() * 0.0);

                                    player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble((4607182330256761481L << 26368) - 1528736620L));
                                    if (player.isCollidedHorizontally()) {
                                        float floatValue = (int)(player.getPosY() - (int)(player.getPosY() - 1));

                                        player.setMotionY(floatValue / 8.0F);
                                    }
                                } else {
                                    player.setMotionX(player.getMotionX() * 0.99999D);
                                    player.setMotionY(player.getMotionY() * 0.0);

                                    player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(-18014758797452172L >>> 17665 >>> 24385));
                                    if (player.isCollidedHorizontally()) {
                                        float floatValue2 = (int)(player.getPosY() - (int)(player.getPosY() - 1));

                                        player.setMotionY(floatValue2 / 8.0F);
                                    }
                                }

                                if (!(player.getFallDistance() >= 4)) {
                                    if (player.isInWater()) {
                                        player.setMotionY(Double.longBitsToDouble(2295574802063289221L << 22337));
                                    }
                                } else {
                                    player.setMotionY(-0.004D);
                                }
                            }
                        }
                        if (player.getHurtTime() != 0) {
                            player.setOnGround(false);
                            return;
                        }
                        return;
                    }
                case "spartan":
                    {
                        if (player.isInWater()) {
                            if (player.isCollidedHorizontally()) {
                                player.setMotionY(player.getMotionY() + Double.longBitsToDouble(4594572340259184210L - (-708208254L - (-1124012445L << 17344))));
                                return;
                            }

                            IBlock block = BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY() + 1, player.getPosZ()));
                            IBlock block2 = BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY() + 1.1D, player.getPosZ()));
                            if (!MinecraftInstance.classProvider.isBlockLiquid(block2)) {
                                if (MinecraftInstance.classProvider.isBlockLiquid(block)) {
                                    player.setMotionY(0.0);
                                }
                            } else {
                                player.setMotionY(0.1D);
                            }

                            player.setOnGround(true);
                            player.setMotionX(player.getMotionX() * 1.085D);

                            player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(1151891306192085975L << 11588 >>> 1218));
                        }
                        return;
                    }
                default:
                    {
                        return;
                    }
            }
            if (BlockUtils.the(player.getEntityBoundingBox(), new BlockLiquidFunctionReference05(MinecraftInstance.classProvider))) {
                if (!player.isInsideOfMaterial(MinecraftInstance.classProvider.getMaterialEnum(MaterialType.AIR))) {
                    return;
                }

                if (!player.isSneaking()) {
                    player.setMotionY(Double.longBitsToDouble(4590429028732187263L - (272994050L << 31617)));
                }
            }
        }
        return;
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");

        String mode = (String) ((Value) this.modeValue).get();

        if (mode == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text = mode.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");

        if (!Intrinsics.areEqual("aacfly", text)) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (!player.isInWater()) {
            return;
        }

        double d = ((Number) ((Value) this.aacFlyValue).get()).floatValue();

        moveEvent.be(d);
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }

        player2.setMotionY(((Number) ((Value) this.aacFlyValue).get()).floatValue());
    }

    @EventTarget
    public final void onBlockBB(@NotNull BlockBBEvent blockBBEvent) {
        Intrinsics.checkParameterIsNotNull(blockBBEvent, "");
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }

        if (!MinecraftInstance.classProvider.isBlockLiquid(blockBBEvent.getBlock())) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (BlockUtils.the(player.getEntityBoundingBox(), new BlockLiquidFunctionReference07(MinecraftInstance.classProvider))) {
            return;
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        if (player2.isSneaking()) {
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
            case "ncp":
                {
                    break;
                }
            case "vanilla":
                {
                    break;
                }
            default:
                {
                    // Preserve unequal strings that collide with an original hash bucket.
                    if (mode.hashCode() == 108891 || mode.hashCode() == 233102203) {

                        return;
                    }
                    break;
                }
        }

        blockBBEvent.setBoundingBox(
                MinecraftInstance.classProvider.createAxisAlignedBB(
                        blockBBEvent.the(),
                        blockBBEvent.be(),
                        blockBBEvent.and(),
                        (double) blockBBEvent.the() + 1.0,
                        (double) blockBBEvent.be() + 1.0,
                        (double) blockBBEvent.and() + 1.0));
        return;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!StringsKt__StringsJVMKt.equals((String) ((Value) this.modeValue).get(), "NCP", true))
            return;

        if (!MinecraftInstance.classProvider.isCPacketPlayer(packetEvent.getPacket())) {
            return;
        }

        ICPacketPlayer iCPacketPlayer = packetEvent.getPacket().asCPacketPlayer();
        if (!BlockUtils.the(
                MinecraftInstance.classProvider.createAxisAlignedBB(
                        player.getEntityBoundingBox().getMaxX(),
                        player.getEntityBoundingBox().getMaxY(),
                        player.getEntityBoundingBox().getMaxZ(),
                        player.getEntityBoundingBox().getMinX(),
                        player.getEntityBoundingBox().getMinY() - 0.01D,
                        player.getEntityBoundingBox().getMinZ()),
                new BlockLiquidFunctionReference06(MinecraftInstance.classProvider))) return;

        this.nextTick = !this.nextTick;

        if (!this.nextTick) {
            return;
        }

        iCPacketPlayer.setY(iCPacketPlayer.getY() - 0.001D);
    }

    @EventTarget
    public final void onJump(@NotNull JumpEvent jumpEvent) {
        Intrinsics.checkParameterIsNotNull(jumpEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        IBlock block = BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY() - 0.01D, player.getPosZ()));

        if (!((Boolean) ((Value) this.noJumpValue).get()).booleanValue()) {
            return;
        }
        if (!MinecraftInstance.classProvider.isBlockLiquid(block)) {
            return;
        }

        ((CancellableEvent) jumpEvent).be();
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public LiquidWalk() {
        String[] stringArray = new String[] {"Vanilla", "NCP", "AAC", "AAC3.3.11", "AACFly", "Spartan", "Dolphin"};

        this.modeValue = new ListValue("Mode", stringArray, "NCP");
        this.noJumpValue = new BoolValue("NoJump", false);
        this.aacFlyValue = new FloatValue("AACFlyMotion", 0.5F, 0.1F, 1.0f);
    }
}
