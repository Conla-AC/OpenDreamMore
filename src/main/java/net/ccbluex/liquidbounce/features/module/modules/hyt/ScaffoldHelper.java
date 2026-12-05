package net.ccbluex.liquidbounce.features.module.modules.hyt;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.Module$AutoDisableMode;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.world.Scaffold;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "ScaffoldHelper",
        description = "ScaffoldHelper",
        category = ModuleCategory.HYT,
        autoDisableMode = Module$AutoDisableMode.WORLDCHANGE)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class ScaffoldHelper extends Module {
    @Override
    public void onDisable() {
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Scaffold> type = Scaffold.class;

        he2.getModuleManager().requireModule(type).setState(false);
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Scaffold> type = Scaffold.class;

        Module module2 = he2.getModuleManager().requireModule(type);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.rename.modules.world.Scaffold");
        }
        Scaffold scaffold = (Scaffold) module2;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.isSneaking()) return;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        boolean state = !player2.getOnGround();

        ((Module) scaffold).setState(state);
    }
}
