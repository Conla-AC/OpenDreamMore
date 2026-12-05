package net.ccbluex.liquidbounce.injection.backend.utils;

import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.WEnumPlayerModelParts;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketClientStatus;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketResourcePackStatus;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WEnumChatFormatting;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorldSettings;
import net.ccbluex.liquidbounce.injection.backend.Backend;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.network.play.client.CPacketClientStatus;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketResourcePackStatus;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.world.GameType;
import org.jetbrains.annotations.NotNull;

public final class BackendExtentionsKt {
    @NotNull
    public static final Vec3d unwrap(@NotNull WVec3 $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return new Vec3d($this$unwrap.getXCoord(), $this$unwrap.getYCoord(), $this$unwrap.getZCoord());
    }

    @NotNull
    public static final Vec3i unwrap(@NotNull WVec3i $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return new Vec3i($this$unwrap.getX(), $this$unwrap.getY(), $this$unwrap.getZ());
    }

    @NotNull
    public static final BlockPos unwrap(@NotNull WBlockPos $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return new BlockPos($this$unwrap.getX(), $this$unwrap.getY(), $this$unwrap.getZ());
    }

    @NotNull
    public static final WBlockPos wrap(@NotNull BlockPos $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new WBlockPos($this$wrap.func_177958_n(), $this$wrap.func_177956_o(), $this$wrap.func_177952_p());
    }

    @NotNull
    public static final WVec3 wrap(@NotNull Vec3d $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new WVec3($this$wrap.field_72450_a, $this$wrap.field_72448_b, $this$wrap.field_72449_c);
    }

    @NotNull
    public static final WVec3i wrap(@NotNull Vec3i $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new WVec3i($this$wrap.func_177958_n(), $this$wrap.func_177956_o(), $this$wrap.func_177952_p());
    }

