package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "NoWeb",
        description = "Prevents you from getting slowed down in webs.",
        category = ModuleCategory.MOVEMENT)
public final class NoWeb extends Module {
    private final ListValue modeValue;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IEntityPlayerSP player;

        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) return;
        player = player2;
        if (!player.isInWeb()) return;
        String mode = (String) ((Value) this.modeValue).get();
        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            case "rewi":
                {
                    break;
                }
            case "aac":
                {
                    player.setJumpMovementFactor(0.59F);

                    if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown())
                        return;
                    player.setMotionY(0.0);
                    return;
                }
            case "laac":
                {
                    player.setJumpMovementFactor(player.getMovementInput().getMoveStrafe() == 0.0f ? 1.21F : 1.0f);

                    if (!MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                        player.setMotionY(0.0);
                    }

                    if (!player.getOnGround()) {
                        return;
                    }
                    player.jump();
                    return;
                }
            case "none":
                {
                    player.setInWeb(false);
                    return;
                }
            default:
                {
                    if (mode.hashCode() == 3497029 || mode.hashCode() == 3313751) {

                        return;
                    }
                    if (mode.hashCode() == 96323) {

                        return;
                    }
                    if (mode.hashCode() == 3387192) {

                        return;
                    }

                    player.setJumpMovementFactor(0.59F);

                    if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown())
                        return;
                    player.setMotionY(0.0);
                    return;
                }
        }

        player.setJumpMovementFactor(0.42F);

        if (!player.getOnGround()) {
            return;
        }
        player.jump();
        return;
    }

    @Override
    @Nullable
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public NoWeb() {
        this.modeValue = new ListValue("Mode", new String[] {"None", "AAC", "LAAC", "Rewi"}, "None");
    }
}
