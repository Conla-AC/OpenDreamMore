package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemPotion;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction.WAction;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.internal.synthetic.EnumSwitchMappingsForAutoPotPhase;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.combat.ProjectileBlockHit;
import net.ccbluex.liquidbounce.utils.combat.ProjectileTrajectorySimulator;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "AutoPot",
        description = "Automatically throws healing potions.",
        category = ModuleCategory.COMBAT)
public final class AutoPot extends Module {
    private final FloatValue healthValue;
    private final IntegerValue delayValue;
    private final BoolValue openInvValue;
    private final BoolValue simulateInventoryValue;
    private final FloatValue groundDistanceValue;
    private final ListValue modeValue;
    private final Stopwatch to;
    private int potion;

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        String text;

        byte byteValue = -1;
        Intrinsics.checkParameterIsNotNull(motionEvent, "");
        Stopwatch stopwatch = this.to;

        long longValue = ((Number) this.delayValue.get()).intValue();

        if (!stopwatch.the(longValue)) {
            return;
        }

        if (!MinecraftInstance.mc.getPlayerController().isInCreativeMode()) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player != null) {
                EventState eventState = motionEvent.be();
                int intValue = EnumSwitchMappingsForAutoPotPhase.the[eventState.ordinal()];

                switch (intValue) {
                    case 2:
                        if (this.potion >= 0 && RotationUtils.be.be() >= 75.0F) {
                            if (player.getInventory().getStackInSlot(this.potion) != null) {
                                IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
                                WEnumHand wEnumHand = WEnumHand.MAIN_HAND;

                                IPacket packet = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
                                netHandler.addToSendQueue(packet);
                                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                MinecraftInstance.classProvider.createCPacketHeldItemChange(player.getInventory().getCurrentItem()));

                                this.to.the();
                            }

                            this.potion = byteValue;
                        }
                        break;
                    case 1:
                        String text2 = "fn0ig8";
                        byte byteValue2 = 26;
                        int intValue2 = 45;
                        int intValue3 = 56229888;
                        String text3 = "jec";
                        int intValue4 = 22;
                        int intValue5 = this.findPotion(36, 45);
                        float health = player.getHealth();
                        FloatValue healthValue = this.healthValue;
                        Number number = (Number) healthValue.get();
                        if (health <= number.floatValue() && intValue5 != byteValue) {
                            if (player.getOnGround()) {
                                String mode = (String) this.modeValue.get();

                                if (mode == null) {
                                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                }

                                text = mode.toLowerCase();
                                Intrinsics.checkExpressionValueIsNotNull(text, "");
                                mode = text;

                                switch (mode) {
                                    case "jump":
                                        {
                                            player.jump();
                                        }
                                        break;
                                    case "port":
                                        {
                                            player.moveEntity(0.0, Double.longBitsToDouble(-168746425L ^ -4601237667124520794L), 0.0);
                                        }
                                }
                            }

                            ProjectileTrajectorySimulator projectileTrajectorySimulator =
                                    new ProjectileTrajectorySimulator(
                                            player.getPosX(),
                                            player.getPosY(),
                                            player.getPosZ(),
                                            player.getMotionX(),
                                            player.getMotionY(),
                                            player.getMotionZ(),
                                            player.getRotationYaw(),
                                            player.getMoveStrafing(),
                                            player.getMoveForward());

                            byte byteValue3 = 20;
                            ProjectileBlockHit projectileBlockHit = projectileTrajectorySimulator.the(byteValue3);
                            WBlockPos blockPos;
                            if (projectileBlockHit != null) {
                                blockPos = projectileBlockHit.the();
                            } else {
                                blockPos = null;
                            }

                            WBlockPos blockPos2 = blockPos;

                            if (!(player.getPosY() - (blockPos2 != null ? blockPos2.getY() : 0)
                                    >= ((Number) this.groundDistanceValue.get()).doubleValue())) {
                                this.potion = intValue5;

                                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(this.potion - 36));

                                if (player.getRotationPitch() <= 80.0F) {
                                    float rotationYaw = player.getRotationYaw();
                                    RandomUtils randomUtils = RandomUtils.the;

                                    RotationUtils.and(new Rotation(rotationYaw, randomUtils.nextFloat(80.0F, 90.0F)));
                                }

                                return;
                            }

                            return;
                        }

                        int intValue6 = this.findPotion(9, 36);
                        if (intValue6 != byteValue && InventoryUtils.the()) {
                            if ((Boolean) this.openInvValue.get()
                                    && !MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())) {
                                return;
                            }

                            boolean flag;

                            if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())
                                    && (Boolean) this.simulateInventoryValue.get()) {
                                flag = true;
                            } else {
                                flag = false;
                            }

                            if (flag) {
                                IINetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler();

                                IClassProvider classProvider = WrapperImpl.INSTANCE.getClassProvider();

                                IEntityPlayerSP player2 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                                if (player2 == null) {
                                    Intrinsics.throwNpe();
                                }

                                IPacket packet2 = classProvider.createCPacketEntityAction(player2, WAction.OPEN_INVENTORY);
                                netHandler2.addToSendQueue(packet2);
                            }

                            MinecraftInstance.mc.getPlayerController().windowClick(0, intValue6, 0, 1, player);

                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());

                            this.to.the();
                        }
                }
            }
        }
    }

    private final int findPotion(int intValue, int intValue2) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        for (int slot = intValue; slot < intValue2; slot++) {
            IItemStack stack = player.getInventoryContainer().getSlot(slot).getStack();
            if (stack == null
                    || !MinecraftInstance.classProvider.isItemPotion(stack.getItem())
                    || !stack.isSplash()) {
                continue;
            }
            IItem item = stack.getItem();
            if (item == null) {
                Intrinsics.throwNpe();
            }
            IItemPotion potion = item.asItemPotion();
            for (Iterator effects = potion.getEffects(stack).iterator(); effects.hasNext(); ) {
                IPotionEffect effect = (IPotionEffect) effects.next();
                if (effect.getPotionID()
                        == MinecraftInstance.classProvider.getPotionEnum(PotionType.HEAL).getId()) {
                    return slot;
                }
            }
            if (!player.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.REGENERATION))) {
                for (Iterator effects = potion.getEffects(stack).iterator(); effects.hasNext(); ) {
                    IPotionEffect effect = (IPotionEffect) effects.next();
                    if (effect.getPotionID()
                            == MinecraftInstance.classProvider.getPotionEnum(PotionType.REGENERATION).getId()) {
                        return slot;
                    }
                }
            }
        }
        return -1;
    }

    @Override
    @Nullable
    public String getTag() {
        return String.valueOf(((Number) ((Value) this.healthValue).get()).floatValue());
    }

    public AutoPot() {
        this.healthValue = new FloatValue("Health", 15.0F, 1.0f, 20.0F);
        this.delayValue = new IntegerValue("Delay", 500, 500, 1000);
        this.openInvValue = new BoolValue("OpenInv", false);
        this.simulateInventoryValue = new BoolValue("SimulateInventory", true);
        this.groundDistanceValue = new FloatValue("GroundDistance", 2.0f, 0.0f, 5.0F);
        this.modeValue = new ListValue("Mode", new String[] {"Normal", "Jump", "Port"}, "Normal");
        this.to = new Stopwatch();
        this.potion = -1;
    }
}
