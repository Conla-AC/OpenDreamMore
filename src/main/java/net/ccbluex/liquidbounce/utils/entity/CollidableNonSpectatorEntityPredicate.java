package net.ccbluex.liquidbounce.utils.entity;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.Nullable;

final class CollidableNonSpectatorEntityPredicate extends Lambda implements Function1 {
    public static final CollidableNonSpectatorEntityPredicate the;

    public Object invoke(Object value) {
        return this.the((IEntity) value);
    }

    public final boolean the(@Nullable IEntity iEntity) {
        if (iEntity == null) {
            return false;
        }
        if (MinecraftInstance.classProvider.isEntityPlayer(iEntity)
                && iEntity.asEntityPlayer().isSpectator()) {
            return false;
        }
        return iEntity.canBeCollidedWith();
    }

    CollidableNonSpectatorEntityPredicate() {
        super(1);
    }

    static {
        the = new CollidableNonSpectatorEntityPredicate();
    }
}
