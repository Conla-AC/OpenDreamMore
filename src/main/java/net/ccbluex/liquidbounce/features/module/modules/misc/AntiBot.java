package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketAnimation;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.player.PlayerInfoUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "AntiBot",
        description = "Prevents KillAura from attacking AntiCheat bots.",
        category = ModuleCategory.MISC)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class AntiBot extends Module {
    private static final ListValue modeValue;
    private static final BoolValue tabValue;
    private static final ListValue tabModeValue;
    private static final BoolValue entityIdValue;
    private static final BoolValue colorValue;
    private static final BoolValue livingTimeValue;
    private static final IntegerValue livingTimeTicksValue;
    private static final BoolValue groundValue;
    private static final BoolValue I;
    private static final BoolValue invalidGroundValue;
    private static final BoolValue swingValue;
    private static final BoolValue healthValue;
    private static final BoolValue derpValue;
    private static final BoolValue wasInvisibleValue;
    private static final BoolValue armorValue;
    private static final BoolValue pingValue;
    private static final BoolValue needHitValue;
    private static final BoolValue duplicateInWorldValue;
    private static final BoolValue duplicateInTabValue;
    private static final BoolValue alwaysInRadiusValue;
    private static final FloatValue allwaysRadiusValue;
    private static final List<Integer> we;
    private static final List<Integer> his;
    private static final Map<Integer, Integer> invalidGround;
    private static final List<Integer> not;
    private static final List<Integer> n;
    private static final List<Integer> t;
    private static final List<Integer> by;
    public static final AntiBot the;

    @JvmStatic
    public static final boolean isBot(@NotNull IEntityLivingBase entityLivingBase) {
        byte byteValue = 3;

        byte byteValue2 = 2;
        int intValue;

        byte byteValue3 = -1;
        Intrinsics.checkParameterIsNotNull(entityLivingBase, "");
        if (MinecraftInstance.classProvider.isEntityPlayer(entityLivingBase)) {
            if (!the.getState()) {
                return false;
            }

            if (!AntiBot.modeValue.equals("HuaYuTing", true)) {
                if ((Boolean) AntiBot.colorValue.get()) {
                    IIChatComponent displayName = entityLivingBase.getDisplayName();
                    if (displayName == null) {
                        Intrinsics.throwNpe();
                    }

                    if (!StringsKt__StringsKt.contains(StringsKt__StringsJVMKt.replace(displayName.getFormattedText(), "§r", "", false), "§", false)) {
                        return true;
                    }
                }

                if ((Boolean) AntiBot.livingTimeValue.get()) {
                    intValue = entityLivingBase.getTicksExisted();

                    if (intValue < ((Number) livingTimeTicksValue.get()).intValue()) {
                        return true;
                    }
                }

                if ((Boolean) AntiBot.groundValue.get()
                        && !we.contains(entityLivingBase.getEntityId())) {
                    return true;
                }

                if ((Boolean) I.get() && !his.contains(entityLivingBase.getEntityId())) {
                    return true;
                }

                if ((Boolean) AntiBot.swingValue.get()
                        && !not.contains(entityLivingBase.getEntityId())) {
                    return true;
                }

                if ((Boolean) AntiBot.healthValue.get() && entityLivingBase.getHealth() > 20.0F) {
                    return true;
                }

                if ((Boolean) AntiBot.entityIdValue.get()) {
                    intValue = entityLivingBase.getEntityId();

                    if (intValue >= 1000000000 || entityLivingBase.getEntityId() <= byteValue3) {
                        return true;
                    }
                }

                if ((Boolean) AntiBot.derpValue.get()
                        && !(!(entityLivingBase.getRotationPitch() > 90.0F)
                                && !(entityLivingBase.getRotationPitch() < -90.0F))) {
                    return true;
                }

                if ((Boolean) AntiBot.wasInvisibleValue.get()
                        && n.contains(entityLivingBase.getEntityId())) {
                    return true;
                }

                if ((Boolean) AntiBot.armorValue.get()) {
                    IEntityPlayer player = entityLivingBase.asEntityPlayer();
                    if (player.getInventory().getArmorInventory().get(0) == null
                            && player.getInventory().getArmorInventory().get(1) == null
                            && player.getInventory().getArmorInventory().get(byteValue2) == null
                            && player.getInventory().getArmorInventory().get(byteValue) == null) {
                        return true;
                    }
                }

                if ((Boolean) AntiBot.pingValue.get()) {
                    INetworkPlayerInfo playerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(entityLivingBase.asEntityPlayer().getUniqueID());
                    if (playerInfo != null) {
                        intValue = playerInfo.getResponseTime();
                        if (intValue == 0) {
                            return true;
                        }

                        if (intValue == 0) {
                            return true;
                        }
                    }
                }

                if ((Boolean) AntiBot.needHitValue.get()
                        && !t.contains(entityLivingBase.getEntityId())) {
                    return true;
                }

                if ((Boolean) AntiBot.invalidGroundValue.get()) {
                    Number orDefault = invalidGround.getOrDefault(entityLivingBase.getEntityId(), 0);
                    intValue = orDefault.intValue();

                    if (intValue >= 10) {
                        return true;
                    }
                }

                if ((Boolean) AntiBot.tabValue.get()) {
                    boolean flag = StringsKt__StringsJVMKt.equals((String) AntiBot.tabModeValue.get(), "Equals", true);
                    IIChatComponent displayName2 = entityLivingBase.getDisplayName();
                    if (displayName2 == null) {
                        Intrinsics.throwNpe();
                    }

                    String text = ColorUtils.the(displayName2.getFormattedText());
                    if (text != null) {
                        for (INetworkPlayerInfo iNetworkPlayerInfo :
                                MinecraftInstance.mc.getNetHandler().getPlayerInfoMap()) {
                            String text2 = ColorUtils.the(PlayerInfoUtils.the(iNetworkPlayerInfo));
                            if (text2 != null
                                    && ((!flag)
                                            ? StringsKt__StringsKt.contains(text, text2, false)
                                            : Intrinsics.areEqual(text, text2))) {
                                return false;
                            }
                        }

                        return true;
                    }
                }

                if ((Boolean) AntiBot.duplicateInWorldValue.get()) {
                    IWorldClient world = MinecraftInstance.mc.getTheWorld();
                    if (world == null) {
                        Intrinsics.throwNpe();
                    }

                    Iterable loadedEntityList = world.getLoadedEntityList();

                    ArrayList valueList = new ArrayList();

                    for (Object value : loadedEntityList) {
                        IEntity entity = (IEntity) value;

                        if (MinecraftInstance.classProvider.isEntityPlayer(entity)
                                && Intrinsics.areEqual(entity.asEntityPlayer().getDisplayNameString(), entity.asEntityPlayer().getDisplayNameString())) {
                            valueList.add(value);
                        }
                    }

                    if (valueList.size() > 1) {
                        return true;
                    }
                }

                if ((Boolean) AntiBot.duplicateInTabValue.get()) {
                    Iterable playerInfoMap = MinecraftInstance.mc.getNetHandler().getPlayerInfoMap();

                    ArrayList valueList2 = new ArrayList();

                    for (Object value2 : playerInfoMap) {
                        INetworkPlayerInfo iNetworkPlayerInfo2 = (INetworkPlayerInfo) value2;

                        if (Intrinsics.areEqual(entityLivingBase.getName(), ColorUtils.the(PlayerInfoUtils.the(iNetworkPlayerInfo2)))) {
                            valueList2.add(value2);
                        }
                    }

                    if (valueList2.size() > 1) {
                        return true;
                    }
                }

                if ((Boolean) AntiBot.alwaysInRadiusValue.get()
                        && !by.contains(entityLivingBase.getEntityId())) {
                    return true;
                }
            } else {
                if (!we.contains(entityLivingBase.getEntityId())) {
                    return true;
                }

                Number orDefault2 = invalidGround.getOrDefault(entityLivingBase.getEntityId(), 0);
                intValue = orDefault2.intValue();

                if (intValue >= 10) {
                    return true;
                }
            }

            String name = entityLivingBase.getName();
            if (name == null) {
                Intrinsics.throwNpe();
            }

            CharSequence text3 = name;

            if (text3.length() != 0) {
                String name2 = entityLivingBase.getName();
                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                if (player2 == null) {
                    Intrinsics.throwNpe();
                }

                if (!Intrinsics.areEqual(name2, player2.getName())) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    @Override
    public void onDisable() {
        this.the();
        super.onDisable();
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        IEntity iEntity = null;
        ISPacketEntity iSPacketEntity;
        ISPacketAnimation iSPacketAnimation;
        IPacket iPacket2;
        int intValue;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        if (MinecraftInstance.mc.getTheWorld() == null) {
            return;
        }
        iPacket2 = packetEvent.getPacket();
        if (((MinecraftInstance.classProvider.isSPacketEntity(iPacket2)))) {
            iSPacketEntity = iPacket2.asSPacketEntity();
            IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient2 == null) {
                Intrinsics.throwNpe();
            }
            if (!((!(MinecraftInstance.classProvider.isEntityPlayer(iEntity = iSPacketEntity.getEntity(iWorldClient2))))
                    || (iEntity == null))) {
                if (iSPacketEntity.getOnGround() && !we.contains(iEntity.getEntityId())) {
                    we.add(iEntity.getEntityId());
                }
                if (!iSPacketEntity.getOnGround() && !his.contains(iEntity.getEntityId())) {
                    his.add(iEntity.getEntityId());
                }
                if (!(iSPacketEntity.getOnGround())) {
                    Number number2 = invalidGround.getOrDefault(iEntity.getEntityId(), 0);
                    intValue = number2.intValue() / 2;
                    if ((intValue <= 0)) {

                        invalidGround.remove(iEntity.getEntityId());

                    } else {
                        invalidGround.put(iEntity.getEntityId(), intValue);
                    }
                } else {
                    if (iEntity.getPrevPosY() != iEntity.getPosY()) {
                        Number number3 = invalidGround.getOrDefault(iEntity.getEntityId(), 0);
                        invalidGround.put(iEntity.getEntityId(), number3.intValue() + 1);
                    }
                }

                if (iEntity.isInvisible() && !n.contains(iEntity.getEntityId())) {
                    n.add(iEntity.getEntityId());
                }
                if (!by.contains(iEntity.getEntityId())) {
                    IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                    if (player == null) {
                        Intrinsics.throwNpe();
                    }

                    Number number4 = (Number) ((Value) allwaysRadiusValue).get();
                    if (player.getDistanceToEntity(iEntity) > number4.floatValue()) {
                        by.add(iEntity.getEntityId());
                    }
                }
            }
        }
        if (!MinecraftInstance.classProvider.isSPacketAnimation(iPacket2)) {
            return;
        }
        iSPacketAnimation = iPacket2.asSPacketAnimation();
        IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient3 == null) {
            Intrinsics.throwNpe();
        }
        if ((iEntity = iWorldClient3.getEntityByID(iSPacketAnimation.getEntityID())) == null) {
            return;
        }
        if (!MinecraftInstance.classProvider.isEntityLivingBase(iEntity)) {
            return;
        }
        if (iSPacketAnimation.getAnimationType() != 0) {
            return;
        }
        if (not.contains(iEntity.getEntityId())) {
            return;
        }
        not.add(iEntity.getEntityId());
        return;
    }

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkParameterIsNotNull(attackEvent, "");

        IEntity iEntity = attackEvent.getTargetEntity();
        if (iEntity == null) return;
        if (!MinecraftInstance.classProvider.isEntityLivingBase(iEntity)) {
            return;
        }
        if (t.contains(iEntity.getEntityId())) return;
        t.add(iEntity.getEntityId());
    }

    @EventTarget
    public final void onWorld(@Nullable WorldEvent worldEvent) {
        this.the();
    }

    private final void the() {
        t.clear();
        not.clear();
        we.clear();
        invalidGround.clear();
        n.clear();
        by.clear();
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) AntiBot.modeValue).get();
    }

    private AntiBot() {}

    static {
        AntiBot antiBot;

        the = antiBot = new AntiBot();
        modeValue = new ListValue("Mode", new String[] {"HuaYuTing", "Custom"}, "Custom");
        tabValue = new BoolValue("Tab", true);
        tabModeValue = new ListValue("TabMode", new String[] {"Equals", "Contains"}, "Contains");
        entityIdValue = new BoolValue("EntityID", true);
        colorValue = new BoolValue("Color", false);
        livingTimeValue = new BoolValue("LivingTime", false);
        livingTimeTicksValue = new IntegerValue("LivingTimeTicks", 40, 1, 200);
        groundValue = new BoolValue("Ground", true);
        I = new BoolValue("Air", false);
        invalidGroundValue = new BoolValue("InvalidGround", true);
        swingValue = new BoolValue("Swing", false);
        healthValue = new BoolValue("Health", false);
        derpValue = new BoolValue("Derp", true);
        wasInvisibleValue = new BoolValue("WasInvisible", false);
        armorValue = new BoolValue("Armor", false);
        pingValue = new BoolValue("Ping", false);
        needHitValue = new BoolValue("NeedHit", false);
        duplicateInWorldValue = new BoolValue("DuplicateInWorld", false);
        duplicateInTabValue = new BoolValue("DuplicateInTab", false);
        alwaysInRadiusValue = new BoolValue("AlwaysInRadius", false);
        allwaysRadiusValue = new FloatValue("AlwaysInRadiusBlocks", 20.0F, 5.0F, 30.0F);

        we = new ArrayList();

        his = new ArrayList();

        invalidGround = new LinkedHashMap();

        not = new ArrayList();

        n = new ArrayList();

        t = new ArrayList();

        by = new ArrayList();
    }
}
