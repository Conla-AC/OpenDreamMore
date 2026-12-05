package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.IParticleManager;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.EnumParticleTypes;
import org.jetbrains.annotations.NotNull;

public final class ParticleManagerImpl implements IParticleManager {
    @NotNull private final ParticleManager wrapped;

    @Override
    public void emitParticleAtEntity(@NotNull IEntity entity, @NotNull EnumParticleTypes buffer) {
        Intrinsics.checkParameterIsNotNull(entity, "");
        Intrinsics.checkParameterIsNotNull(buffer, "");

        this.wrapped.func_178926_a(((EntityImpl) entity).getWrapped(), buffer);
    }

    @Override
    public void spawnEffectParticle(
            int particleID,
            double posX,
            double posY,
            double posZ,
            double motionX,
            double motionY,
            double motionZ,
            int StateId) {
        this.wrapped.func_178927_a(particleID, posX, posY, posZ, motionX, motionY, motionZ, StateId);
    }

    @NotNull
    public final ParticleManager getWrapped() {
        return this.wrapped;
    }

    public ParticleManagerImpl(@NotNull ParticleManager wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
