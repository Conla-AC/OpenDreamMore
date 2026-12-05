package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnchantmentType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity.WAction;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.item.ItemStackUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AutoWeapon",
        description = "Automatically selects the best weapon in your hotbar.",
        category = ModuleCategory.COMBAT)
public final class AutoWeapon extends Module {
    private final BoolValue spoofItemValue;
    private final IntegerValue spoofTicksValue;
    private boolean attackEnemy;
    private int spoofedSlot;

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkParameterIsNotNull(attackEvent, "");

        this.attackEnemy = true;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        if (MinecraftInstance.classProvider.isCPacketUseEntity(packetEvent.getPacket())) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player != null) {
                ICPacketUseEntity icPacketUseEntity = packetEvent.getPacket().asCPacketUseEntity();
                if (icPacketUseEntity.getAction() == WAction.ATTACK) {
                    if (!this.attackEnemy && !this.attackEnemy) {
                        return;
                    }

                    this.attackEnemy = false;
                    byte byteValue = 0;

                    Iterable iterable = new IntRange(byteValue, 8);

                    ArrayList valueList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));

                    Iterator iterator = iterable.iterator();

                    while (iterator.hasNext()) {
                        int intValue = ((IntIterator) iterator).nextInt();

                        Pair pair = new Pair<>(intValue, player.getInventory().getStackInSlot(intValue));
                        valueList.add(pair);
                    }

                    ArrayList valueList2 = valueList;

                    valueList = new ArrayList();

                    iterator = valueList2.iterator();

                    while (true) {
                        if (!iterator.hasNext()) {
                            Iterator iterator2 = valueList.iterator();
                            Pair selectedPair;
                            if (!iterator2.hasNext()) {
                                selectedPair = null;
                            } else {
                                Object firstCandidateObject = iterator2.next();
                                if (!iterator2.hasNext()) {
                                    selectedPair = (Pair) firstCandidateObject;
                                } else {
                                    Pair bestPair = (Pair) firstCandidateObject;
                                    IItemStack bestStack = (IItemStack) bestPair.getSecond();
                                    if (bestStack == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double bestDamage =
                                            CollectionsKt___CollectionsKt.first(bestStack.getAttributeModifier("generic.attackDamage")).getAmount()
                                                    + 1.25D
                                                            * ItemStackUtils.the(
                                                                    (IItemStack)
                                                                            bestPair.getSecond(),
                                                                    MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS));

                                    do {
                                        Pair candidatePair = (Pair) iterator2.next();
                                        IItemStack candidateStack = (IItemStack) candidatePair.getSecond();
                                        if (candidateStack == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double candidateDamage =
                                                CollectionsKt___CollectionsKt.first(candidateStack.getAttributeModifier("generic.attackDamage")).getAmount()
                                                        + 1.25D
                                                                * ItemStackUtils.the(
                                                                        (IItemStack)
                                                                                candidatePair.getSecond(),
                                                                        MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS));
                                        if (Double.compare(bestDamage, candidateDamage) < 0) {
                                            bestPair = candidatePair;
                                            bestDamage = candidateDamage;
                                        }
                                    } while (iterator2.hasNext());

                                    selectedPair = bestPair;
                                }
                            }

                            Pair selectedPair2 = selectedPair;
                            if (selectedPair2 == null) {
                                return;
                            }

                            int currentItem = ((Number) selectedPair2.component1()).intValue();
                            if (currentItem == player.getInventory().getCurrentItem()) {
                                return;
                            }

                            if (!(Boolean) this.spoofItemValue.get()) {
                                player.getInventory().setCurrentItem(currentItem);
                                MinecraftInstance.mc.getPlayerController().updateController();
                            } else {
                                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(currentItem));

                                this.spoofedSlot = ((Number) this.spoofTicksValue.get()).intValue();
                            }

                            MinecraftInstance.mc.getNetHandler().addToSendQueue(icPacketUseEntity);
                            packetEvent.be();
                            break;
                        }

                        Object value;
                        boolean flag;

                        value = iterator.next();
                        Pair pair2 = (Pair) value;
                        if (pair2.getSecond() != null) {
                            IClassProvider classProvider = MinecraftInstance.classProvider;
                            IItemStack itemStack = (IItemStack) pair2.getSecond();
                            if (!classProvider.isItemSword(itemStack != null ? itemStack.getItem() : null)) {
                                IClassProvider classProvider2 = MinecraftInstance.classProvider;
                                itemStack = (IItemStack) pair2.getSecond();
                                if (classProvider2.isItemTool(itemStack != null ? itemStack.getItem() : null)) {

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
                            valueList.add(value);
                        }
                    }
                }
            }
        }
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");

        if (this.spoofedSlot > 0) {
            if (this.spoofedSlot == 1) {
                IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                if (player == null) {
                    Intrinsics.throwNpe();
                }
                iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(player.getInventory().getCurrentItem()));
            }

            this.spoofedSlot = this.spoofedSlot + -1;
        }
    }

    public AutoWeapon() {
        this.spoofItemValue = new BoolValue("SpoofItem", false);
        this.spoofTicksValue = new IntegerValue("SpoofTicks", 10, 1, 20);
    }
}
