package net.ccbluex.liquidbounce.features.module.modules.hyt;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.world.Fucker;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.ClickGuiIntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "HytNoFucker", description = "CNM", category = ModuleCategory.HYT)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HytNoFucker extends Module {
    private final ClickGuiIntegerValue blockValue;
    private final int targetId;
    private WBlockPos pos;

    public final int getTargetId() {
        return this.targetId;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {

        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        if (this.pos != null) {
            IExtractedFunctions iExtractedFunctions = this.be();
            WBlockPos blockPos = this.pos;
            if (blockPos == null) {
                Intrinsics.throwNpe();
            }
            IBlock block = BlockUtils.getBlock(blockPos);
            if (block == null) {
                Intrinsics.throwNpe();
            }
            if (iExtractedFunctions.getIdFromBlock(block) == this.targetId) {
                WBlockPos blockPos2 = Fucker.the.getPos();
                if (blockPos2 == null) {
                    Intrinsics.throwNpe();
                }
                if (!(BlockUtils.getCenterDistance(blockPos2) > 7.0D)) return;
            }
        }

        int targetId = this.targetId;

        this.pos = Fucker.the.find(targetId);
    }

    public HytNoFucker() {
        this.blockValue = new ClickGuiIntegerValue("Block", 26);

        this.targetId = ((Number) ((Value) this.blockValue).get()).intValue();
    }

    public static final IExtractedFunctions be() {
        return MinecraftInstance.functions;
    }
}
