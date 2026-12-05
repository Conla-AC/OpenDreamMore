package net.ccbluex.liquidbounce.features.module.modules.player;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnchantmentType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction.WAction;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.ArmorStackCandidate;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoArmor;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.item.ItemAxePredicate;
import net.ccbluex.liquidbounce.utils.item.ItemPickaxePredicate;
import net.ccbluex.liquidbounce.utils.item.ItemStackUtils;
import net.ccbluex.liquidbounce.utils.item.ItemSwordPredicate;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "InventoryCleaner",
        description = "Automatically throws away useless items.",
        category = ModuleCategory.PLAYER)
public final class InventoryCleaner extends Module {
    private final IntegerValue the;
    private final IntegerValue be;
    private final BoolValue invOpenValue;
    private final BoolValue simulateInventoryValue;
    private final BoolValue noMoveValue;
    private final BoolValue ignoreVehiclesValue;
    private final BoolValue hotbarValue;
    private final BoolValue randomSlotValue;
    private final BoolValue sortValue;
    private final IntegerValue itemDelayValue;
    private final String[] items;
    private final ListValue sortSlot1Value;
    private final ListValue sortSlot2Value;
    private final ListValue sortSlot3Value;
    private final ListValue sortSlot4Value;
    private final ListValue sortSlot5Value;
    private final ListValue sortSlot6Value;
    private final ListValue sortSlot7Value;
    private final ListValue sortSlot8Value;
    private final ListValue sortSlot9Value;
    private long delay;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            long delay = this.delay;

