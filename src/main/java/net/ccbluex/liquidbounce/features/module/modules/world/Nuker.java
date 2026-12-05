package net.ccbluex.liquidbounce.features.module.modules.world;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging.WAction;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoTool;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.time.ProgressCounter;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Nuker",
        description = "Breaks all blocks around you.",
        category = ModuleCategory.WORLD)
public final class Nuker extends Module {
    private final FloatValue radiusValue;
    private final BoolValue throughWallsValue;
    private final ListValue priorityValue;
    private final BoolValue rotationsValue;
    private final BoolValue layerValue;
    private final IntegerValue hitDelayValue;
    private final IntegerValue nukeValue;
    private final IntegerValue nukeDelayValue;
    private final ArrayList<WBlockPos> attackedBlocks;
    private WBlockPos currentBlock;
    private int recoveredField_305d478933f1;
    private ProgressCounter you;
    private int he;
    private static float with;
    public static final NukerCompanion the;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        int intValue;

        byte byteValue = -1;
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        if (this.recoveredField_305d478933f1 > 0) {
            Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(FastBreak.class);
            if (module == null) {
                Intrinsics.throwNpe();
            }

            if (!module.getState()) {
                int recoveredField_305d478933f1 = this.recoveredField_305d478933f1;

                this.recoveredField_305d478933f1 = this.recoveredField_305d478933f1 + byteValue;
                return;
            }
        }

        this.you.the();

        if (this.you.the(((Number) this.nukeDelayValue.get()).intValue())) {
            byte byteValue2 = 0;
            this.he = byteValue2;

            this.you.be();
        }

