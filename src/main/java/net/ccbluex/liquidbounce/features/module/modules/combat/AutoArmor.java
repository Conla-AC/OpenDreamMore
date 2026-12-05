package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.CrossVersionUtilsKt;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.item.ArmorComparator;
import net.ccbluex.liquidbounce.utils.item.ItemStackUtils;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;

@ModuleInfo(
        name = "AutoArmor",
        description = "Automatically equips the best armor in your inventory.",
        category = ModuleCategory.COMBAT)
public class AutoArmor extends Module {
    public static final ArmorComparator the;
    private final IntegerValue be;
    private final IntegerValue and;
    private final BoolValue invOpenValue;
    private final BoolValue simulateInventoryValue;
    private final BoolValue noMoveValue;
    private final IntegerValue itemDelayValue;
    private final BoolValue hotbarValue;
    private long it;
    private boolean I;

    public AutoArmor() {
        this.be = new AutoArmor$MinDelayValue(this, "MinDelay", 100, 0, 400);
        this.and = new AutoArmor$MaxDelayValue(this, "MaxDelay", 200, 0, 400);
        this.invOpenValue = new BoolValue("InvOpen", false);
        this.simulateInventoryValue = new BoolValue("SimulateInventory", true);
        this.noMoveValue = new BoolValue("NoMove", false);
        this.itemDelayValue = new IntegerValue("ItemDelay", 0, 0, 5000);
        this.hotbarValue = new BoolValue("Hotbar", true);
        this.I = false;
    }

