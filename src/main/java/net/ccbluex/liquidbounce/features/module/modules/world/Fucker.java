package net.ccbluex.liquidbounce.features.module.modules.world;

import java.awt.Color;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoTool;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ClickGuiIntegerValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "Fucker",
        description = "Destroys selected blocks around you. (aka.  IDNuker)",
        category = ModuleCategory.WORLD)
public final class Fucker extends Module {
    private static final ClickGuiIntegerValue blockValue;
    private static final ListValue throughWallsValue;
    private static final FloatValue rangeValue;
    private static final ListValue actionValue;
    private static final BoolValue instantValue;
    private static final IntegerValue switchValue;
    private static final BoolValue swingValue;
    private static final BoolValue rotationsValue;
    private static final BoolValue I;
    private static final BoolValue noHitValue;
    @Nullable private static WBlockPos recoveredField_41fea82ddb9d;
    private static WBlockPos you;
    private static int blockHitDelay;
    private static final Stopwatch with;
    private static float currentDamage;
    public static final Fucker the;

    @Nullable
    public final WBlockPos getPos() {
        return recoveredField_41fea82ddb9d;
    }

    public final void setPos(@Nullable WBlockPos wBlockPos) {
        WBlockPos blockPos;
        recoveredField_41fea82ddb9d = blockPos = wBlockPos;
    }

    public final float getCurrentDamage() {
        return currentDamage;
    }