        this.attackedBlocks.clear();
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (MinecraftInstance.mc.getPlayerController().isInCreativeMode()) {
            IClassProvider classProvider = MinecraftInstance.classProvider;
            IItemStack itemStack = player.getHeldItem();
            if (!classProvider.isItemSword(itemStack != null ? itemStack.getItem() : null)) {
                Map entries = BlockUtils.searchBlocks(MathKt__MathJVMKt.roundToInt(((Number) this.radiusValue.get()).floatValue()) + 1);

                Map entries2 = new LinkedHashMap();

                for (Object entryObject : entries.entrySet()) {
                    Entry entryObject2 = (Entry) entryObject;

                    WBlockPos blockPos = (WBlockPos) entryObject2.getKey();

                    IBlock block = (IBlock) entryObject2.getValue();
                    double centerDistance = BlockUtils.getCenterDistance(blockPos);

                    Number radius = (Number) this.radiusValue.get();
                    boolean flag;
                    if (centerDistance <= radius.doubleValue() && this.validBlock(block)) {
                        if ((Boolean) this.layerValue.get() && blockPos.getY() < player.getPosY()) {
                            flag = false;
                        } else {
                            if ((Boolean) this.throughWallsValue.get()) {
                                flag = true;
                            } else {
                                WVec3 wVec3 = new WVec3(player.getPosX(), player.getEntityBoundingBox().getMinY() + player.getEyeHeight(), player.getPosZ());
                                WVec3 wVec32 = new WVec3(blockPos.getX() + 0.5D, blockPos.getY() + 0.5D, blockPos.getZ() + 0.5D);
                                IWorldClient world = MinecraftInstance.mc.getTheWorld();
                                if (world == null) {
                                    Intrinsics.throwNpe();
                                }

                                IMovingObjectPosition movingObjectPosition = world.rayTraceBlocks(wVec3, wVec32, false, true, false);
                                flag = movingObjectPosition != null && Intrinsics.areEqual(movingObjectPosition.getBlockPos(), blockPos);
                            }
                        }
                    } else {
                        flag = false;
                    }

                    if (flag) {
                        entries2.put(entryObject2.getKey(), entryObject2.getValue());
                    }
                }

                for (Object entryObject : entries2.entrySet()) {
                    WBlockPos blockPos2 = (WBlockPos) ((Entry) entryObject).getKey();
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                            WAction.START_DESTROY_BLOCK,
                                            blockPos2,
                                            MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                    player.swingItem();
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                            WAction.STOP_DESTROY_BLOCK,
                                            blockPos2,
                                            MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                    this.attackedBlocks.add(blockPos2);
                }
            }
        } else {
            Map entries3 = BlockUtils.searchBlocks(MathKt__MathJVMKt.roundToInt(((Number) this.radiusValue.get()).floatValue()) + 1);

            Map entries4 = new LinkedHashMap();

            for (Object entryObject : entries3.entrySet()) {
                Entry entryObject3 = (Entry) entryObject;

                WBlockPos blockPos3 = (WBlockPos) entryObject3.getKey();

                IBlock block2 = (IBlock) entryObject3.getValue();
                double centerDistance2 = BlockUtils.getCenterDistance(blockPos3);

                Number radius2 = (Number) this.radiusValue.get();
                boolean flag2;
                if (centerDistance2 <= radius2.doubleValue() && this.validBlock(block2)) {
                    if ((Boolean) this.layerValue.get() && blockPos3.getY() < player.getPosY()) {
                        flag2 = false;
                    } else {
                        if ((Boolean) this.throughWallsValue.get()) {
                            flag2 = true;
                        } else {
                            WVec3 wVec33 = new WVec3(player.getPosX(), player.getEntityBoundingBox().getMinY() + player.getEyeHeight(), player.getPosZ());
                            WVec3 wVec34 = new WVec3(blockPos3.getX() + 0.5D, blockPos3.getY() + 0.5D, blockPos3.getZ() + 0.5D);
                            IWorldClient world2 = MinecraftInstance.mc.getTheWorld();
                            if (world2 == null) {
                                Intrinsics.throwNpe();
                            }

                            IMovingObjectPosition movingObjectPosition2 = world2.rayTraceBlocks(wVec33, wVec34, false, true, false);
                            flag2 = movingObjectPosition2 != null && Intrinsics.areEqual(movingObjectPosition2.getBlockPos(), blockPos3);
                        }
                    }
                } else {
                    flag2 = false;
                }

                if (flag2) {
                    entries4.put(entryObject3.getKey(), entryObject3.getValue());
                }
            }

            Map entries5 = MapsKt__MapsKt.toMutableMap(entries4);

            WBlockPos blockPos4;
            IBlock block3;
            while (true) {
                String priority = (String) this.priorityValue.get();
                Entry entry;
                switch (priority) {
                    case "Distance":
                        {
                            Iterable iterable = entries5.entrySet();

                            Iterator iterator = iterable.iterator();
                            Object value;
                            if (iterator.hasNext()) {
                                Object value2 = iterator.next();
                                if (!iterator.hasNext()) {
                                    value = value2;
                                } else {
                                    Entry entry2 = (Entry) value2;

                                    WBlockPos blockPos5 = (WBlockPos) entry2.getKey();

                                    IBlock block4 = (IBlock) entry2.getValue();
                                    double centerDistance3 = BlockUtils.getCenterDistance(blockPos5);
                                    WBlockPos blockPos6 = new WBlockPos(player.getPosX(), player.getPosY() - 1, player.getPosZ());
                                    double doubleValue;
                                    if (blockPos5.getX() == blockPos6.getX()
                                            && blockPos6.getY() <= blockPos5.getY()
                                            && blockPos5.getZ() == blockPos6.getZ()) {
                                        doubleValue = DoubleCompanionObject.INSTANCE.getMAX_VALUE() - centerDistance3;
                                    } else {
                                        doubleValue = centerDistance3;
                                    }

                                    double doubleValue2 = doubleValue;

                                    do {
                                        Object value3 = iterator.next();
                                        Entry entry3 = (Entry) value3;

                                        WBlockPos blockPos7 = (WBlockPos) entry3.getKey();

                                        IBlock block5 = (IBlock) entry3.getValue();
                                        double centerDistance4 = BlockUtils.getCenterDistance(blockPos7);
                                        WBlockPos blockPos8 = new WBlockPos(player.getPosX(), player.getPosY() - 1, player.getPosZ());
                                        double doubleValue3;
                                        if (blockPos7.getX() == blockPos8.getX()
                                                && blockPos8.getY() <= blockPos7.getY()
                                                && blockPos7.getZ() == blockPos8.getZ()) {
                                            doubleValue3 = DoubleCompanionObject.INSTANCE.getMAX_VALUE() - centerDistance4;
                                        } else {
                                            doubleValue3 = centerDistance4;
                                        }

                                        double doubleValue4 = doubleValue3;
                                        if (Double.compare(doubleValue2, doubleValue4) > 0) {
                                            value2 = value3;
                                            doubleValue2 = doubleValue4;
                                        }
                                    } while (iterator.hasNext());

                                    value = value2;
                                }
                            } else {
                                value = null;
                            }
                            entry = (Entry) value;
                            break;
                        }
                    case "Hardness":
                        {
                            Iterable iterable2 = entries5.entrySet();

                            Iterator iterator2 = iterable2.iterator();
                            Object value4;
                            if (iterator2.hasNext()) {
                                Object value5 = iterator2.next();
                                if (iterator2.hasNext()) {
                                    Entry entry4 = (Entry) value5;

                                    WBlockPos blockPos9 = (WBlockPos) entry4.getKey();

                                    IBlock block6 = (IBlock) entry4.getValue();
                                    IWorldClient world3 = MinecraftInstance.mc.getTheWorld();
                                    if (world3 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double playerRelativeBlockHardness = block6.getPlayerRelativeBlockHardness(player, world3, blockPos9);
                                    WBlockPos blockPos10 = new WBlockPos(player.getPosX(), player.getPosY() - 1, player.getPosZ());
                                    double doubleValue5;
                                    if (blockPos9.getX() == blockPos10.getX()
                                            && blockPos10.getY() <= blockPos9.getY()
                                            && blockPos9.getZ() == blockPos10.getZ()) {
                                        doubleValue5 = DoubleCompanionObject.INSTANCE.getMIN_VALUE() + playerRelativeBlockHardness;
                                    } else {
                                        doubleValue5 = playerRelativeBlockHardness;
                                    }

                                    double doubleValue6 = doubleValue5;

                                    do {
                                        Object value6 = iterator2.next();
                                        Entry entry5 = (Entry) value6;

                                        WBlockPos blockPos11 = (WBlockPos) entry5.getKey();

                                        IBlock block7 = (IBlock) entry5.getValue();
                                        IWorldClient world4 = MinecraftInstance.mc.getTheWorld();
                                        if (world4 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double playerRelativeBlockHardness2 = block7.getPlayerRelativeBlockHardness(player, world4, blockPos11);
                                        WBlockPos blockPos12 = new WBlockPos(player.getPosX(), player.getPosY() - 1, player.getPosZ());
                                        double doubleValue7;
                                        if (blockPos11.getX() == blockPos12.getX()
                                                && blockPos12.getY() <= blockPos11.getY()
                                                && blockPos11.getZ() == blockPos12.getZ()) {
                                            doubleValue7 = DoubleCompanionObject.INSTANCE.getMIN_VALUE() + playerRelativeBlockHardness2;
                                        } else {
                                            doubleValue7 = playerRelativeBlockHardness2;
                                        }

                                        double doubleValue8 = doubleValue7;
                                        if (Double.compare(doubleValue6, doubleValue8) < 0) {
                                            value5 = value6;
                                            doubleValue6 = doubleValue8;
                                        }
                                    } while (iterator2.hasNext());

                                    value4 = value5;
                                } else {
                                    value4 = value5;
                                }
                            } else {
                                value4 = null;
                            }

                            entry = (Entry) value4;
                            break;
                        }
                    default:
                        {
                            // Preserve unequal strings that collide with an original hash bucket.
                            if (priority.hashCode() == 353103893
                                    || priority.hashCode() == 181289442) {

                                return;
                            }
                            return;
                        }
                }

                if (entry == null) {
                    return;
                }

                Entry entry6 = entry;

                blockPos4 = (WBlockPos) entry6.getKey();

                block3 = (IBlock) entry6.getValue();
                if (!Intrinsics.areEqual(blockPos4, this.currentBlock)) {
                    with = 0.0F;
                }

                if ((Boolean) this.rotationsValue.get()) {
                    VecRotation vecRotation = RotationUtils.the(blockPos4);
                    if (vecRotation == null) {
                        return;
                    }

                    RotationUtils.and(vecRotation.be());
                }

                this.currentBlock = blockPos4;
                this.attackedBlocks.add(blockPos4);

                Module module2 = LiquidBounce.INSTANCE.getModuleManager().requireModule(AutoTool.class);
                if (module2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.rename.modules.player.AutoTool");
                }

                AutoTool module22 = (AutoTool) module2;
                if (module22.getState()) {
                    module22.switchSlot(blockPos4);
                }

                if (with != 0.0F) {
                    break;
                }

                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                        WAction.START_DESTROY_BLOCK,
                                        blockPos4,
                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                IWorldClient world5 = MinecraftInstance.mc.getTheWorld();
                if (world5 == null) {
                    Intrinsics.throwNpe();
                }

                if (!(block3.getPlayerRelativeBlockHardness(player, world5, blockPos4) >= 1.0F)) {
                    break;
                }

                with = 0.0F;
                player.swingItem();
                MinecraftInstance.mc.getPlayerController().onPlayerDestroyBlock(blockPos4, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));

                this.recoveredField_305d478933f1 = ((Number) this.hitDelayValue.get()).intValue();

                entries5.remove(blockPos4);
                int intValue2 = this.he;

                this.he = this.he + 1;
                intValue = this.he;

                if (intValue >= ((Number) this.nukeValue.get()).intValue()) {
                    return;
                }
            }

            player.swingItem();
            float with2 = with;
            IWorldClient world6 = MinecraftInstance.mc.getTheWorld();
            if (world6 == null) {
                Intrinsics.throwNpe();
            }

            with = with2 + block3.getPlayerRelativeBlockHardness(player, world6, blockPos4);
            IWorldClient world7 = MinecraftInstance.mc.getTheWorld();
            if (world7 == null) {
                Intrinsics.throwNpe();
            }

            world7.sendBlockBreakProgress(player.getEntityId(), blockPos4, (int)(with * 10.0F) - 1);
            if (with >= 1.0F) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                        WAction.STOP_DESTROY_BLOCK,
                                        blockPos4,
                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                MinecraftInstance.mc.getPlayerController().onPlayerDestroyBlock(blockPos4, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));

                this.recoveredField_305d478933f1 = ((Number) this.hitDelayValue.get()).intValue();
                with = 0.0F;
            }
        }
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        WBlockPos blockPos;
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");

        if (!((Boolean) ((Value) this.layerValue).get()).booleanValue()) {
            WBlockPos blockPos2;
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            double d = player.getPosX();
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            double posY = player2.getPosY() - 1.0;
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }
            blockPos2 = new WBlockPos(d, posY, player3.getPosZ());
            blockPos = blockPos2;
            IBlock block = BlockUtils.getBlock(blockPos);
            if (block != null && this.validBlock(block)) {
                RenderUtilities.the(blockPos, Color.GREEN, true);
            }
        }

        Iterator<?> attackedBlockIterator = this.attackedBlocks.iterator();
        while (attackedBlockIterator.hasNext()) {
            blockPos = (WBlockPos) attackedBlockIterator.next();
            RenderUtilities.the(blockPos, Color.RED, true);
        }
        return;
    }

    private final boolean validBlock(IBlock iBlock) {
        if (MinecraftInstance.classProvider.isBlockAir(iBlock)) return false;
        if (MinecraftInstance.classProvider.isBlockLiquid(iBlock)) return false;
        return !MinecraftInstance.classProvider.isBlockBedrock(iBlock);
    }

    public Nuker() {
        this.radiusValue = new FloatValue("Radius", 5.2F, 1.0f, 6.0F);
        this.throughWallsValue = new BoolValue("ThroughWalls", false);
        this.priorityValue = new ListValue("Priority", new String[] {"Distance", "Hardness"}, "Distance");
        this.rotationsValue = new BoolValue("Rotations", true);
        this.layerValue = new BoolValue("Layer", false);
        this.hitDelayValue = new IntegerValue("HitDelay", 4, 0, 20);
        this.nukeValue = new IntegerValue("Nuke", 1, 1, 20);
        this.nukeDelayValue = new IntegerValue("NukeDelay", 1, 1, 20);

        this.attackedBlocks = new ArrayList();
        this.you = new ProgressCounter();
    }

    static {
        the = new NukerCompanion(null);
    }

    public static final float the() {
        return with;
    }

    public static final void the(float f) {
        with = f;
    }
}
