package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.awt.Color;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.shader.FramebufferShader;
import net.ccbluex.liquidbounce.utils.render.shader.GlowShader;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "Test", description = "awa", category = ModuleCategory.MISC)
public final class Test extends Module {
    @EventTarget
    public final void on2D(@NotNull Render2DEvent render2DEvent) {
        Intrinsics.checkParameterIsNotNull(render2DEvent, "");
        GlowShader baby2 = GlowShader.to;

        float f = render2DEvent.getPartialTicks();

        ((FramebufferShader) baby2).the(f);

        RenderUtilities.the(50, 50, 100, 100, new Color(Integer.MAX_VALUE).getRGB());

        Color color2 = new Color(Integer.MAX_VALUE);

        ((FramebufferShader) baby2).the(color2, 2.5F, 1.0f);
    }
}
