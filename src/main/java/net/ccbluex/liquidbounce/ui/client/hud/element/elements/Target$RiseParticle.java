package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import org.jetbrains.annotations.NotNull;

public final class Target$RiseParticle {
    @NotNull private final Color color;
    private final int be;
    private final long time;
    private final int of;
    private final int a;

    @NotNull
    public final Color getColor() {
        return this.color;
    }

    public final int be() {
        return this.be;
    }

    public final long getTime() {
        return this.time;
    }

    public final int of() {
        return this.of;
    }

    public final int a() {
        return this.a;
    }

    public Target$RiseParticle() {
        this.color = ColorUtils.rainbow(RandomUtils.nextInt(0, 30));
        this.be = RandomUtils.nextInt(150, 255);
        this.time = System.currentTimeMillis();
        this.of = RandomUtils.nextInt(-50, 50);
        this.a = RandomUtils.nextInt(-50, 50);
    }
}