    public final void setCurrentDamage(float f) {
        currentDamage = f;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        WBlockPos blockPos;
        IWorldClient iWorldClient;
        IPlayerControllerMP iPlayerControllerMP;
        WBlockPos blockPos2;
        IEntityPlayerSP player;
        int intValue;
        WBlockPos blockPos3;
        Object block22 = null;
        WBlockPos blockPos4;
        Object value;
        boolean flag;
        VecRotation vecRotation;
        WBlockPos blockPos5;
        WBlockPos blockPos6;
        WBlockPos blockPos7;
        int intValue2;
        intValue = 4;
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) return;
        player = player2;
        if (((Boolean) ((Value) Fucker.noHitValue).get()).booleanValue()) {
            KillAura killAura;
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<KillAura> type = KillAura.class;

            Module module2 = he2.getModuleManager().requireModule(type);
            if (module2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
            }
            KillAura killAura2 = (KillAura) module2;

            if (((Module) killAura2).getState() && (killAura = killAura2).getTarget() != null) {
                return;
            }
        }
        intValue2 = ((Number) ((Value) Fucker.blockValue).get()).intValue();
        if (recoveredField_41fea82ddb9d != null) {
            IExtractedFunctions iExtractedFunctions = Fucker.and();
            WBlockPos blockPos8 = recoveredField_41fea82ddb9d;
            if (blockPos8 == null) {
                Intrinsics.throwNpe();
            }
            IBlock block = BlockUtils.getBlock(blockPos8);
            if (block == null) {
                Intrinsics.throwNpe();
            }
            if (iExtractedFunctions.getIdFromBlock(block) == intValue2) {
                WBlockPos blockPos9 = recoveredField_41fea82ddb9d;
                if (blockPos9 == null) {
                    Intrinsics.throwNpe();
                }
                Number number2 = (Number) ((Value) rangeValue).get();
                if (BlockUtils.getCenterDistance(blockPos9) > number2.doubleValue()) {

                    int intValue4 = intValue2;

                    recoveredField_41fea82ddb9d = blockPos7 = this.find(intValue4);
                }
            } else {

                int intValue5 = intValue2;

                recoveredField_41fea82ddb9d = blockPos7 = this.find(intValue5);
            }
        } else {

            int intValue6 = intValue2;

            recoveredField_41fea82ddb9d = blockPos7 = this.find(intValue6);
        }
        if (recoveredField_41fea82ddb9d == null) {
            currentDamage = 0.0f;
            return;
        }
        WBlockPos blockPos10 = recoveredField_41fea82ddb9d;
        if (blockPos10 == null) return;
        blockPos2 = blockPos10;
        VecRotation vecRotation2 = RotationUtils.the(blockPos2);
        if (vecRotation2 == null) return;
        vecRotation = vecRotation2;
        flag = false;
        if ((((Boolean) ((Value) I).get()).booleanValue())) {
            value = player.getPositionEyes(1.0f);
            IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient2 == null) {
                Intrinsics.throwNpe();
            }
            VecRotation vecRotation3 = vecRotation;
            IMovingObjectPosition iMovingObjectPosition = iWorldClient2.rayTraceBlocks((WVec3) value, vecRotation3.the(), false, false, true);
            Object value2 = block22 = iMovingObjectPosition != null ? iMovingObjectPosition.getBlockPos() : null;
            if (!((block22 == null) || (MinecraftInstance.classProvider.isBlockAir(block22)))) {
                WBlockPos blockPos11 = blockPos2;
                WBlockPos blockPos12 = (WBlockPos) block22;
                if ((((WVec3i) blockPos11).getX() == ((WVec3i) blockPos12).getX())) {
                    WBlockPos blockPos13 = blockPos2;
                    WBlockPos blockPos14 = (WBlockPos) block22;
                    if ((((WVec3i) blockPos13).getY() == ((WVec3i) blockPos14).getY())) {
                        WBlockPos blockPos15 = blockPos2;
                        WBlockPos blockPos16 = (WBlockPos) block22;
                        if ((((WVec3i) blockPos15).getZ() != ((WVec3i) blockPos16).getZ())) {

                            flag = true;
                        }
                    } else {

                        flag = true;
                    }
                } else {

                    flag = true;
                }
                WBlockPos blockPos17 = recoveredField_41fea82ddb9d = blockPos6 = (WBlockPos) block22;
                if (blockPos17 == null) return;
                blockPos2 = blockPos17;
                VecRotation vecRotation4 = RotationUtils.the(blockPos2);
                if (vecRotation4 == null) return;
                vecRotation = vecRotation4;
            }
        }
        if (you != null && Intrinsics.areEqual(you, blockPos2) ^ true) {
            currentDamage = 0.0f;

            with.the();
        }
        you = blockPos5 = blockPos2;
        long l = ((Number) ((Value) switchValue).get()).intValue();
        if (!with.the(l)) return;
        int blockHitDelay2 = blockHitDelay;
        if (blockHitDelay2 > 0) {

            int blockHitDelay3 = blockHitDelay;
            blockHitDelay = blockHitDelay3 + -1;
            return;
        }
        if (((Boolean) ((Value) Fucker.rotationsValue).get()).booleanValue()) {
            RotationUtils.and(vecRotation.be());
        }
        if (!((StringsKt__StringsJVMKt.equals((String)((Value) Fucker.actionValue).get(), "destroy", true))
                || (flag))) {
            if (!StringsKt__StringsJVMKt.equals((String)((Value) Fucker.actionValue).get(), "use", true)) return;
            iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
            iWorldClient = MinecraftInstance.mc.getTheWorld();
            if ((iWorldClient == null)) {

                Intrinsics.throwNpe();
            }
            IItemStack iItemStack = player.getHeldItem();
            if (iItemStack == null) {
                Intrinsics.throwNpe();
            }
            WBlockPos blockPos21 = recoveredField_41fea82ddb9d;
            if (blockPos21 == null) {
                Intrinsics.throwNpe();
            }
            WBlockPos blockPos22 = blockPos2;
            WBlockPos blockPos23 = blockPos2;
            WBlockPos blockPos24 = blockPos2;
            if (!iPlayerControllerMP.onPlayerRightClick(
                    player,
                    iWorldClient,
                    iItemStack,
                    blockPos21,
                    MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN),
                    new WVec3(((WVec3i) blockPos22).getX(), ((WVec3i) blockPos23).getY(), ((WVec3i) blockPos24).getZ()))) {
                return;
            }
            if (((Boolean) ((Value) Fucker.swingValue).get()).booleanValue()) {
                player.swingItem();
            }
            blockHitDelay = intValue;
            currentDamage = 0.0f;
            recoveredField_41fea82ddb9d = blockPos = (WBlockPos) null;
            return;
        } else {
            LiquidBounce he3 = LiquidBounce.INSTANCE;
            Class<AutoTool> type2 = AutoTool.class;
            Module module3 = he3.getModuleManager().getModule(type2);
            if (module3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.rename.modules.player.AutoTool");
            }
            value = (AutoTool) module3;
            if (((Module) value).getState()) {
                WBlockPos blockPos18 = blockPos2;

                ((AutoTool) value).switchSlot(blockPos18);
            }
            if (!(((Boolean) ((Value) Fucker.instantValue).get()).booleanValue())) {
                IBlock block2 = blockPos2.getBlock();
                if (block2 == null) return;
                block22 = block2;
                if ((currentDamage != 0.0f)) {
                    {
                        if (((Boolean) ((Value) Fucker.swingValue).get()).booleanValue()) {
                            player.swingItem();
                        }
                        IWorldClient iWorldClient4 = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient4 == null) {
                            Intrinsics.throwNpe();
                        }
                        currentDamage += ((IBlock) block22).getPlayerRelativeBlockHardness(player, iWorldClient4, blockPos2);
                        IWorldClient iWorldClient5 = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient5 == null) {
                            Intrinsics.throwNpe();
                        }
                        iWorldClient5.sendBlockBreakProgress(player.getEntityId(), blockPos2, (int)(currentDamage * 10.0F) - 1);
                        if (!(currentDamage >= 1.0f)) return;
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                                ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK,
                                                blockPos2,
                                                MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                        MinecraftInstance.mc.getPlayerController().onPlayerDestroyBlock(blockPos2, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));
                        blockHitDelay = intValue;
                        currentDamage = 0.0f;
                        recoveredField_41fea82ddb9d = blockPos3 = (WBlockPos) null;
                        return;
                    }
                } else {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                            ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK,
                                            blockPos2,
                                            MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                    if (!(player.getCapabilities().isCreativeMode())) {
                        IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient3 == null) {
                            Intrinsics.throwNpe();
                        }
                        IWorld iWorld = iWorldClient3;
                        WBlockPos blockPos19 = recoveredField_41fea82ddb9d;
                        if (blockPos19 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (!((((IBlock) block22).getPlayerRelativeBlockHardness(player, iWorld, blockPos19)
                                >= 1.0f))) {
                            {
                                if (((Boolean) ((Value) Fucker.swingValue).get()).booleanValue()) {
                                    player.swingItem();
                                }
                                IWorldClient iWorldClient4 = MinecraftInstance.mc.getTheWorld();
                                if (iWorldClient4 == null) {
                                    Intrinsics.throwNpe();
                                }
                                currentDamage += ((IBlock) block22).getPlayerRelativeBlockHardness(player, iWorldClient4, blockPos2);
                                IWorldClient iWorldClient5 = MinecraftInstance.mc.getTheWorld();
                                if (iWorldClient5 == null) {
                                    Intrinsics.throwNpe();
                                }
                                iWorldClient5.sendBlockBreakProgress(player.getEntityId(), blockPos2, (int)(currentDamage * 10.0F) - 1);
                                if (!(currentDamage >= 1.0f)) return;
                                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                                                ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK,
                                                                blockPos2,
                                                                MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                                MinecraftInstance.mc.getPlayerController().onPlayerDestroyBlock(blockPos2, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));
                                blockHitDelay = intValue;
                                currentDamage = 0.0f;
                                recoveredField_41fea82ddb9d = blockPos3 = (WBlockPos) null;
                                return;
                            }
                        } else {
                            {
                                if (((Boolean) ((Value) Fucker.swingValue).get()).booleanValue()) {
                                    player.swingItem();
                                }
                                IPlayerControllerMP iPlayerControllerMP2 = MinecraftInstance.mc.getPlayerController();
                                WBlockPos blockPos20 = recoveredField_41fea82ddb9d;
                                if (blockPos20 == null) {
                                    Intrinsics.throwNpe();
                                }
                                iPlayerControllerMP2.onPlayerDestroyBlock(blockPos20, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));
                                currentDamage = 0.0f;
                                recoveredField_41fea82ddb9d = blockPos4 = (WBlockPos) null;
                                return;
                            }
                        }
                    } else {
                        {
                            if (((Boolean) ((Value) Fucker.swingValue).get()).booleanValue()) {
                                player.swingItem();
                            }
                            IPlayerControllerMP iPlayerControllerMP2 = MinecraftInstance.mc.getPlayerController();
                            WBlockPos blockPos20 = recoveredField_41fea82ddb9d;
                            if (blockPos20 == null) {
                                Intrinsics.throwNpe();
                            }
                            iPlayerControllerMP2.onPlayerDestroyBlock(blockPos20, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));
                            currentDamage = 0.0f;
                            recoveredField_41fea82ddb9d = blockPos4 = (WBlockPos) null;
                            return;
                        }
                    }
                }
            } else {

                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                        ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK,
                                        blockPos2,
                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                if (((Boolean) ((Value) Fucker.swingValue).get()).booleanValue()) {
                    player.swingItem();
                }
                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                        ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK,
                                        blockPos2,
                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                currentDamage = 0.0f;
                return;
            }
        }
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");
        WBlockPos blockPos = recoveredField_41fea82ddb9d;
        if (blockPos != null) {
            RenderUtilities.the(blockPos, Color.RED, true);
            return;
        }
    }

    @Nullable
    public final WBlockPos find(int intValue) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return null;
        }

        int intValue2 = (int) ((Number) rangeValue.get()).floatValue() + 1;

        double maX_VALUE = DoubleCompanionObject.INSTANCE.getMAX_VALUE();
        WBlockPos blockPos = (WBlockPos) null;
        int intValue3 = intValue2;
        int intValue4 = -intValue2 + 1;
        if (intValue2 >= intValue4) {
            while (true) {
                int intValue5 = intValue2;
                int intValue6 = -intValue2 + 1;
                if (intValue2 >= intValue6) {
                    while (true) {
                        int intValue7 = intValue2;
                        int intValue8 = -intValue2 + 1;
                        if (intValue2 >= intValue8) {
                            while (true) {
                                WBlockPos blockPos2 = new WBlockPos((int) player.getPosX() + intValue3, (int) player.getPosY() + intValue5, (int) player.getPosZ() + intValue7);
                                IBlock block = BlockUtils.getBlock(blockPos2);
                                if (block != null && and().getIdFromBlock(block) == intValue) {
                                    double centerDistance = BlockUtils.getCenterDistance(blockPos2);

                                    if (!(centerDistance
                                                    > ((Number) rangeValue.get()).doubleValue())
                                            && !(maX_VALUE < centerDistance)
                                            && !(!this.isHitable(blockPos2)
                                                    && !(Boolean) I.get())) {
                                        maX_VALUE = centerDistance;
                                        blockPos = blockPos2;
                                    }
                                }

                                if (intValue7 == intValue8) {
                                    break;
                                }

                                intValue7--;
                            }
                        }

                        if (intValue5 == intValue6) {
                            break;
                        }

                        intValue5--;
                    }
                }

                if (intValue3 == intValue4) {
                    break;
                }

                intValue3--;
            }
        }

        return blockPos;
    }

    /*
     * WARNING - bad return control flow
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isHitable(WBlockPos wBlockPos) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return false;
        String throughWalls = (String) ((Value) Fucker.throughWallsValue).get();
        String text = throughWalls;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        throughWalls = text2;
        switch (throughWalls) {
            case "raycast":
                {
                    break;
                }
            case "around":
                {
                    if (!BlockUtils.in(wBlockPos.down())) return true;
                    if (!BlockUtils.in(wBlockPos.up())) return true;
                    if (!BlockUtils.in(wBlockPos.north())) return true;
                    if (!BlockUtils.in(wBlockPos.east())) return true;
                    if (!BlockUtils.in(wBlockPos.south())) {
                        return true;
                    }
                    return !BlockUtils.in(wBlockPos.west());
                }
            default:
                {
                    if (throughWalls.hashCode() == 988024425
                            || throughWalls.hashCode() == -1409235507) {

                        return true;
                    }
                    break;
                }
        }

        WVec3 wVec3 = new WVec3(player.getPosX(), player.getEntityBoundingBox().getMinY() + (double) player.getEyeHeight(), player.getPosZ());
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }

        IMovingObjectPosition iMovingObjectPosition =
                iWorldClient.rayTraceBlocks(
                        wVec3,
                        new WVec3((double)((WVec3i) wBlockPos).getX() + 0.5D, (double)((WVec3i) wBlockPos).getY() + 0.5D, (double)((WVec3i) wBlockPos).getZ() + 0.5D),
                        false,
                        true,
                        false);
        if (iMovingObjectPosition == null) return false;
        return Intrinsics.areEqual(iMovingObjectPosition.getBlockPos(), wBlockPos);
    }

    @Override
    @NotNull
    public String getTag() {
        return BlockUtils.getBlockName(((Number) ((Value) Fucker.blockValue).get()).intValue());
    }

    private Fucker() {}

    static {
        Fucker fucker = new Fucker();
        the = fucker;
        blockValue = new ClickGuiIntegerValue("Block", 26);
        throughWallsValue = new ListValue("ThroughWalls", new String[] {"None", "Raycast", "Around"}, "None");
        rangeValue = new FloatValue("Range", 5.0F, 1.0f, 7.0F);
        actionValue = new ListValue("Action", new String[] {"Destroy", "Use"}, "Destroy");
        instantValue = new BoolValue("Instant", false);
        switchValue = new IntegerValue("SwitchDelay", 250, 0, 1000);
        swingValue = new BoolValue("Swing", true);
        rotationsValue = new BoolValue("Rotations", true);
        I = new BoolValue("Surroundings", true);
        noHitValue = new BoolValue("NoHit", false);
        with = new Stopwatch();
    }

    public static final IExtractedFunctions and() {
        return MinecraftInstance.functions;
    }
}
