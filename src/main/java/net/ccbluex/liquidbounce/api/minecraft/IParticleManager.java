package net.ccbluex.liquidbounce.api.minecraft;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.minecraft.util.EnumParticleTypes;
import org.jetbrains.annotations.NotNull;

public interface IParticleManager {
    public void emitParticleAtEntity(
            @NotNull IEntity entity, @NotNull EnumParticleTypes enumParticleTypes);

    public void spawnEffectParticle(
            int intValue,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4,
            double doubleValue5,
            double doubleValue6,
            int intValue2);
}
