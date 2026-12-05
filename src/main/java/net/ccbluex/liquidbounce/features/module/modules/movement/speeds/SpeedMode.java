package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

public abstract class SpeedMode extends MinecraftInstance {
    @NotNull private final String modeName;

    public final boolean isActive() {
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Speed> type = Speed.class;

        Speed speed = (Speed) he2.getModuleManager().requireModule(type);
        if (speed == null) return false;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (!player.isSneaking() && ((Module) speed).getState()) {
            return Intrinsics.areEqual((String)((Value) speed.getModeValue()).get(), this.modeName);
        }
        return false;
    }

    public abstract void be();

    public abstract void and();

    public abstract void onMove(@NotNull MoveEvent moveEvent);

    public void of() {}

    public void a() {}

    public void in() {}

    @NotNull
    public final String getModeName() {
        return this.modeName;
    }

    public SpeedMode(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        this.modeName = text;
    }
}
