package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.shader.OutlineShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "ItemESP",
        description = "Allows you to see items through walls.",
        category = ModuleCategory.RENDER)
public final class ItemESP extends Module {
    private final ListValue modeValue;
    private final IntegerValue rValue;
    private final IntegerValue gValue;
    private final IntegerValue bValue;
    private final BoolValue rainbowValue;

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    @EventTarget
    public final void onRender3D(@Nullable Render3DEvent render3DEvent) {
        Color color;

        if (!StringsKt__StringsJVMKt.equals((String) ((Value) this.modeValue).get(), "Box", true))
            return;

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
        Iterator iterator2 = iWorldClient.getLoadedEntityList().iterator();
        while (iterator2.hasNext()) {
            IEntity iEntity = (IEntity) iterator2.next();
            if (!MinecraftInstance.classProvider.isEntityItem(iEntity)
                    && !MinecraftInstance.classProvider.isEntityArrow(iEntity)) {
                continue;
            }
            RenderUtilities.the(iEntity, color3, true);
        }
    }

    @EventTarget
    public final void onRender2D(@NotNull Render2DEvent render2DEvent) {
        Intrinsics.checkParameterIsNotNull(render2DEvent, "");

        if (StringsKt__StringsJVMKt.equals((String) this.modeValue.get(), "ShaderOutline", true)) {
            OutlineShader outlineShader = OutlineShader.to;

            outlineShader.the(render2DEvent.getPartialTicks());

            try {
                IWorldClient world = MinecraftInstance.mc.getTheWorld();
                if (world == null) {
                    Intrinsics.throwNpe();
                }

                for (IEntity entity : world.getLoadedEntityList()) {
                    if (MinecraftInstance.classProvider.isEntityItem(entity)
                            || MinecraftInstance.classProvider.isEntityArrow(entity)) {
                        MinecraftInstance.mc.getRenderManager().renderEntityStatic(entity, render2DEvent.getPartialTicks(), true);
                    }
                }
            } catch (Exception exception) {
                ClientUtils.getLogger().error("An error occurred while rendering all item entities for shader esp", exception);
            }

            Color color;

            outlineShader = OutlineShader.to;
            boolean rainbow = (Boolean) this.rainbowValue.get();
            if (!rainbow) {
                int intValue = ((Number) this.rValue.get()).intValue();

                int intValue2 = ((Number) this.gValue.get()).intValue();

                Number number = (Number) this.bValue.get();
                color = new Color(intValue, intValue2, number.intValue());
            } else {
                color = ColorUtils.rainbow();
            }

            outlineShader.the(color, 1.0F, 1.0F);
        }
    }

    public ItemESP() {
        this.modeValue = new ListValue("Mode", new String[] {"Box", "ShaderOutline"}, "Box");
        this.rValue = new IntegerValue("R", 0, 0, 255);
        this.gValue = new IntegerValue("G", 255, 0, 255);
        this.bValue = new IntegerValue("B", 0, 0, 255);
        this.rainbowValue = new BoolValue("Rainbow", true);
    }
}
