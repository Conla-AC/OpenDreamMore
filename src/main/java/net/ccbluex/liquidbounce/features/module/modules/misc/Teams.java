package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.UUID;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemArmor;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.player.HorizontalMotionUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "Teams", description = "修复版", category = ModuleCategory.MISC)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class Teams extends Module {
    private final BoolValue scoreboardTeamValue;
    private final BoolValue colorValue;
    private final BoolValue gommeSWValue;
    private final BoolValue armorColorValue;
    private final BoolValue hytFixedValue;

    public final boolean isInYourTeam(@NotNull IEntityLivingBase iEntityLivingBase) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        IIChatComponent iIChatComponent;
        int intValue;

        IEntityPlayerSP player;

        intValue = 4;

        Intrinsics.checkParameterIsNotNull(iEntityLivingBase, "");
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            return false;
        }
        player = player2;

        if (((Boolean) ((Value) this.scoreboardTeamValue).get()).booleanValue()
                && player.getTeam() != null
                && iEntityLivingBase.getTeam() != null) {
            ITeam iTeam = player.getTeam();
            if (iTeam == null) {
                Intrinsics.throwNpe();
            }
            ITeam iTeam2 = iEntityLivingBase.getTeam();
            if (iTeam2 == null) {
                Intrinsics.throwNpe();
            }

            if (iTeam.isSameTeam(iTeam2)) {
                return true;
            }
        }
        iIChatComponent = player.getDisplayName();

        if (((Boolean) ((Value) this.armorColorValue).get()).booleanValue()) {
            value4 = iEntityLivingBase.asEntityPlayer();
            if (player.getInventory().getArmorInventory().get(3) != null
                    && ((IEntityPlayer) value4).getInventory().getArmorInventory().get(3) != null) {
                Object value5 = value3 = player.getInventory().getArmorInventory().get(3);
                if (value5 == null) {
                    Intrinsics.throwNpe();
                }
                IItem iItem = ((IItemStack) value5).getItem();
                if (iItem == null) {
                    Intrinsics.throwNpe();
                }
                value2 = iItem.asItemArmor();
                value = ((IEntityPlayer) value4).getInventory().getArmorInventory().get(3);
                IItem iItem2 = ((IItemStack) value3).getItem();
                if (iItem2 == null) {
                    Intrinsics.throwNpe();
                }
                IItemArmor iItemArmor = iItem2.asItemArmor();
                int color = ((IItemArmor) value2).getColor((IItemStack) value3);
                Object value6 = value;
                if (value6 == null) {
                    Intrinsics.throwNpe();
                }
                if (color == iItemArmor.getColor((IItemStack) value6)) {
                    return true;
                }
            }
        }

        if (((Boolean) ((Value) this.hytFixedValue).get()).booleanValue()) {
            value4 = (EntityPlayer) ((Object) iEntityLivingBase);
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            UUID uUID = ((Entity) value4).func_110124_au();
            Intrinsics.checkExpressionValueIsNotNull(uUID, "");
            value3 = iINetHandlerPlayClient.getPlayerInfo(uUID);
            if (value3 != null) {
                GuiIngame guiIngame = HorizontalMotionUtils.the;
                Intrinsics.checkExpressionValueIsNotNull(guiIngame, "");
                GuiPlayerTabOverlay guiPlayerTabOverlay = guiIngame.func_175181_h();
                IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
                IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                if (player3 == null) {
                    Intrinsics.throwNpe();
                }
                INetworkPlayerInfo iNetworkPlayerInfo = iINetHandlerPlayClient2.getPlayerInfo(player3.getUniqueID());
                if (iNetworkPlayerInfo == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.minecraft.client.network.NetworkPlayerInfo");
                }
                String text = guiPlayerTabOverlay.func_175243_a((NetworkPlayerInfo)((Object) iNetworkPlayerInfo));
                Intrinsics.checkExpressionValueIsNotNull(text, "");
                value = text;
                int intValue2 = 0;
                int intValue3 = intValue;

                Object value7 = value;
                if (value7 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                int intValue4 = intValue3;
                int intValue5 = intValue2;

                String text2 = ((String) value7).substring(intValue5, intValue4);
                Intrinsics.checkExpressionValueIsNotNull(text2, "");
                value2 = text2;
                value2 = StringsKt__StringsJVMKt.replace((String) value2, "§", "&", false);
                GuiIngame guiIngame2 = HorizontalMotionUtils.the;
                Intrinsics.checkExpressionValueIsNotNull(guiIngame2, "");
                String text3 = guiIngame2.func_175181_h().func_175243_a((NetworkPlayerInfo) value3);
                Intrinsics.checkExpressionValueIsNotNull(text3, "");
                value = StringsKt__StringsJVMKt.replace(text3, "§", "&", false);
                intValue2 = 0;
                intValue3 = intValue;

                Object value8 = value;
                if (value8 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                int intValue6 = intValue3;
                int intValue7 = intValue2;

                String text4 = ((String) value8).substring(intValue7, intValue6);
                Intrinsics.checkExpressionValueIsNotNull(text4, "");
                if (Intrinsics.areEqual(text4, value2)) {
                    return true;
                }
            }
        }

        if (((Boolean) ((Value) this.gommeSWValue).get()).booleanValue()
                && iIChatComponent != null
                && iEntityLivingBase.getDisplayName() != null) {
            IIChatComponent iIChatComponent2 = iEntityLivingBase.getDisplayName();
            if (iIChatComponent2 == null) {
                Intrinsics.throwNpe();
            }
            value4 = StringsKt__StringsJVMKt.replace(iIChatComponent2.getFormattedText(), "§r", "", false);
            value3 = StringsKt__StringsJVMKt.replace(iIChatComponent.getFormattedText(), "§r", "", false);
            if (StringsKt__StringsJVMKt.startsWith((String) value4, "T", false)
                    && StringsKt__StringsJVMKt.startsWith((String) value3, "T", false)) {
                char c = ((String) value4).charAt(1);

                if (Character.isDigit(c)) {
                    c = ((String) value3).charAt(1);

                    if (Character.isDigit(c)) {
                        return ((String) value4).charAt(1) == ((String) value3).charAt(1);
                    }
                }
            }
        }

        if (!((Boolean) ((Value) this.colorValue).get()).booleanValue()) {
            return false;
        }
        if (iIChatComponent == null) {
            return false;
        }
        if (iEntityLivingBase.getDisplayName() == null) {
            return false;
        }
        IIChatComponent iIChatComponent3 = iEntityLivingBase.getDisplayName();
        if (iIChatComponent3 == null) {
            Intrinsics.throwNpe();
        }
        value4 = StringsKt__StringsJVMKt.replace(iIChatComponent3.getFormattedText(), "§r", "", false);
        value3 = StringsKt__StringsJVMKt.replace(iIChatComponent.getFormattedText(), "§r", "", false);

        StringBuilder textBuilder = new StringBuilder();
        char c2 = ((String) value3).charAt(1);
        StringBuilder textBuilder2 = textBuilder.append('§');
        return StringsKt__StringsJVMKt.startsWith((String) value4, ((Object) textBuilder2.append(c2)).toString(), false);
    }

    public Teams() {
        this.scoreboardTeamValue = new BoolValue("ScoreboardTeam", true);
        this.colorValue = new BoolValue("Color", true);
        this.gommeSWValue = new BoolValue("GommeSW", false);
        this.armorColorValue = new BoolValue("ArmorColor", false);
        this.hytFixedValue = new BoolValue("HytFixed", false);
    }
}
