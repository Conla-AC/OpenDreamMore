package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "TNTESP",
        description = "Allows you to see ignited TNT blocks through walls.",
        category = ModuleCategory.RENDER)
public final class TNTESP extends Module {
    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");
        IWorldClient world = MinecraftInstance.mc.getTheWorld();
        if (world == null) {
            Intrinsics.throwNpe();
        }

        Iterable loadedEntityList = world.getLoadedEntityList();
        IClassProvider classProvider = MinecraftInstance.classProvider;

        ArrayList valueList = new ArrayList();

        for (Object value : loadedEntityList) {
            if (classProvider.isEntityTNTPrimed(value)) {
                valueList.add(value);
            }
        }

        loadedEntityList = valueList;

        for (Object value2 : loadedEntityList) {
            RenderUtilities.the((IEntity) value2, Color.RED, false);
        }
    }
}