    @NotNull
    public static final IMovingObjectPosition.WMovingObjectType wrap(
            @NotNull RayTraceResult.Type $this$wrap) {
        IMovingObjectPosition.WMovingObjectType wMovingObjectType;

        Intrinsics.checkParameterIsNotNull((Object) $this$wrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$0[$this$wrap.ordinal()]) {
            case 1:
                {
                    wMovingObjectType = IMovingObjectPosition.WMovingObjectType.MISS;
                    break;
                }
            case 2:
                {
                    wMovingObjectType = IMovingObjectPosition.WMovingObjectType.BLOCK;
                    break;
                }
            case 3:
                {
                    wMovingObjectType = IMovingObjectPosition.WMovingObjectType.ENTITY;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wMovingObjectType;
    }

    @NotNull
    public static final EnumPlayerModelParts unwrap(@NotNull WEnumPlayerModelParts $this$unwrap) {
        EnumPlayerModelParts enumPlayerModelParts;

        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$1[$this$unwrap.ordinal()]) {
            case 1:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.CAPE;
                    break;
                }
            case 2:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.JACKET;
                    break;
                }
            case 3:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.LEFT_SLEEVE;
                    break;
                }
            case 4:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.RIGHT_SLEEVE;
                    break;
                }
            case 5:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.LEFT_PANTS_LEG;
                    break;
                }
            case 6:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.RIGHT_PANTS_LEG;
                    break;
                }
            case 7:
                {
                    enumPlayerModelParts = EnumPlayerModelParts.HAT;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return enumPlayerModelParts;
    }

    @NotNull
    public static final WEnumPlayerModelParts wrap(@NotNull EnumPlayerModelParts $this$wrap) {
        WEnumPlayerModelParts wEnumPlayerModelParts;

        Intrinsics.checkParameterIsNotNull((Object) $this$wrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$2[$this$wrap.ordinal()]) {
            case 1:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.CAPE;
                    break;
                }
            case 2:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.JACKET;
                    break;
                }
            case 3:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.LEFT_SLEEVE;
                    break;
                }
            case 4:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.RIGHT_SLEEVE;
                    break;
                }
            case 5:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.LEFT_PANTS_LEG;
                    break;
                }
            case 6:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.RIGHT_PANTS_LEG;
                    break;
                }
            case 7:
                {
                    wEnumPlayerModelParts = WEnumPlayerModelParts.HAT;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wEnumPlayerModelParts;
    }

    @NotNull
    public static final WEnumChatFormatting wrap(@NotNull TextFormatting $this$wrap) {
        WEnumChatFormatting wEnumChatFormatting;

        Intrinsics.checkParameterIsNotNull((Object) $this$wrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$3[$this$wrap.ordinal()]) {
            case 1:
                {
                    wEnumChatFormatting = WEnumChatFormatting.BLACK;
                    break;
                }
            case 2:
                {
                    wEnumChatFormatting = WEnumChatFormatting.DARK_BLUE;
                    break;
                }
            case 3:
                {
                    wEnumChatFormatting = WEnumChatFormatting.DARK_GREEN;
                    break;
                }
            case 4:
                {
                    wEnumChatFormatting = WEnumChatFormatting.DARK_AQUA;
                    break;
                }
            case 5:
                {
                    wEnumChatFormatting = WEnumChatFormatting.DARK_RED;
                    break;
                }
            case 6:
                {
                    wEnumChatFormatting = WEnumChatFormatting.DARK_PURPLE;
                    break;
                }
            case 7:
                {
                    wEnumChatFormatting = WEnumChatFormatting.GOLD;
                    break;
                }
            case 8:
                {
                    wEnumChatFormatting = WEnumChatFormatting.GRAY;
                    break;
                }
            case 9:
                {
                    wEnumChatFormatting = WEnumChatFormatting.DARK_GRAY;
                    break;
                }
            case 10:
                {
                    wEnumChatFormatting = WEnumChatFormatting.BLUE;
                    break;
                }
            case 11:
                {
                    wEnumChatFormatting = WEnumChatFormatting.GREEN;
                    break;
                }
            case 12:
                {
                    wEnumChatFormatting = WEnumChatFormatting.AQUA;
                    break;
                }
            case 13:
                {
                    wEnumChatFormatting = WEnumChatFormatting.RED;
                    break;
                }
            case 14:
                {
                    wEnumChatFormatting = WEnumChatFormatting.LIGHT_PURPLE;
                    break;
                }
            case 15:
                {
                    wEnumChatFormatting = WEnumChatFormatting.YELLOW;
                    break;
                }
            case 16:
                {
                    wEnumChatFormatting = WEnumChatFormatting.WHITE;
                    break;
                }
            case 17:
                {
                    wEnumChatFormatting = WEnumChatFormatting.OBFUSCATED;
                    break;
                }
            case 18:
                {
                    wEnumChatFormatting = WEnumChatFormatting.BOLD;
                    break;
                }
            case 19:
                {
                    wEnumChatFormatting = WEnumChatFormatting.STRIKETHROUGH;
                    break;
                }
            case 20:
                {
                    wEnumChatFormatting = WEnumChatFormatting.UNDERLINE;
                    break;
                }
            case 21:
                {
                    wEnumChatFormatting = WEnumChatFormatting.ITALIC;
                    break;
                }
            case 22:
                {
                    wEnumChatFormatting = WEnumChatFormatting.RESET;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wEnumChatFormatting;
    }

    @NotNull
    public static final TextFormatting unwrap(@NotNull WEnumChatFormatting $this$unwrap) {
        TextFormatting textFormatting;

        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$4[$this$unwrap.ordinal()]) {
            case 1:
                {
                    textFormatting = TextFormatting.BLACK;
                    break;
                }
            case 2:
                {
                    textFormatting = TextFormatting.DARK_BLUE;
                    break;
                }
            case 3:
                {
                    textFormatting = TextFormatting.DARK_GREEN;
                    break;
                }
            case 4:
                {
                    textFormatting = TextFormatting.DARK_AQUA;
                    break;
                }
            case 5:
                {
                    textFormatting = TextFormatting.DARK_RED;
                    break;
                }
            case 6:
                {
                    textFormatting = TextFormatting.DARK_PURPLE;
                    break;
                }
            case 7:
                {
                    textFormatting = TextFormatting.GOLD;
                    break;
                }
            case 8:
                {
                    textFormatting = TextFormatting.GRAY;
                    break;
                }
            case 9:
                {
                    textFormatting = TextFormatting.DARK_GRAY;
                    break;
                }
            case 10:
                {
                    textFormatting = TextFormatting.BLUE;
                    break;
                }
            case 11:
                {
                    textFormatting = TextFormatting.GREEN;
                    break;
                }
            case 12:
                {
                    textFormatting = TextFormatting.AQUA;
                    break;
                }
            case 13:
                {
                    textFormatting = TextFormatting.RED;
                    break;
                }
            case 14:
                {
                    textFormatting = TextFormatting.LIGHT_PURPLE;
                    break;
                }
            case 15:
                {
                    textFormatting = TextFormatting.YELLOW;
                    break;
                }
            case 16:
                {
                    textFormatting = TextFormatting.WHITE;
                    break;
                }
            case 17:
                {
                    textFormatting = TextFormatting.OBFUSCATED;
                    break;
                }
            case 18:
                {
                    textFormatting = TextFormatting.BOLD;
                    break;
                }
            case 19:
                {
                    textFormatting = TextFormatting.STRIKETHROUGH;
                    break;
                }
            case 20:
                {
                    textFormatting = TextFormatting.UNDERLINE;
                    break;
                }
            case 21:
                {
                    textFormatting = TextFormatting.ITALIC;
                    break;
                }
            case 22:
                {
                    textFormatting = TextFormatting.RESET;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return textFormatting;
    }

    @NotNull
    public static final GameType unwrap(@NotNull IWorldSettings.WGameType $this$unwrap) {
        GameType gameType;

        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$5[$this$unwrap.ordinal()]) {
            case 1:
                {
                    gameType = GameType.NOT_SET;
                    break;
                }
            case 2:
                {
                    gameType = GameType.SURVIVAL;
                    break;
                }
            case 3:
                {
                    gameType = GameType.CREATIVE;
                    break;
                }
            case 4:
                {
                    gameType = GameType.ADVENTURE;
                    break;
                }
            case 5:
                {
                    gameType = GameType.SPECTATOR;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return gameType;
    }

    @NotNull
    public static final IWorldSettings.WGameType wrap(@NotNull GameType $this$wrap) {
        IWorldSettings.WGameType wGameType;

        Intrinsics.checkParameterIsNotNull((Object) $this$wrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$6[$this$wrap.ordinal()]) {
            case 1:
                {
                    wGameType = IWorldSettings.WGameType.NOT_SET;
                    break;
                }
            case 2:
                {
                    wGameType = IWorldSettings.WGameType.SURVIVAL;
                    break;
                }
            case 3:
                {
                    wGameType = IWorldSettings.WGameType.CREATIVE;
                    break;
                }
            case 4:
                {
                    wGameType = IWorldSettings.WGameType.ADVENTUR;
                    break;
                }
            case 5:
                {
                    wGameType = IWorldSettings.WGameType.SPECTATOR;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wGameType;
    }

    @NotNull
    public static final ICPacketUseEntity.WAction wrap(
            @NotNull CPacketUseEntity.Action $this$wrap) {
        ICPacketUseEntity.WAction wAction;

        Intrinsics.checkParameterIsNotNull((Object) $this$wrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$7[$this$wrap.ordinal()]) {
            case 1:
                {
                    wAction = ICPacketUseEntity.WAction.INTERACT;
                    break;
                }
            case 2:
                {
                    wAction = ICPacketUseEntity.WAction.ATTACK;
                    break;
                }
            case 3:
                {
                    wAction = ICPacketUseEntity.WAction.INTERACT_AT;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wAction;
    }

    @NotNull
    public static final CPacketUseEntity.Action unwrap(
            @NotNull ICPacketUseEntity.WAction $this$unwrap) {
        CPacketUseEntity.Action action2;

        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$8[$this$unwrap.ordinal()]) {
            case 1:
                {
                    action2 = CPacketUseEntity.Action.INTERACT;
                    break;
                }
            case 2:
                {
                    action2 = CPacketUseEntity.Action.ATTACK;
                    break;
                }
            case 3:
                {
                    action2 = CPacketUseEntity.Action.INTERACT_AT;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return action2;
    }

    @NotNull
    public static final ICPacketPlayerDigging.WAction wrap(
            @NotNull CPacketPlayerDigging.Action $this$wrap) {
        ICPacketPlayerDigging.WAction wAction;

        Intrinsics.checkParameterIsNotNull((Object) $this$wrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$9[$this$wrap.ordinal()]) {
            case 1:
                {
                    wAction = ICPacketPlayerDigging.WAction.ABORT_DESTROY_BLOCK;
                    break;
                }
            case 2:
                {
                    wAction = ICPacketPlayerDigging.WAction.DROP_ALL_ITEMS;
                    break;
                }
            case 3:
                {
                    wAction = ICPacketPlayerDigging.WAction.DROP_ITEM;
                    break;
                }
            case 4:
                {
                    wAction = ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM;
                    break;
                }
            case 5:
                {
                    wAction = ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK;
                    break;
                }
            case 6:
                {
                    wAction = ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK;
                    break;
                }
            case 7:
                {
                    wAction = ICPacketPlayerDigging.WAction.SWAP_HELD_ITEMS;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wAction;
    }

    @NotNull
    public static final CPacketPlayerDigging.Action unwrap(
            @NotNull ICPacketPlayerDigging.WAction $this$unwrap) {
        CPacketPlayerDigging.Action action2;

        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$10[$this$unwrap.ordinal()]) {
            case 1:
                {
                    action2 = CPacketPlayerDigging.Action.START_DESTROY_BLOCK;
                    break;
                }
            case 2:
                {
                    action2 = CPacketPlayerDigging.Action.ABORT_DESTROY_BLOCK;
                    break;
                }
            case 3:
                {
                    action2 = CPacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
                    break;
                }
            case 4:
                {
                    action2 = CPacketPlayerDigging.Action.DROP_ALL_ITEMS;
                    break;
                }
            case 5:
                {
                    action2 = CPacketPlayerDigging.Action.DROP_ITEM;
                    break;
                }
            case 6:
                {
                    action2 = CPacketPlayerDigging.Action.RELEASE_USE_ITEM;
                    break;
                }
            case 7:
                {
                    action2 = CPacketPlayerDigging.Action.SWAP_HELD_ITEMS;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return action2;
    }

    @NotNull
    public static final ClickEvent.Action unwrap(@NotNull IClickEvent.WAction $this$unwrap) {
        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$11[$this$unwrap.ordinal()]) {
            case 1:
                {
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return ClickEvent.Action.OPEN_URL;
    }

    @NotNull
    public static final CPacketClientStatus.State unwrap(
            @NotNull ICPacketClientStatus.WEnumState $this$unwrap) {
        CPacketClientStatus.State state;

        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$12[$this$unwrap.ordinal()]) {
            case 1:
                {
                    state = CPacketClientStatus.State.PERFORM_RESPAWN;
                    break;
                }
            case 2:
                {
                    state = CPacketClientStatus.State.REQUEST_STATS;
                    break;
                }
            case 3:
                {
                    Backend backend = Backend.INSTANCE;

                    throw new NotImplementedError("1.12.2 doesn't support this feature'");
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return state;
    }

    @NotNull
    public static final CPacketResourcePackStatus.Action unwrap(
            @NotNull ICPacketResourcePackStatus.WAction $this$unwrap) {
        CPacketResourcePackStatus.Action action2;

        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$13[$this$unwrap.ordinal()]) {
            case 1:
                {
                    action2 = CPacketResourcePackStatus.Action.SUCCESSFULLY_LOADED;
                    break;
                }
            case 2:
                {
                    action2 = CPacketResourcePackStatus.Action.DECLINED;
                    break;
                }
            case 3:
                {
                    action2 = CPacketResourcePackStatus.Action.FAILED_DOWNLOAD;
                    break;
                }
            case 4:
                {
                    action2 = CPacketResourcePackStatus.Action.ACCEPTED;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return action2;
    }

    @NotNull
    public static final CPacketEntityAction.Action unwrap(
            @NotNull ICPacketEntityAction.WAction $this$unwrap) {
        CPacketEntityAction.Action action2;

        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$14[$this$unwrap.ordinal()]) {
            case 1:
                {
                    action2 = CPacketEntityAction.Action.START_SNEAKING;
                    break;
                }
            case 2:
                {
                    action2 = CPacketEntityAction.Action.STOP_SNEAKING;
                    break;
                }
            case 3:
                {
                    action2 = CPacketEntityAction.Action.STOP_SLEEPING;
                    break;
                }
            case 4:
                {
                    action2 = CPacketEntityAction.Action.START_SPRINTING;
                    break;
                }
            case 5:
                {
                    action2 = CPacketEntityAction.Action.STOP_SPRINTING;
                    break;
                }
            case 6:
                {
                    action2 = CPacketEntityAction.Action.OPEN_INVENTORY;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return action2;
    }

    @NotNull
    public static final EntityEquipmentSlot toEntityEquipmentSlot(int $this$toEntityEquipmentSlot) {
        EntityEquipmentSlot entityEquipmentSlot;

        switch ($this$toEntityEquipmentSlot) {
            case 0:
                {
                    entityEquipmentSlot = EntityEquipmentSlot.FEET;
                    break;
                }
            case 1:
                {
                    entityEquipmentSlot = EntityEquipmentSlot.LEGS;
                    break;
                }
            case 2:
                {
                    entityEquipmentSlot = EntityEquipmentSlot.CHEST;
                    break;
                }
            case 3:
                {
                    entityEquipmentSlot = EntityEquipmentSlot.HEAD;
                    break;
                }
            case 4:
                {
                    entityEquipmentSlot = EntityEquipmentSlot.MAINHAND;
                    break;
                }
            case 5:
                {
                    entityEquipmentSlot = EntityEquipmentSlot.OFFHAND;
                    break;
                }
            default:
                {
                    throw new IllegalArgumentException("Invalid armorType " + $this$toEntityEquipmentSlot);
                }
        }
        return entityEquipmentSlot;
    }

    @NotNull
    public static final ClickType toClickType(int $this$toClickType) {
        ClickType clickType;

        switch ($this$toClickType) {
            case 0:
                {
                    clickType = ClickType.PICKUP;
                    break;
                }
            case 1:
                {
                    clickType = ClickType.QUICK_MOVE;
                    break;
                }
            case 2:
                {
                    clickType = ClickType.SWAP;
                    break;
                }
            case 3:
                {
                    clickType = ClickType.CLONE;
                    break;
                }
            case 4:
                {
                    clickType = ClickType.THROW;
                    break;
                }
            case 5:
                {
                    clickType = ClickType.QUICK_CRAFT;
                    break;
                }
            case 6:
                {
                    clickType = ClickType.PICKUP_ALL;
                    break;
                }
            default:
                {
                    throw new IllegalArgumentException("Invalid mode " + $this$toClickType);
                }
        }
        return clickType;
    }

    public static final int toInt(@NotNull ClickType $this$toInt) {
        int intValue;

        Intrinsics.checkParameterIsNotNull((Object) $this$toInt, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$15[$this$toInt.ordinal()]) {
            case 1:
                {
                    intValue = 0;
                    break;
                }
            case 2:
                {
                    intValue = 1;
                    break;
                }
            case 3:
                {
                    intValue = 2;
                    break;
                }
            case 4:
                {
                    intValue = 3;
                    break;
                }
            case 5:
                {
                    intValue = 4;
                    break;
                }
            case 6:
                {
                    intValue = 5;
                    break;
                }
            case 7:
                {
                    intValue = 6;
                    break;
                }
            default:
                {
                    throw new IllegalArgumentException("Invalid mode " + (Object)((Object) $this$toInt));
                }
        }
        return intValue;
    }

    @NotNull
    public static final EnumHand unwrap(@NotNull WEnumHand $this$unwrap) {
        EnumHand enumHand;

        Intrinsics.checkParameterIsNotNull((Object) $this$unwrap, "");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$16[$this$unwrap.ordinal()]) {
            case 1:
                {
                    enumHand = EnumHand.MAIN_HAND;
                    break;
                }
            case 2:
                {
                    enumHand = EnumHand.OFF_HAND;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return enumHand;
    }
}
