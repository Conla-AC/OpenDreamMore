package net.ccbluex.liquidbounce.event;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import org.jetbrains.annotations.NotNull;

public final class RenderEntityEvent extends Event {
    @NotNull private final IEntity entity;
    private final double be;
    private final double and;
    private final double of;
    private final float a;
    private final float in;

    @NotNull
    public final IEntity getEntity() {
        return this.entity;
    }

    public final double be() {
        return this.be;
    }

    public final double and() {
        return this.and;
    }

    public final double of() {
        return this.of;
    }

    public final float a() {
        return this.a;
    }

    public final float in() {
        return this.in;
    }

    public RenderEntityEvent(
            @NotNull IEntity iEntity,
            double d,
            double doubleValue,
            double doubleValue2,
            float f,
            float floatValue) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        this.entity = iEntity;
        this.be = d;
        this.and = doubleValue;
        this.of = doubleValue2;
        this.a = f;
        this.in = floatValue;
    }
}
