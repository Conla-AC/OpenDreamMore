package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.TickEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AAC2BHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AAC3BHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AAC4BHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AAC4Hop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AAC4SlowHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AAC5BHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AAC6BHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AAC7BHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACBHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACGround;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACGround2;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACHop3_3_13;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACHop3_5_0;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACLowHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACLowHop2;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACLowHop3;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACPort;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACYPort;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.AACYPort2;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.LegitHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.OldAACBHop;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "Speed",
        description = "Allows you to move faster.",
        category = ModuleCategory.MOVEMENT)
public final class Speed extends Module {
    private final SpeedMode[] speedModes;
    @NotNull private final ListValue modeValue;
    @NotNull private final FloatValue customSpeedValue;
    @NotNull private final FloatValue customYValue;
    @NotNull private final FloatValue customTimerValue;
    @NotNull private final BoolValue customStrafeValue;
    @NotNull private final BoolValue customResetXZValue;
    @NotNull private final BoolValue customResetYValue;
    @NotNull private final FloatValue aACPortLengthValue;
    @NotNull private final FloatValue I;
    @NotNull private final FloatValue cubeCraftPortLengthValue;
    @NotNull private final FloatValue mineplexGroundSpeedValue;

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    @NotNull
    public final FloatValue getCustomSpeedValue() {
        return this.customSpeedValue;
    }

    @NotNull
    public final FloatValue getCustomYValue() {
        return this.customYValue;
    }

    @NotNull
    public final FloatValue getCustomTimerValue() {
        return this.customTimerValue;
    }

    @NotNull
    public final BoolValue getCustomStrafeValue() {
        return this.customStrafeValue;
    }

    @NotNull
    public final BoolValue getCustomResetXZValue() {
        return this.customResetXZValue;
    }

    @NotNull
    public final BoolValue getCustomResetYValue() {
        return this.customResetYValue;
    }

    @NotNull
    public final FloatValue getAACPortLengthValue() {
        return this.aACPortLengthValue;
    }

    @NotNull
    public final FloatValue it() {
        return this.I;
    }

    @NotNull
    public final FloatValue I() {
        return this.cubeCraftPortLengthValue;
    }

    @NotNull
    public final FloatValue getMineplexGroundSpeedValue() {
        return this.mineplexGroundSpeedValue;
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (player.isSneaking()) return;
        if (MovementUtils.of()) {
            player.setSprinting(true);
        }
        SpeedMode speedMode = this.getMode();
        if (speedMode == null) return;

        speedMode.and();
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        if (player.isSneaking()) return;

        if (motionEvent.be() != EventState.PRE) {
            return;
        }

        if (MovementUtils.of()) {
            player.setSprinting(true);
        }
        SpeedMode speedMode = this.getMode();
        if (speedMode != null) {
            speedMode.be();
            return;
        }
    }

    @EventTarget
    public final void onMove(@Nullable MoveEvent moveEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.isSneaking()) return;
        SpeedMode speedMode = this.getMode();
        if (speedMode == null) return;

        if (moveEvent == null) {
            Intrinsics.throwNpe();
        }

        speedMode.onMove(moveEvent);
    }

    @EventTarget
    public final void onTick(@Nullable TickEvent tickEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (!player.isSneaking()) {
            SpeedMode speedMode = this.getMode();
            if (speedMode == null) return;

            speedMode.of();
            return;
        }
    }

    @Override
    public void onEnable() {
        if (MinecraftInstance.mc.getThePlayer() != null) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
            SpeedMode speedMode = this.getMode();
            if (speedMode == null) return;

            speedMode.a();
            return;
        }
    }

    @Override
    public void onDisable() {
        if (MinecraftInstance.mc.getThePlayer() != null) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
            SpeedMode speedMode = this.getMode();
            if (speedMode == null) return;

            speedMode.in();
            return;
        }
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    private final SpeedMode getMode() {
        String mode = (String) ((Value) this.modeValue).get();

        SpeedMode[] speedModeArray = this.speedModes;
        int length = speedModeArray.length;
        int index = 0;
        for (; (index < length); index++) {
            SpeedMode speedMode = speedModeArray[index];

            if (StringsKt__StringsJVMKt.equals(speedMode.getModeName(), mode, true))
                return speedMode;
        }
        return null;
    }

    private final String[] getModes() {
        Object value;
        int index;

        List list = new ArrayList();

        Object speedModes = this.speedModes;
        int length = ((SpeedMode[]) speedModes).length;
        for (index = 0; index < length; index += 63) {
            value = ((SpeedMode[]) speedModes)[index];

            list.add(((SpeedMode) value).getModeName());
            index -= 62;
        }
        value = list;

        speedModes = value;
        String[] stringArray = ((List<?>) speedModes).toArray(new String[0]);
        if (stringArray == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return stringArray;
    }

    public Speed() {
        this.speedModes =
                new SpeedMode[] {
                    new AAC4Hop(),
                    new AAC4SlowHop(),
                    new AACBHop(),
                    new AAC2BHop(),
                    new AAC3BHop(),
                    new AAC4BHop(),
                    new AAC5BHop(),
                    new AAC6BHop(),
                    new AAC7BHop(),
                    new AACHop3_3_13(),
                    new AACHop3_5_0(),
                    new AACLowHop(),
                    new AACLowHop2(),
                    new AACLowHop3(),
                    new AACGround(),
                    new AACGround2(),
                    new AACYPort(),
                    new AACYPort2(),
                    new AACPort(),
                    new OldAACBHop(),
                    new LegitHop()
                };
        this.modeValue = new Speed$ModeValue(this, "Mode", this.getModes(), "NCPBHop");
        this.customSpeedValue = new FloatValue("CustomSpeed", 1.6F, 0.2F, 2.0f);
        this.customYValue = new FloatValue("CustomY", 0.0f, 0.0f, 4.0F);
        this.customTimerValue = new FloatValue("CustomTimer", 1.0f, 0.1F, 2.0f);
        this.customStrafeValue = new BoolValue("CustomStrafe", true);
        this.customResetXZValue = new BoolValue("CustomResetXZ", false);
        this.customResetYValue = new BoolValue("CustomResetY", false);
        this.aACPortLengthValue = new FloatValue("AAC-PortLength", 1.0f, 1.0f, 20.0F);
        this.I = new FloatValue("AACGround-Timer", 3.0F, 1.1F, 10.0F);
        this.cubeCraftPortLengthValue = new FloatValue("CubeCraft-PortLength", 1.0f, 0.1F, 2.0f);
        this.mineplexGroundSpeedValue = new FloatValue("MineplexGround-Speed", 0.5F, 0.1F, 1.0f);
    }
}
