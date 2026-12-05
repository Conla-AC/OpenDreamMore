package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "HytAutoVelocity", description = "Uses the current Velocity settings while enabled.", category = ModuleCategory.HYT)
public final class KbHelper extends Module {
    private boolean ownsVelocityState;

    @EventTarget
    public final void UpdateEvent(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        // The supplied input only threw an unconditional NPE here. This is an
        // explicit functional reconstruction, not a claim about lost original logic.
        Module velocity = LiquidBounce.INSTANCE.getModuleManager().requireModule(Velocity.class);
        if (!velocity.getState()) velocity.setState(true);
    }

    @Override
    public void onEnable() {
        Module velocity = LiquidBounce.INSTANCE.getModuleManager().requireModule(Velocity.class);
        this.ownsVelocityState = !velocity.getState();
        velocity.setState(true);
        if (!velocity.getState()) throw new IllegalStateException("Velocity could not be enabled");
    }

    @Override
    public void onDisable() {
        if (this.ownsVelocityState) {
            LiquidBounce.INSTANCE.getModuleManager().requireModule(Velocity.class).setState(false);
            this.ownsVelocityState = false;
        }
    }
}
