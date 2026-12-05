package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "ProphuntESP",
        description = "Allows you to see disguised players in PropHunt.",
        category = ModuleCategory.RENDER)
public final class ProphuntESP extends Module {
    @NotNull private final Map<WBlockPos, Long> blocks;
    private final IntegerValue rValue;
    private final IntegerValue gValue;
    private final IntegerValue bValue;
    private final BoolValue rainbowValue;

    @NotNull
    public final Map getBlocks() {
        return this.blocks;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onDisable() {
        Map<WBlockPos, Long> map = this.blocks;

        synchronized (map) {
            try {
                this.blocks.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventTarget
    public final void onRender3D(@Nullable Render3DEvent render3DEvent) {
        Color color;

        if (!((Boolean) ((Value) this.rainbowValue).get()).booleanValue()) {
            Number number = (Number) ((Value) this.rValue).get();

            Number number2 = (Number) ((Value) this.gValue).get();

            Number number3 = (Number) ((Value) this.bValue).get();

            color = new Color(number.intValue(), number2.intValue(), number3.intValue());
        } else {
            color = ColorUtils.rainbow();
        }
        Color color3 = color;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
            if (!MinecraftInstance.classProvider.isEntityFallingBlock(MinecraftInstance.classProvider.isEntityFallingBlock(iEntity))) continue;
            RenderUtilities.the(iEntity, color3, true);
        }

        Map<WBlockPos, Long> map = this.blocks;

        synchronized (map) {
            try {
                Iterator iterator2 = this.blocks.entrySet().iterator();
                while (true) {
                    if (!iterator2.hasNext()) {
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    Map.Entry entry = (Map.Entry) iterator2.next();
                    Number number = (Number) entry.getValue();
                    if (System.currentTimeMillis() - number.longValue() <= 2000L) {
                        RenderUtilities.the((WBlockPos) entry.getKey(), color3, true);
                        continue;
                    }
                    iterator2.remove();
                }
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
        }
    }

    public ProphuntESP() {
        this.blocks = new HashMap();
        this.rValue = new IntegerValue("R", 0, 0, 255);
        this.gValue = new IntegerValue("G", 90, 0, 255);
        this.bValue = new IntegerValue("B", 255, 0, 255);
        this.rainbowValue = new BoolValue("Rainbow", false);
    }
}
