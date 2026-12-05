package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.IParticleManager;
import net.minecraft.client.particle.ParticleManager;
import org.jetbrains.annotations.NotNull;

public final class ParticleManagerImplKt {
    @NotNull
    public static final ParticleManager unwrap(@NotNull IParticleManager $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ParticleManagerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IParticleManager wrap(@NotNull ParticleManager $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ParticleManagerImpl($this$wrap);
    }
}
