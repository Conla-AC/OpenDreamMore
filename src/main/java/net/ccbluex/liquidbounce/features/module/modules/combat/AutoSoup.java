package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging.WAction;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos.Companion;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "AutoSoup",
        description = "Makes you automatically eat soup whenever your health is low.",
        category = ModuleCategory.COMBAT)
public final class AutoSoup extends Module {
    private final FloatValue healthValue;
    private final IntegerValue delayValue;
    private final BoolValue openInvValue;
    private final BoolValue simulateInventoryValue;
    private final ListValue bowlValue;
    private final Stopwatch in;

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(((Number) ((Value) this.healthValue).get()).floatValue());
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        int stackSize;

        byte byteValue = 36;
        Stopwatch stopwatch = this.in;

        long longValue = ((Number) this.delayValue.get()).intValue();

        if (stopwatch.the(longValue)) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player != null) {
                int intValue = InventoryUtils.the(byteValue, 45, MinecraftInstance.classProvider.getItemEnum(ItemType.MUSHROOM_STEW));

                if (player.getHealth() <= ((Number) this.healthValue.get()).floatValue()
                        && intValue != -1) {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue - byteValue));
                    IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
                    player.getInventory().getStackInSlot(intValue);
                    WEnumHand wEnumHand = WEnumHand.MAIN_HAND;

                    IPacket packet = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
                    netHandler.addToSendQueue(packet);

                    if (StringsKt__StringsJVMKt.equals((String) this.bowlValue.get(), "Drop", true)) {
                        IINetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler();
                        Companion Companion2 = WBlockPos.Companion;
                        netHandler2.addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                        WAction.DROP_ITEM,
                                        Companion2.getORIGIN(),
                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                    }

                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(player.getInventory().getCurrentItem()));

                    this.in.the();
                    return;
                }

                int intValue2 = InventoryUtils.the(byteValue, 45, MinecraftInstance.classProvider.getItemEnum(ItemType.BOWL));

                if (StringsKt__StringsJVMKt.equals((String) this.bowlValue.get(), "Move", true)
                        && intValue2 != -1) {
                    if ((Boolean) this.openInvValue.get()
                            && !MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())) {
                        return;
                    }

                    boolean flag = false;
                    int intValue3 = 9;

                    for (byte byteValue2 = byteValue; intValue3 <= byteValue2; intValue3++) {
                        IItemStack itemStack2 = player.getInventory().getStackInSlot(intValue3);
                        if (itemStack2 == null) {
                            flag = true;
                            break;
                        }

                        if (Intrinsics.areEqual(itemStack2.getItem(), MinecraftInstance.classProvider.getItemEnum(ItemType.BOWL))) {
                            stackSize = itemStack2.getStackSize();

                            if (stackSize < 64) {
                                flag = true;
                                break;
                            }
                        }
                    }

                    if (flag) {
                        boolean flag2;

                        if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())
                                && (Boolean) this.simulateInventoryValue.get()) {
                            flag2 = true;
                        } else {
                            flag2 = false;
                        }

                        if (flag2) {
                            IINetHandlerPlayClient netHandler3 = MinecraftInstance.mc.getNetHandler();

                            IClassProvider classProvider = WrapperImpl.INSTANCE.getClassProvider();

                            IEntityPlayerSP player2 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                            if (player2 == null) {
                                Intrinsics.throwNpe();
                            }

                            IPacket packet2 = classProvider.createCPacketEntityAction(player2, ICPacketEntityAction.WAction.OPEN_INVENTORY);
                            netHandler3.addToSendQueue(packet2);
                        }

                        MinecraftInstance.mc.getPlayerController().windowClick(0, intValue2, 0, 1, player);
                    }
                }

                int intValue4 = InventoryUtils.the(9, byteValue, MinecraftInstance.classProvider.getItemEnum(ItemType.MUSHROOM_STEW));
                if (intValue4 != -1 && InventoryUtils.the()) {
                    if ((Boolean) this.openInvValue.get()
                            && !MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())) {
                        return;
                    }

                    boolean flag3;

                    if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())
                            && (Boolean) this.simulateInventoryValue.get()) {
                        flag3 = true;
                    } else {
                        flag3 = false;
                    }

                    if (flag3) {
                        IINetHandlerPlayClient netHandler4 = MinecraftInstance.mc.getNetHandler();

                        IClassProvider classProvider2 = WrapperImpl.INSTANCE.getClassProvider();

                        IEntityPlayerSP player3 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                        if (player3 == null) {
                            Intrinsics.throwNpe();
                        }

                        IPacket packet3 = classProvider2.createCPacketEntityAction(player3, ICPacketEntityAction.WAction.OPEN_INVENTORY);
                        netHandler4.addToSendQueue(packet3);
                    }

                    MinecraftInstance.mc.getPlayerController().windowClick(0, intValue4, 0, 1, player);

                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());

                    this.in.the();
                }
            }
        }
    }

    public AutoSoup() {
        this.healthValue = new FloatValue("Health", 15.0F, 0.0f, 20.0F);
        this.delayValue = new IntegerValue("Delay", 150, 0, 500);
        this.openInvValue = new BoolValue("OpenInv", false);
        this.simulateInventoryValue = new BoolValue("SimulateInventory", true);
        String[] stringArray = new String[] {"Drop", "Move", "Stay"};

        this.bowlValue = new ListValue("Bowl", stringArray, "Drop");
        this.in = new Stopwatch();
    }
}