            if (InventoryUtils.the.the(delay)) {
                if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())
                        && (Boolean) this.invOpenValue.get()) {
                    return;
                }

                if (!(Boolean) this.noMoveValue.get() || !MovementUtils.of()) {
                    if (player.getOpenContainer() != null) {
                        IContainer openContainer = player.getOpenContainer();
                        if (openContainer == null) {
                            Intrinsics.throwNpe();
                        }

                        if (openContainer.getWindowId() != 0) {
                            return;
                        }
                    }

                    Module autoArmorModule = LiquidBounce.INSTANCE.getModuleManager().getModule(AutoArmor.class);
                    if (autoArmorModule == null) {
                        throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.AutoArmor");
                    }

                    if (!((AutoArmor) autoArmorModule).the()) {
                        if ((Boolean) this.sortValue.get()) {
                            this.the();
                        }

                        while (true) {
                            long delay2 = this.delay;

                            if (!InventoryUtils.the.the(delay2)) {
                                break;
                            }

                            Boolean hotbar = (Boolean) this.hotbarValue.get();
                            byte byteValue;
                            if (!hotbar) {

                                byteValue = 36;
                            } else {
                                byteValue = 45;
                            }

                            Map entries = this.items(9, byteValue);

                            Map entries2 = new LinkedHashMap();

                            for (Entry entry : (Set<Entry>) entries.entrySet()) {
                                if (!this.isUseful((IItemStack) entry.getValue(), ((Number) entry.getKey()).intValue())) {
                                    entries2.put(entry.getKey(), entry.getValue());
                                }
                            }

                            List valueList = CollectionsKt___CollectionsKt.toMutableList(entries2.keySet());

                            if ((Boolean) this.randomSlotValue.get()) {

                                Collections.shuffle(valueList);
                            }

                            Integer intValue = (Integer) CollectionsKt___CollectionsKt.firstOrNull(valueList);
                            if (intValue == null) {
                                break;
                            }

                            int intValue2;
                            boolean flag;

                            intValue2 = intValue.intValue();
                            if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())
                                    && (Boolean) this.simulateInventoryValue.get()) {
                                flag = true;
                            } else {
                                flag = false;
                            }

                            if (flag) {
                                IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();

                                IClassProvider classProvider = WrapperImpl.INSTANCE.getClassProvider();

                                IEntityPlayerSP player2 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                                if (player2 == null) {
                                    Intrinsics.throwNpe();
                                }

                                IPacket packet = classProvider.createCPacketEntityAction(player2, WAction.OPEN_INVENTORY);
                                netHandler.addToSendQueue(packet);
                            }

                            IPlayerControllerMP playerController = MinecraftInstance.mc.getPlayerController();
                            IContainer openContainer2 = player.getOpenContainer();
                            if (openContainer2 == null) {
                                Intrinsics.throwNpe();
                            }

                            playerController.windowClick(openContainer2.getWindowId(), intValue2, 1, 4, player);

                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());

                            this.delay = DualClockTimer.the(((Number) this.be.get()).intValue(), ((Number) this.the.get()).intValue());
                        }

                        return;
                    }
                }
            }
        }
    }

    public final boolean isUseful(@NotNull final IItemStack second, final int n) {
        Intrinsics.checkParameterIsNotNull(second, "");
        try {
            final IItem item = second.getItem();
            if (!MinecraftInstance.classProvider.isItemSword(item)
                    && !MinecraftInstance.classProvider.isItemTool(item)) {
                if (!MinecraftInstance.classProvider.isItemBow(item)) {
                    if (!MinecraftInstance.classProvider.isItemArmor(item)) {
                        if (!Intrinsics.areEqual(second.getUnlocalizedName(), "item.compass")) {
                            if (!MinecraftInstance.classProvider.isItemFood(item)
                                    && !Intrinsics.areEqual(second.getUnlocalizedName(), "item.arrow")
                                    && (!MinecraftInstance.classProvider.isItemBlock(item)
                                            || StringsKt__StringsKt.contains(second.getUnlocalizedName(), "flower", false))
                                    && !MinecraftInstance.classProvider.isItemBed(item)
                                    && !Intrinsics.areEqual(second.getUnlocalizedName(), "item.diamond")
                                    && !Intrinsics.areEqual(second.getUnlocalizedName(), "item.ingotIron")
                                    && !MinecraftInstance.classProvider.isItemPotion(item)
                                    && !MinecraftInstance.classProvider.isItemEnderPearl(item)
                                    && !MinecraftInstance.classProvider.isItemEnchantedBook(item)) {
                                if (!MinecraftInstance.classProvider.isItemBucket(item)) {
                                    if (!Intrinsics.areEqual(second.getUnlocalizedName(), "item.stick")) {
                                        if (this.ignoreVehiclesValue.get()) {
                                            if (MinecraftInstance.classProvider.isItemBoat(item)) {
                                                return true;
                                            }
                                            if (MinecraftInstance.classProvider.isItemMinecart(item)) {
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                }
                            }
                            return true;
                        }
                        final Map items = this.items(0, 45);
                        if (!items.isEmpty()) {
                            final Iterator iterator = items.entrySet().iterator();
                            while (iterator.hasNext()) {
                                final IItemStack second2 = ((Entry<?, IItemStack>) iterator.next()).getValue();
                                if (!(Intrinsics.areEqual(second, second2) ^ true)
                                        || !Intrinsics.areEqual(second2.getUnlocalizedName(), "item.compass")) {
                                    continue;
                                }
                                return false;
                            }
                            return true;
                        }
                        return true;
                    } else {
                        final ArmorStackCandidate matter = new ArmorStackCandidate(second, n);
                        final Map the = the(this, 0, 0, 3, null);
                        if (the.isEmpty()) {
                            return true;
                        }
                        for (final Entry<Number, IItemStack> entry :
                                (Set<Entry<Number, IItemStack>>) (Set<?>) the.entrySet()) {
                            final int intValue = entry.getKey().intValue();
                            final IItemStack first = entry.getValue();
                            boolean b2 = false;

                            if (Intrinsics.areEqual(first, second) ^ true
                                    && MinecraftInstance.classProvider.isItemArmor(first.getItem())) {
                                final ArmorStackCandidate matter2 = new ArmorStackCandidate(first, intValue);
                                if (matter2.the() != matter.the()) {
                                    b2 = false;

                                } else {
                                    b2 = AutoArmor.the.the(matter, matter2) <= 0;
                                }
                            } else {
                                b2 = false;
                            }

                            if (!b2) {
                                continue;
                            }
                            return false;
                        }
                        return true;
                    }
                }

                final int the3 = ItemStackUtils.the(second, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER));
                final Map the4 = the(this, 0, 0, 3, null);
                if (!the4.isEmpty()) {
                    final Iterator iterator3 = the4.entrySet().iterator();
                    while (iterator3.hasNext()) {
                        final IItemStack second3 = ((Entry<?, IItemStack>) iterator3.next()).getValue();
                        boolean b3 = false;

                        if (Intrinsics.areEqual(second, second3) ^ true
                                && MinecraftInstance.classProvider.isItemBow(second3.getItem())
                                && the3
                                        < ItemStackUtils.the(second3, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER))) {
                            b3 = true;
                        } else {
                            b3 = false;
                        }

                        if (!b3) {
                            continue;
                        }
                        return false;
                    }
                    return true;
                }
                return true;
            }
            final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
            if (thePlayer == null) {
                return true;
            }

            if (n >= 36) {
                final Integer betterItem = this.findBetterItem(n - 36, thePlayer.getInventory().getStackInSlot(n - 36));
                final int intValue2 = n - 36;
                if (betterItem != null && betterItem.intValue() == intValue2) {
                    return true;
                }
            }
            for (int i = 0; i <= 8; i += 36, i -= 35) {
                if (!(StringsKt__StringsJVMKt.equals(this.type(i), "sword", true)
                                && MinecraftInstance.classProvider.isItemSword(item)
                        || StringsKt__StringsJVMKt.equals(this.type(i), "pickaxe", true)
                                && MinecraftInstance.classProvider.isItemPickaxe(item))) {
                    if (!StringsKt__StringsJVMKt.equals(this.type(i), "axe", true)) {
                        continue;
                    }
                    if (!MinecraftInstance.classProvider.isItemAxe(item)) {
                        continue;
                    }
                }
                if (this.findBetterItem(i, thePlayer.getInventory().getStackInSlot(i)) == null) {
                    return true;
                }
            }
            final IAttributeModifier attributeModifier =
                    CollectionsKt___CollectionsKt.firstOrNull((Iterable<? extends IAttributeModifier>) second.getAttributeModifier("generic.attackDamage"));
            final double doubleValue =
                    ((attributeModifier != null) ? attributeModifier.getAmount() : 0.0)
                            + 1.25D
                                    * ItemStackUtils.the(second, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS));
            final Map items2 = this.items(0, 45);
            boolean b;
            if (!items2.isEmpty()) {
                final Iterator iterator4 = items2.entrySet().iterator();
                while (iterator4.hasNext()) {
                    final IItemStack first2 = ((Entry<?, IItemStack>) iterator4.next()).getValue();
                    boolean b4 = false;

                    if (Intrinsics.areEqual(first2, second) ^ true
                            && Intrinsics.areEqual(first2.getClass(), second.getClass())) {
                        final IAttributeModifier attributeModifier2 =
                                CollectionsKt___CollectionsKt.firstOrNull((Iterable<? extends IAttributeModifier>) first2.getAttributeModifier("generic.attackDamage"));
                        if (doubleValue
                                < ((attributeModifier2 != null)
                                                ? attributeModifier2.getAmount()
                                                : 0.0)
                                        + 1.25D
                                                * ItemStackUtils.the(first2, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS))) {
                            b4 = true;

                        } else {
                            b4 = false;
                        }
                    } else {
                        b4 = false;
                    }

                    if (!b4) {
                        continue;
                    }
                    b = false;
                    return b;
                }
                b = true;
            } else {
                b = true;
            }
            return b;
        } catch (final Exception ex) {
            ClientUtils.getLogger().error("(InventoryCleaner) Failed to check item: " + second.getUnlocalizedName() + '.', ex);
            return true;
        }
    }

    private final void the() {
        int intValue = 0;

        for (byte byteValue = 8; intValue <= byteValue; intValue++) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                return;
            }

            Integer intValue2 = this.findBetterItem(intValue, player.getInventory().getStackInSlot(intValue));
            if (intValue2 != null) {
                int intValue3 = intValue2.intValue();
                if (intValue3 != intValue) {
                    boolean flag;

                    if (!(!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())
                            && (Boolean) this.simulateInventoryValue.get())) {
                        flag = false;
                    } else {

                        flag = true;
                    }

                    if (flag) {
                        IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();

                        IClassProvider classProvider = WrapperImpl.INSTANCE.getClassProvider();

                        IEntityPlayerSP player2 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        IPacket packet = classProvider.createCPacketEntityAction(player2, WAction.OPEN_INVENTORY);
                        netHandler.addToSendQueue(packet);
                    }

                    IPlayerControllerMP playerController = MinecraftInstance.mc.getPlayerController();

                    int intValue4;
                    if (intValue3 < 9) {
                        intValue4 = intValue3 + 36;
                    } else {
                        intValue4 = intValue3;
                    }

                    playerController.windowClick(0, intValue4, intValue, 2, player);

                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());

                    this.delay = DualClockTimer.the(((Number) this.be.get()).intValue(), ((Number) this.the.get()).intValue());
                    break;
                }
            }
        }
    }

    private final Integer findBetterItem(int intValue, IItemStack iItemStack) {
        String text;

        byte byteValue = -1;
        String text2 = this.type(intValue);
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            if (text2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            text = text2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            String text3 = text;
            int intValue2 = text3.hashCode();

            switch (intValue2) {
                case -1253135533:
                    if (!text3.equals("gapple")) {
                        return null;
                    } else {
                        Iterable mainInventory = player.getInventory().getMainInventory();

                        int intValue3 = 0;

                        for (Object value : mainInventory) {
                            int intValue4 = intValue3++;

                            if (intValue4 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }

                            IItemStack itemStack = (IItemStack) value;

                            if (itemStack != null) {
                                IItem item = itemStack.getItem();
                                if (item == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (MinecraftInstance.classProvider.isItemAppleGold(item)
                                        && !StringsKt__StringsJVMKt.equals(this.type(intValue4), "Gapple", true)) {
                                    return (!(ItemStackUtils.be(iItemStack)
                                                    || !MinecraftInstance.classProvider.isItemAppleGold(iItemStack != null ? iItemStack.getItem() : null)))
                                            ? null
                                            : intValue4;
                                }
                            }
                        }

                        return null;
                    }
                case -578028723:
                    if (!text3.equals("pickaxe")) {
                        return null;
                    }
                    break;
                case 106540102:
                    if (!text3.equals("pearl")) {
                        return null;
                    } else {
                        Iterable mainInventory2 = player.getInventory().getMainInventory();

                        int intValue5 = 0;

                        for (Object value2 : mainInventory2) {
                            int intValue6 = intValue5;
                            intValue5++;

                            if (intValue6 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }

                            IItemStack itemStack2 = (IItemStack) value2;

                            if (itemStack2 != null) {
                                IItem item2 = itemStack2.getItem();
                                if (MinecraftInstance.classProvider.isItemEnderPearl(item2)
                                        && !StringsKt__StringsJVMKt.equals(this.type(intValue6), "Pearl", true)) {
                                    return !(ItemStackUtils.be(iItemStack)
                                                    || !MinecraftInstance.classProvider.isItemEnderPearl(iItemStack != null ? iItemStack.getItem() : null))
                                            ? null
                                            : intValue6;
                                }
                            }
                        }

                        return null;
                    }
                case 109860349:
                    if (!text3.equals("sword")) {
                        return null;
                    }
                    break;
                case 112903447:
                    if (text3.equals("water")) {
                        Iterable mainInventory3 = player.getInventory().getMainInventory();

                        int intValue7 = 0;
                        Iterator iterator = mainInventory3.iterator();

                        while (true) {
                            if (!iterator.hasNext()) {
                                return null;
                            }

                            Object value3 = iterator.next();
                            int intValue8 = intValue7++;

                            if (intValue8 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }

                            IItemStack itemStack3 = (IItemStack) value3;

                            if (itemStack3 != null) {
                                IItem item3 = itemStack3.getItem();
                                if (item3 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (MinecraftInstance.classProvider.isItemBucket(item3)
                                        && Intrinsics.areEqual(item3.asItemBucket().isFull(), MinecraftInstance.classProvider.getBlockEnum(BlockType.FLOWING_WATER))
                                        && !StringsKt__StringsJVMKt.equals(this.type(intValue8), "Water", true)) {
                                    return !(ItemStackUtils.be(iItemStack)
                                                    || !MinecraftInstance.classProvider.isItemBucket(item3)
                                                    || !Intrinsics.areEqual(item3.asItemBucket().isFull(), MinecraftInstance.classProvider.getBlockEnum(BlockType.FLOWING_WATER)))
                                            ? null
                                            : intValue8;
                                }
                            }
                        }
                    }

                    return null;
                case 93832333:
                    if (!text3.equals("block")) {
                        return null;
                    } else {
                        Iterable mainInventory4 = player.getInventory().getMainInventory();

                        int intValue9 = 0;

                        for (Object value4 : mainInventory4) {
                            int intValue10 = intValue9++;

                            if (intValue10 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }

                            IItemStack itemStack4 = (IItemStack) value4;

                            if (itemStack4 != null) {
                                IItem item4 = itemStack4.getItem();
                                if (item4 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (MinecraftInstance.classProvider.isItemBlock(item4)
                                        && !InventoryUtils.be.contains(item4.asItemBlock().getBlock())
                                        && !StringsKt__StringsJVMKt.equals(this.type(intValue10), "Block", true)) {
                                    return !(ItemStackUtils.be(iItemStack) || !MinecraftInstance.classProvider.isItemBlock(item4)) ? null : intValue10;
                                }
                            }
                        }

                        return null;
                    }
                case 97738:
                    if (text3.equals("bow")) {
                        int intValue11 = !MinecraftInstance.classProvider.isItemBow(iItemStack != null ? iItemStack.getItem() : null) ? byteValue : intValue;
                        int intValue12 = intValue11 != byteValue ? ItemStackUtils.the(iItemStack, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER)) : 0;
                        Iterable mainInventory5 = player.getInventory().getMainInventory();

                        int intValue13 = 0;

                        for (Object value5 : mainInventory5) {
                            int intValue14 = intValue13++;

                            if (intValue14 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }

                            IItemStack itemStack5 = (IItemStack) value5;

                            if (MinecraftInstance.classProvider.isItemBow(itemStack5 != null ? itemStack5.getItem() : null)
                                    && !StringsKt__StringsJVMKt.equals(this.type(intValue14), text2, true)) {
                                if (intValue11 == byteValue) {
                                    intValue11 = intValue14;
                                } else {
                                    int intValue15 = ItemStackUtils.the(itemStack5, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER));
                                    if (ItemStackUtils.the(itemStack5, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER))
                                            > intValue12) {
                                        intValue11 = intValue14;
                                        intValue12 = intValue15;
                                    }
                                }
                            }
                        }

                        return intValue11 != byteValue ? intValue11 : null;
                    }

                    return null;
                case 97038:
                    if (!text3.equals("axe")) {
                        return null;
                    }
                    break;
                case 3148894:
                    if (text3.equals("food")) {
                        Iterable mainInventory6 = player.getInventory().getMainInventory();

                        int intValue16 = 0;

                        for (Object value6 : mainInventory6) {
                            int intValue17 = intValue16++;

                            if (intValue17 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }

                            IItemStack itemStack6 = (IItemStack) value6;

                            if (itemStack6 != null) {
                                IItem item5 = itemStack6.getItem();
                                if (MinecraftInstance.classProvider.isItemFood(item5)
                                        && !MinecraftInstance.classProvider.isItemAppleGold(item5)
                                        && !StringsKt__StringsJVMKt.equals(this.type(intValue17), "Food", true)) {
                                    boolean flag;

                                    if (!ItemStackUtils.be(iItemStack)
                                            && MinecraftInstance.classProvider.isItemFood(item5)) {
                                        flag = false;
                                    } else {
                                        flag = true;
                                    }

                                    return !flag ? null : intValue17;
                                }
                            }
                        }
                    }

                    return null;
                default:
                    return null;
            }

            Function1 function1;

            if (!StringsKt__StringsJVMKt.equals(text2, "Sword", true)) {
                if (!StringsKt__StringsJVMKt.equals(text2, "Pickaxe", true)) {
                    if (!StringsKt__StringsJVMKt.equals(text2, "Axe", true)) {
                        return null;
                    }
                    function1 = ItemAxePredicate.the;

                } else {
                    function1 = ItemPickaxePredicate.the;
                }
            } else {

                function1 = ItemSwordPredicate.the;
            }

            Function1 function12 = function1;

            int intValue18 = !((Boolean) function12.invoke(iItemStack != null ? iItemStack.getItem() : null)) ? byteValue : intValue;
            Iterable mainInventory7 = player.getInventory().getMainInventory();

            int intValue19 = 0;

            for (Object value7 : mainInventory7) {
                int intValue20 = intValue19++;

                if (intValue20 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }

                IItemStack itemStack7 = (IItemStack) value7;

                if (itemStack7 != null
                        && (Boolean) function12.invoke(itemStack7.getItem())
                        && !StringsKt__StringsJVMKt.equals(this.type(intValue20), text2, true)) {
                    if (intValue18 == byteValue) {
                        intValue18 = intValue20;
                    } else {
                        IAttributeModifier attributeModifier = CollectionsKt___CollectionsKt.firstOrNull(itemStack7.getAttributeModifier("generic.attackDamage"));
                        double doubleValue =
                                (attributeModifier != null ? attributeModifier.getAmount() : 0.0)
                                        + 1.25D
                                                * ItemStackUtils.the(itemStack7, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS));
                        IItemStack itemStack8 = player.getInventory().getStackInSlot(intValue18);
                        if (itemStack8 != null) {
                            IAttributeModifier attributeModifier2 = CollectionsKt___CollectionsKt.firstOrNull(itemStack8.getAttributeModifier("generic.attackDamage"));

                            if ((attributeModifier2 != null ? attributeModifier2.getAmount() : 0.0)
                                            + 1.25D
                                                    * ItemStackUtils.the(itemStack8, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS))
                                    < doubleValue) {
                                intValue18 = intValue20;
                            }
                        }
                    }
                }
            }

            return intValue18 == byteValue && intValue18 != intValue ? null : intValue18;
        }

        return null;
    }

    private final Map items(int intValue, int intValue2) {
        Map entries = new LinkedHashMap();
        int intValue3 = intValue2 - 1;

        if (intValue3 >= intValue) {
            while (true) {
                IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                if (player != null) {
                    IContainer inventoryContainer = player.getInventoryContainer();
                    if (inventoryContainer != null) {
                        ISlot slot = inventoryContainer.getSlot(intValue3);
                        if (slot != null) {
                            IItemStack itemStack = slot.getStack();
                            if (itemStack != null
                                    && !ItemStackUtils.be(itemStack)
                                    && (36 > intValue3
                                            || 44 < intValue3
                                            || !StringsKt__StringsJVMKt.equals(this.type(intValue3), "Ignore", true))
                                    && System.currentTimeMillis() - itemStack.getItemDelay()
                                            >= ((Number) this.itemDelayValue.get()).longValue()) {
                                entries.put(intValue3, itemStack);
                            }
                        }
                    }
                }

                if (intValue3 == intValue) {
                    break;
                }

                intValue3--;
            }
        }

        return entries;
    }

    static Map the(
            InventoryCleaner inventoryCleaner,
            int intValue,
            int intValue2,
            int intValue3,
            Object value) {
        if ((intValue3 & 1) != 0) {
            intValue = 0;
        }
        if ((intValue3 & 2) == 0) {
            return inventoryCleaner.items(intValue, intValue2);
        }
        intValue2 = 45;
        return inventoryCleaner.items(intValue, intValue2);
    }

    private final String type(int intValue) {
        String text;

        switch (intValue) {
            case 6:
                {
                    text = (String) ((Value) this.sortSlot7Value).get();
                    return text;
                }
            case 7:
                {
                    text = (String) ((Value) this.sortSlot8Value).get();
                    return text;
                }
            case 8:
                {
                    text = (String) ((Value) this.sortSlot9Value).get();
                    return text;
                }
            default:
                {
                    return "";
                }
            case 0:
                {
                    text = (String) ((Value) this.sortSlot1Value).get();
                    return text;
                }
            case 1:
                {
                    text = (String) ((Value) this.sortSlot2Value).get();
                    return text;
                }
            case 2:
                {
                    text = (String) ((Value) this.sortSlot3Value).get();
                    return text;
                }
            case 3:
                {
                    text = (String) ((Value) this.sortSlot4Value).get();
                    return text;
                }
            case 4:
                {
                    text = (String) ((Value) this.sortSlot5Value).get();
                    return text;
                }
            case 5:
        }

        text = (String) ((Value) this.sortSlot6Value).get();
        return text;
    }

    public InventoryCleaner() {
        this.the = new InventoryCleaner$MaxDelayValue(this, "MaxDelay", 600, 0, 1000);
        this.be = new InventoryCleaner$MinDelayValue(this, "MinDelay", 400, 0, 1000);
        this.invOpenValue = new BoolValue("InvOpen", false);
        this.simulateInventoryValue = new BoolValue("SimulateInventory", true);
        this.noMoveValue = new BoolValue("NoMove", false);
        this.ignoreVehiclesValue = new BoolValue("IgnoreVehicles", false);
        this.hotbarValue = new BoolValue("Hotbar", true);
        this.randomSlotValue = new BoolValue("RandomSlot", false);
        this.sortValue = new BoolValue("Sort", true);
        this.itemDelayValue = new IntegerValue("ItemDelay", 0, 0, 5000);

        this.items = new String[] { "None", "Ignore", "Sword", "Bow", "Pickaxe", "Axe", "Food", "Block", "Water", "Gapple", "Pearl" };

        this.sortSlot1Value = new ListValue("SortSlot-1", this.items, "Sword");

        this.sortSlot2Value = new ListValue("SortSlot-2", this.items, "Bow");

        this.sortSlot3Value = new ListValue("SortSlot-3", this.items, "Pickaxe");

        this.sortSlot4Value = new ListValue("SortSlot-4", this.items, "Axe");

        this.sortSlot5Value = new ListValue("SortSlot-5", this.items, "None");

        this.sortSlot6Value = new ListValue("SortSlot-6", this.items, "None");

        this.sortSlot7Value = new ListValue("SortSlot-7", this.items, "Food");

        this.sortSlot8Value = new ListValue("SortSlot-8", this.items, "Block");

        this.sortSlot9Value = new ListValue("SortSlot-9", this.items, "Block");
    }

    public static final IntegerValue the(InventoryCleaner inventoryCleaner) {
        return inventoryCleaner.be;
    }

    public static final IntegerValue be(InventoryCleaner inventoryCleaner) {
        return inventoryCleaner.the;
    }
}
