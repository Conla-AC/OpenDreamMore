package net.ccbluex.liquidbounce.features.module.modules.world;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IGuiChest;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IIInventory;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IInventoryPlayer;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.util.IWrappedArray;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.player.InventoryCleaner;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.item.ItemStackUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "ChestStealer",
        description = "Automatically steals all items from a chest.",
        category = ModuleCategory.WORLD)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class ChestStealer extends Module {
    private final IntegerValue the;
    private final IntegerValue be;
    private final BoolValue takeRandomizedValue;
    private final BoolValue onlyItemsValue;
    private final BoolValue noCompassValue;
    private final BoolValue autoCloseValue;
    private final IntegerValue to;
    private final IntegerValue have;
    private final BoolValue closeOnFullValue;
    private final BoolValue chestTitleValue;
    private final Stopwatch that;
    private long recoveredField_9188a85d1c08;
    private final Stopwatch you;
    private long he;
    private int contentReceived;

    @EventTarget
    public final void onRender3D(@Nullable Render3DEvent render3DEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (MinecraftInstance.classProvider.isGuiChest(MinecraftInstance.mc.getCurrentScreen())
                && MinecraftInstance.mc.getCurrentScreen() != null) {
            long recoveredField_9188a85d1c08 = this.recoveredField_9188a85d1c08;

            if (this.that.the(recoveredField_9188a85d1c08)) {
                IGuiScreen currentScreen = MinecraftInstance.mc.getCurrentScreen();
                if (currentScreen == null) {
                    Intrinsics.throwNpe();
                }

                IGuiChest iGuiChest = currentScreen.asGuiChest();

                if ((Boolean) this.noCompassValue.get()) {
                    String unlocalizedName;

                    IItemStack itemStack = player.getInventory().getCurrentItemInHand();
                    if (itemStack != null) {
                        IItem item = itemStack.getItem();
                        if (item != null) {
                            unlocalizedName = item.getUnlocalizedName();

                        } else {
                            unlocalizedName = null;
                        }
                    } else {
                        unlocalizedName = null;
                    }

                    if (Intrinsics.areEqual(unlocalizedName, "item.compass")) {
                        return;
                    }
                }

                if ((Boolean) this.chestTitleValue.get()) {
                    if (iGuiChest.getLowerChestInventory() == null) {
                        return;
                    }

                    IIInventory lowerChestInventory = iGuiChest.getLowerChestInventory();
                    if (lowerChestInventory == null) {
                        Intrinsics.throwNpe();
                    }

                    CharSequence name = lowerChestInventory.getName();
                    IClassProvider classProvider = MinecraftInstance.classProvider;
                    IItem objectFromItemRegistry = the().getObjectFromItemRegistry(MinecraftInstance.classProvider.createResourceLocation("minecraft:chest"));
                    if (objectFromItemRegistry == null) {
                        Intrinsics.throwNpe();
                    }

                    if (!StringsKt__StringsKt.contains(name, classProvider.createItemStack(objectFromItemRegistry).getDisplayName(), false)) {
                        return;
                    }
                }

                Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(InventoryCleaner.class);
                if (module == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.rename.modules.player.InventoryCleaner");
                }

                InventoryCleaner module2 = (InventoryCleaner) module;

                if (!this.isEmpty(iGuiChest)
                        && !((Boolean) this.closeOnFullValue.get() && this.getFullInventory())) {
                    this.you.the();
                    if ((Boolean) this.takeRandomizedValue.get()) {
                        Collection valueList;
                        do {
                            int intValue;
                            List valueList2 = new ArrayList();
                            intValue = 0;
                            int inventoryRows = iGuiChest.getInventoryRows();

                            for (int intValue2 = inventoryRows * 9;
                                    intValue < intValue2;
                                    intValue++) {
                                IContainer inventorySlots = iGuiChest.getInventorySlots();
                                if (inventorySlots == null) {
                                    Intrinsics.throwNpe();
                                }

                                ISlot slot = inventorySlots.getSlot(intValue);
                                IItemStack itemStack2 = slot.getStack();
                                if (itemStack2 != null
                                        && (!(Boolean) this.onlyItemsValue.get()
                                                || !MinecraftInstance.classProvider.isItemBlock(itemStack2.getItem()))) {
                                    if (module2.getState()) {
                                        byte byteValue = -1;
                                        if (!module2.isUseful(itemStack2, byteValue)) {
                                            continue;
                                        }
                                    }

                                    valueList2.add(slot);
                                }
                            }

                            intValue = Random.Default.nextInt(valueList2.size());

                            this.move(iGuiChest, (ISlot) valueList2.get(intValue));
                            long recoveredField_9188a85d1c082 = this.recoveredField_9188a85d1c08;

                            if (!this.that.the(recoveredField_9188a85d1c082)) {
                                break;
                            }

                            valueList = valueList2;
                        } while (!valueList.isEmpty());

                        return;
                    }
                    int intValue3 = 0;
                    int intValue4 = iGuiChest.getInventoryRows() * 9;
                    for (; (intValue3 < intValue4); intValue3++) {
                        IContainer inventorySlots2 = iGuiChest.getInventorySlots();
                        if (inventorySlots2 == null) {
                            Intrinsics.throwNpe();
                        }

                        ISlot slot2 = inventorySlots2.getSlot(intValue3);
                        IItemStack itemStack3 = slot2.getStack();
                        long recoveredField_9188a85d1c083 = this.recoveredField_9188a85d1c08;

                        if (this.that.the(recoveredField_9188a85d1c083)) {
                            boolean flag;

                            if (itemStack3 != null) {
                                boolean flag2 = ItemStackUtils.be(itemStack3);
                                if (!flag2
                                        && !((Boolean) the(this).get()
                                                && MinecraftInstance.classProvider.isItemBlock(itemStack3.getItem()))) {
                                    if (!module2.getState()) {

                                        flag = true;

                                    } else {
                                        byte byteValue2 = -1;
                                        if (module2.isUseful(itemStack3, byteValue2)) {

                                            flag = true;

                                        } else {

                                            flag = false;
                                        }
                                    }
                                } else {

                                    flag = false;
                                }
                            } else {

                                flag = false;
                            }

                            if (flag) {
                                this.move(iGuiChest, slot2);
                            }
                        }
                    }
                    return;
                }

                if ((Boolean) this.autoCloseValue.get()) {
                    IContainer inventorySlots3 = iGuiChest.getInventorySlots();
                    if (inventorySlots3 == null) {
                        Intrinsics.throwNpe();
                    }

                    if (inventorySlots3.getWindowId() == this.contentReceived) {
                        long longValue = this.he;

                        if (this.you.the(longValue)) {
                            player.closeScreen();

                            this.he = DualClockTimer.the(((Number) this.have.get()).intValue(), ((Number) this.to.get()).intValue());
                        }
                    }
                }

                return;
            }
        }

        this.you.the();
    }

    @EventTarget
    private final void onPacket(PacketEvent packetEvent) {
        IPacket iPacket = packetEvent.getPacket();
        if (MinecraftInstance.classProvider.isSPacketWindowItems(iPacket)) {
            this.contentReceived = iPacket.asSPacketWindowItems().getWindowId();
        }
    }

    private final boolean shouldTake(IItemStack iItemStack, InventoryCleaner inventoryCleaner) {
        if (iItemStack == null) return false;

        if (ItemStackUtils.be(iItemStack)) return false;

        if (((Boolean) ((Value) ChestStealer.the(this)).get()).booleanValue()
                && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem())) return false;

        if (!((Module) inventoryCleaner).getState()) return true;

        return inventoryCleaner.isUseful(iItemStack, -1);
    }

    private final void move(IGuiChest iGuiChest, ISlot iSlot) {
        iGuiChest.handleMouseClick(iSlot, iSlot.getSlotNumber(), 0, 1);

        this.that.the();

        Number number = (Number) ((Value) this.be).get();

        Number number2 = (Number) ((Value) this.the).get();

        this.recoveredField_9188a85d1c08 = DualClockTimer.the(number.intValue(), number2.intValue());
    }

    private final boolean isEmpty(IGuiChest guiChest) {
        Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(InventoryCleaner.class);
        if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.rename.modules.player.InventoryCleaner");
        }

        InventoryCleaner module2 = (InventoryCleaner) module;
        int intValue = 0;

        for (int intValue2 = guiChest.getInventoryRows() * 9; intValue < intValue2; intValue++) {
            IContainer inventorySlots = guiChest.getInventorySlots();
            if (inventorySlots == null) {
                Intrinsics.throwNpe();
            }

            boolean flag;

            IItemStack itemStack = inventorySlots.getSlot(intValue).getStack();
            if (itemStack != null
                    && !ItemStackUtils.be(itemStack)
                    && !((Boolean) the(this).get()
                            && MinecraftInstance.classProvider.isItemBlock(itemStack.getItem()))) {
                if (module2.getState()) {
                    byte byteValue = -1;
                    if (module2.isUseful(itemStack, byteValue)) {

                        flag = true;

                    } else {
                        flag = false;
                    }
                } else {
                    flag = true;
                }
            } else {
                flag = false;
            }

            if (flag) {
                return false;
            }
        }

        return true;
    }

    private final boolean getFullInventory() {
        IItemStack iItemStack;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return false;
        IInventoryPlayer iInventoryPlayer = player.getInventory();
        if (iInventoryPlayer == null) return false;
        IWrappedArray<IItemStack> iWrappedArray = iInventoryPlayer.getMainInventory();
        if (iWrappedArray == null) {
            return false;
        }
        Iterable iterable = iWrappedArray;

        if (iterable instanceof Collection && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator iterator2 = iterable.iterator();
        do {
            if (!iterator2.hasNext()) {
                return true;
            }

            iItemStack = (IItemStack) iterator2.next();
        } while (!ItemStackUtils.be(iItemStack));
        return false;
    }

    public ChestStealer() {
        this.the = new ChestStealer$MaxDelayValue(this, "MaxDelay", 200, 0, 400);
        this.be = new ChestStealer$MinDelayValue(this, "MinDelay", 150, 0, 400);
        this.takeRandomizedValue = new BoolValue("TakeRandomized", false);
        this.onlyItemsValue = new BoolValue("OnlyItems", false);
        this.noCompassValue = new BoolValue("NoCompass", false);
        this.autoCloseValue = new BoolValue("AutoClose", true);
        this.to = new ChestStealer$AutoCloseMaxDelayValue(this, "AutoCloseMaxDelay", 0, 0, 400);
        this.have = new ChestStealer$AutoCloseMinDelayValue(this, "AutoCloseMinDelay", 0, 0, 400);
        this.closeOnFullValue = new BoolValue("CloseOnFull", true);
        this.chestTitleValue = new BoolValue("ChestTitle", false);
        this.that = new Stopwatch();

        Number number = (Number) ((Value) this.be).get();

        Number number2 = (Number) ((Value) this.the).get();
        this.recoveredField_9188a85d1c08 = DualClockTimer.the(number.intValue(), number2.intValue());
        this.you = new Stopwatch();

        Number number3 = (Number) ((Value) this.have).get();

        Number number4 = (Number) ((Value) this.to).get();
        this.he = DualClockTimer.the(number3.intValue(), number4.intValue());
    }

    public static final IExtractedFunctions the() {
        return MinecraftInstance.functions;
    }

    public static final BoolValue the(ChestStealer chestStealer) {
        return chestStealer.onlyItemsValue;
    }

    public static final IntegerValue be(ChestStealer chestStealer) {
        return chestStealer.be;
    }

    public static final long and(ChestStealer chestStealer) {
        return chestStealer.recoveredField_9188a85d1c08;
    }

    public static final void the(ChestStealer chestStealer, long l) {
        chestStealer.recoveredField_9188a85d1c08 = l;
    }

    public static final IntegerValue of(ChestStealer chestStealer) {
        return chestStealer.the;
    }

    public static final IntegerValue a(ChestStealer chestStealer) {
        return chestStealer.have;
    }

    public static final long in(ChestStealer chestStealer) {
        return chestStealer.he;
    }

    public static final void be(ChestStealer chestStealer, long l) {
        chestStealer.he = l;
    }

    public static final IntegerValue to(ChestStealer chestStealer) {
        return chestStealer.to;
    }
}
