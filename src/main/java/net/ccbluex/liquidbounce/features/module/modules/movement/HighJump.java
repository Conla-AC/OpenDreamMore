package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "HighJump",
        description = "Allows you to jump higher.",
        category = ModuleCategory.MOVEMENT)
public final class HighJump extends Module {
    private final FloatValue heightValue;
    private final ListValue modeValue;
    private final BoolValue onlyGlassPaneValue;

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (!(Boolean) this.onlyGlassPaneValue.get()
                || MinecraftInstance.classProvider.isBlockPane(BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY(), player.getPosZ())))) {
            String mode = (String) this.modeValue.get();

            if (mode == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text = mode.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            mode = text;
            int intValue = mode.hashCode();

            switch (intValue) {
                case 92570112:
                    boolean flag = mode.equals("aacv3");
                    byte byteValue = 0;
                    if (flag) {

                        if (player.getOnGround()) {
                            return;
                        }

                        player.setMotionY(player.getMotionY() + 0.059D);
                    }
                    break;
                case 99206:
                    boolean flag2 = mode.equals("dac");
                    byte byteValue2 = 0;
                    if (flag2 && !player.getOnGround()) {
                        player.setMotionY(player.getMotionY() + 0.049999D);
                    }
                    break;
                case -1339126929:
                    boolean flag3 = mode.equals("damage");
                    boolean flag4 = false;
                    if (flag3 && player.getHurtTime() > 0 && player.getOnGround()) {
                        player.setMotionY(player.getMotionY() + 0.42F * ((Number) this.heightValue.get()).floatValue());
                    }
                    break;
                case -1362669950:
                    boolean flag5 = mode.equals("mineplex");
                    byte byteValue3 = 0;
                    if (flag5 && !player.getOnGround()) {
                        MovementUtils.strafe(0.35F);
                    }
            }
        }
    }

    @EventTarget
    public final void onMove(@Nullable MoveEvent moveEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (((Boolean) ((Value) this.onlyGlassPaneValue).get()).booleanValue()
                && !MinecraftInstance.classProvider.isBlockPane(BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY(), player.getPosZ()))))
            return;
        if (player.getOnGround()) {
            return;
        }

        String mode = (String) ((Value) this.modeValue).get();

        if (mode == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text = mode.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");

        if (!Intrinsics.areEqual("mineplex", text)) {
            return;
        }

        player.setMotionY(player.getMotionY() + (player.getFallDistance() != 0.0f ? 0.05D : 0.0499D));
    }

    @EventTarget
    public final void onJump(@NotNull JumpEvent jumpEvent) {
        Intrinsics.checkParameterIsNotNull(jumpEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        if (((Boolean) ((Value) this.onlyGlassPaneValue).get()).booleanValue()
                && !MinecraftInstance.classProvider.isBlockPane(BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY(), player.getPosZ())))) {
            return;
        }

        String mode = (String) ((Value) this.modeValue).get();

        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            case "mineplex":
                {
                    break;
                }
            case "vanilla":
                {
                    Number number = (Number) ((Value) this.heightValue).get();

                    jumpEvent.setMotion(jumpEvent.getMotion() * number.floatValue());
                    return;
                }
            default:
                {
                    // Preserve unequal strings that collide with an original hash bucket.
                    if (mode.hashCode() == -1362669950) {

                        return;
                    }
                    if (mode.hashCode() == 233102203) {

                        return;
                    }
                    break;
                }
        }

        jumpEvent.setMotion(0.47F);
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public HighJump() {
        this.heightValue = new FloatValue("Height", 2.0f, 1.1F, 5.0F);
        String[] stringArray = new String[] {"Vanilla", "Damage", "AACv3", "DAC", "Mineplex"};

        this.modeValue = new ListValue("Mode", stringArray, "Vanilla");
        this.onlyGlassPaneValue = new BoolValue("OnlyGlassPane", false);
    }
}
