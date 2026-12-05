package net.ccbluex.liquidbounce.features.module.modules.world;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.player.Blink;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.extensions.BlockExtensionKt;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ClickGuiIntegerValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "ChestAura",
        description = "Automatically opens chests around you.",
        category = ModuleCategory.WORLD)
public final class ChestAura extends Module {
    private static final FloatValue rangeValue;
    private static final IntegerValue delayValue;
    private static final BoolValue throughWallsValue;
    private static final BoolValue visualSwingValue;
    private static final ClickGuiIntegerValue chestValue;
    private static final BoolValue rotationsValue;
    private static WBlockPos currentBlock;
    private static final Stopwatch it;
    @NotNull private static final List<WBlockPos> clickedBlocks;
    public static final ChestAura the;

    @NotNull
    public final List getClickedBlocks() {
        return clickedBlocks;
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "");

        Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(Blink.class);
        if (module == null) {
            Intrinsics.throwNpe();
        }

        if (!module.getState()) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            IWorldClient world = MinecraftInstance.mc.getTheWorld();
            if (world == null) {
                Intrinsics.throwNpe();
            }

            EventState eventState = motionEvent.be();
            switch (ChestAuraEnumSwitchMap.the[eventState.ordinal()]) {
                case 2:
                    if (currentBlock != null) {
                        Stopwatch stopwatch = it;

                        long longValue = ((Number) delayValue.get()).intValue();

                        if (stopwatch.the(longValue)) {
                            IPlayerControllerMP playerController = MinecraftInstance.mc.getPlayerController();
                            IWorldClient world2 = MinecraftInstance.mc.getTheWorld();
                            if (world2 == null) {
                                Intrinsics.throwNpe();
                            }

                            IItemStack itemStack = player.getHeldItem();
                            if (itemStack == null) {
                                Intrinsics.throwNpe();
                            }

                            WBlockPos blockPos = currentBlock;
                            if (currentBlock == null) {
                                Intrinsics.throwNpe();
                            }

                            IEnumFacing enumFacing = MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN);
                            if (currentBlock == null) {
                                Intrinsics.throwNpe();
                            }

                            if (playerController.onPlayerRightClick(player, world2, itemStack, blockPos, enumFacing, BlockExtensionKt.getVec(currentBlock))) {
                                boolean visualSwing = (Boolean) ChestAura.visualSwingValue.get();
                                if (!visualSwing) {
                                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketAnimation());
                                } else {
                                    player.swingItem();
                                }

                                if (currentBlock == null) {
                                    Intrinsics.throwNpe();
                                }

                                clickedBlocks.add(currentBlock);
                                WBlockPos blockPos2 = (WBlockPos) null;
                                currentBlock = blockPos2;

                                it.the();
                            }
                        }
                    }
                    break;
                case 1:
                    if (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
                        it.the();
                    }

                    FloatValue rangeValue2 = rangeValue;
                    Number number = (Number) rangeValue2.get();
                    float floatValue = number.floatValue() + 1;
                    WVec3 wVec3 = new WVec3(player.getPosX(), player.getEntityBoundingBox().getMinY() + player.getEyeHeight(), player.getPosZ());
                    Map entries = BlockUtils.searchBlocks((int) floatValue);
                    boolean flag = false;
                    Map entries2 = new LinkedHashMap();
                    boolean flag2 = false;
                    boolean flag3 = false;

                    for (Object entryObject : entries.entrySet()) {
                        Entry entryObject2 = (Entry) entryObject;
                        boolean flag4;

                        if (be().getIdFromBlock((IBlock) entryObject2.getValue())
                                        == ((Number) ChestAura.chestValue.get()).intValue()
                                && !clickedBlocks.contains(entryObject2.getKey())
                                && BlockUtils.getCenterDistance((WBlockPos) entryObject2.getKey())
                                        < ((Number) rangeValue.get()).doubleValue()) {
                            flag4 = true;
                        } else {
                            flag4 = false;
                        }

                        if (flag4) {
                            entries2.put(entryObject2.getKey(), entryObject2.getValue());
                        }
                    }

                    flag = false;
                    entries2 = new LinkedHashMap();
                    flag2 = false;
                    flag3 = false;

                    for (Object entryObject : entries2.entrySet()) {
                        Entry entryObject3 = (Entry) entryObject;

                        Boolean throughWalls = (Boolean) ChestAura.throughWallsValue.get();
                        boolean flag5;
                        if (!throughWalls) {
                            WBlockPos blockPos3 = (WBlockPos) entryObject3.getKey();
                            IMovingObjectPosition movingObjectPosition = world.rayTraceBlocks(wVec3, BlockExtensionKt.getVec(blockPos3), false, true, false);
                            flag5 = movingObjectPosition != null && Intrinsics.areEqual(movingObjectPosition.getBlockPos(), blockPos3);
                        } else {
                            flag5 = true;
                        }

                        if (flag5) {
                            entries2.put(entryObject3.getKey(), entryObject3.getValue());
                        }
                    }

                    flag = false;
                    Iterable iterable = entries2.entrySet();
                    boolean flag6 = false;
                    Iterator iterator = iterable.iterator();
                    Entry selectedEntry;
                    if (!iterator.hasNext()) {
                        selectedEntry = null;
                    } else {
                        Object firstEntryObject = iterator.next();
                        if (!iterator.hasNext()) {
                            selectedEntry = (Entry) firstEntryObject;
                        } else {
                            Entry nearestEntry = (Entry) firstEntryObject;
                            double nearestDistance = BlockUtils.getCenterDistance((WBlockPos) nearestEntry.getKey());

                            do {
                                Entry candidateEntry = (Entry) iterator.next();
                                double candidateDistance = BlockUtils.getCenterDistance((WBlockPos) candidateEntry.getKey());
                                if (Double.compare(nearestDistance, candidateDistance) > 0) {
                                    nearestEntry = candidateEntry;
                                    nearestDistance = candidateDistance;
                                }
                            } while (iterator.hasNext());

                            selectedEntry = nearestEntry;
                        }
                    }

                    WBlockPos blockPos4 = selectedEntry != null ? (WBlockPos) selectedEntry.getKey() : null;
                    currentBlock = blockPos4;
                    BoolValue rotationsValue = ChestAura.rotationsValue;
                    Boolean flag7 = (Boolean) rotationsValue.get();
                    if (flag7) {
                        if (currentBlock == null) {
                            return;
                        }

                        VecRotation vecRotation = RotationUtils.the(currentBlock);
                        if (vecRotation == null) {
                            return;
                        }

                        RotationUtils.and(vecRotation.be());
                    }
            }
        }
    }

    @Override
    public void onDisable() {
        clickedBlocks.clear();
    }

    private ChestAura() {}

    static {
        ChestAura chestAura;
        the = chestAura = new ChestAura();
        rangeValue = new FloatValue("Range", 5.0F, 1.0f, 6.0F);
        delayValue = new IntegerValue("Delay", 100, 50, 200);
        throughWallsValue = new BoolValue("ThroughWalls", true);
        visualSwingValue = new BoolValue("VisualSwing", true);
        chestValue = new ClickGuiIntegerValue("Chest", ChestAura.be().getIdFromBlock(MinecraftInstance.classProvider.getBlockEnum(BlockType.CHEST)));
        rotationsValue = new BoolValue("Rotations", true);
        it = new Stopwatch();

        clickedBlocks = new ArrayList();
    }

    public static final IExtractedFunctions be() {
        return MinecraftInstance.functions;
    }
}