    @EventTarget
    public void onRender3D(Render3DEvent render3DEvent) {
        if (!InventoryUtils.the.the(this.it)) {
            return;
        }
        if (MinecraftInstance.mc.getThePlayer() == null) return;
        if (MinecraftInstance.mc.getThePlayer().getOpenContainer() != null
                && MinecraftInstance.mc.getThePlayer().getOpenContainer().getWindowId() != 0)
            return;
        Map<Integer, List<ArmorStackCandidate>> map =
                IntStream.range(0, 36).filter(
                                intValue -> {
                                    AutoArmor armorForSlot = this;
                                    IItemStack iItemStack = MinecraftInstance.mc.getThePlayer().getInventory().getStackInSlot(intValue);
                                    if (iItemStack == null) return false;
                                    if (MinecraftInstance.classProvider.isItemArmor(iItemStack.getItem())) {
                                        if (intValue < 9) return true;

                                        IntegerValue integerValue = this.itemDelayValue;
                                        Integer integer = (Integer) ((Value) integerValue).get();
                                        if (System.currentTimeMillis() - iItemStack.getItemDelay()
                                                >= (long) ((Number) integer).intValue())
                                            return true;
                                    }
                                    return false;
                                }).mapToObj(
                                intValue2 ->
                                        new ArmorStackCandidate(MinecraftInstance.mc.getThePlayer().getInventory().getStackInSlot(intValue2), intValue2)).collect(Collectors.groupingBy(ArmorStackCandidate::the));
        ArmorStackCandidate[] matterArray = new ArmorStackCandidate[4];
        Iterator iterator2 = map.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry entry = (Map.Entry) iterator2.next();
            Integer key = (Integer) entry.getKey();
            Optional<ArmorStackCandidate> optional = ((List<ArmorStackCandidate>) entry.getValue()).stream().max(the);
            ArmorStackCandidate t = null;
            matterArray[((Number) key).intValue()] = optional.orElse(t);
        }
        int index = 0;
        while (true) {
            ArmorStackCandidate matter2;
            ArmorStackCandidate matter3;
            int intValue3;
            ArmorStackCandidate matter4;
            if (index >= 4) {
                this.I = false;
                return;
            }
            matter4 = matterArray[index];
            if ((matter4 != null)) {
                intValue3 = 3 - index;
                if (!(ItemStackUtils.be((matter3 = new ArmorStackCandidate(MinecraftInstance.mc.getThePlayer().getInventory().armorItemInSlot(intValue3), -1)).and()))) {
                    ArmorStackCandidate matter6 = matter3;
                    if ((MinecraftInstance.classProvider.isItemArmor(matter6.and().getItem()))) {
                        int intValue4 = the.the(matter3, matter4);
                        if ((intValue4 >= 0)) {
                            if ((intValue4 < 0)) {

                                intValue4 = -1;

                                if (!ItemStackUtils.be(matter3.and())
                                        && this.the(8 - (3 - intValue3), true)) {
                                    this.I = true;
                                    return;
                                }
                                if (ItemStackUtils.be(MinecraftInstance.mc.getThePlayer().getInventory().armorItemInSlot(intValue3))
                                        && this.the((matter2 = matter4).be(), false)) {
                                    this.I = true;
                                    return;
                                }
                            }
                        } else {

                            if (!ItemStackUtils.be(matter3.and())
                                    && this.the(8 - (3 - intValue3), true)) {
                                this.I = true;
                                return;
                            }
                            if (ItemStackUtils.be(MinecraftInstance.mc.getThePlayer().getInventory().armorItemInSlot(intValue3))
                                    && this.the((matter2 = matter4).be(), false)) {
                                this.I = true;
                                return;
                            }
                        }
                    } else {

                        if (!ItemStackUtils.be(matter3.and())
                                && this.the(8 - (3 - intValue3), true)) {
                            this.I = true;
                            return;
                        }
                        if (ItemStackUtils.be(MinecraftInstance.mc.getThePlayer().getInventory().armorItemInSlot(intValue3))
                                && this.the((matter2 = matter4).be(), false)) {
                            this.I = true;
                            return;
                        }
                    }
                } else {

                    if (!ItemStackUtils.be(matter3.and()) && this.the(8 - (3 - intValue3), true)) {
                        this.I = true;
                        return;
                    }
                    if (ItemStackUtils.be(MinecraftInstance.mc.getThePlayer().getInventory().armorItemInSlot(intValue3))
                            && this.the((matter2 = matter4).be(), false)) {
                        this.I = true;
                        return;
                    }
                }
            }
            ++index;
        }
    }

    public boolean the() {
        return !(((Module) this).getState() && !this.I);
    }

    private boolean the(int intValue, boolean flag) {
        int intValue2;

        int intValue3;
        int windowId;
        IPlayerControllerMP iPlayerControllerMP;
        int intValue4;
        boolean flag2;
        intValue4 = 4;
        if (!flag
                && intValue < 9
                && ((Boolean) ((Value) this.hotbarValue).get()).booleanValue()
                && !MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue));
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            CrossVersionUtilsKt.createUseItemPacket(MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getStack(), WEnumHand.MAIN_HAND));
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketHeldItemChange(MinecraftInstance.mc.getThePlayer().getInventory().getCurrentItem()));

            Integer intValue5 = (Integer) ((Value) this.be).get();

            Integer intValue6 = (Integer) ((Value) this.and).get();

            this.it = DualClockTimer.the(((Number) intValue5).intValue(), ((Number) intValue6).intValue());
            return true;
        }
        if (((Boolean) ((Value) this.noMoveValue).get()).booleanValue() && MovementUtils.of()) {
            return false;
        }
        if (((Boolean) ((Value) this.invOpenValue).get()).booleanValue()
                && !MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())) {
            return false;
        }
        if (intValue == -1) {
            return false;
        }
        intValue2 =
                ((Boolean) ((Value) this.simulateInventoryValue).get()).booleanValue()
                                && !MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())
                        ? 1
                        : 0;
        if (intValue2 != 0) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(CrossVersionUtilsKt.createOpenInventoryPacket());
        }
        if (flag2 = flag) {
            for (IItemStack iItemStack :
                    MinecraftInstance.mc.getThePlayer().getInventory().getMainInventory()) {
                if (!ItemStackUtils.be(iItemStack)) {
                    continue;
                }
                flag2 = false;
                break;
            }
        }
        if (!flag2) {

            iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
            windowId = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getWindowId();
            if (!flag && intValue < 9) {
                intValue3 = intValue + 36;

            } else {
                intValue3 = intValue;
            }

            iPlayerControllerMP.windowClick(windowId, intValue3, 0, 1, MinecraftInstance.mc.getThePlayer());

        } else {
            MinecraftInstance.mc.getPlayerController().windowClick(
                            MinecraftInstance.mc.getThePlayer().getInventoryContainer().getWindowId(),
                            intValue,
                            1,
                            intValue4,
                            MinecraftInstance.mc.getThePlayer());
        }

        Integer intValue7 = (Integer) ((Value) this.be).get();

        Integer intValue8 = (Integer) ((Value) this.and).get();

        this.it = DualClockTimer.the(((Number) intValue7).intValue(), ((Number) intValue8).intValue());
        if (intValue2 == 0) {
            return true;
        }
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
        return true;
    }

    public static IntegerValue the(AutoArmor autoArmor) {
        return autoArmor.and;
    }

    public static IntegerValue be(AutoArmor autoArmor) {
        return autoArmor.be;
    }

    static {
        the = new ArmorComparator();
    }
}
