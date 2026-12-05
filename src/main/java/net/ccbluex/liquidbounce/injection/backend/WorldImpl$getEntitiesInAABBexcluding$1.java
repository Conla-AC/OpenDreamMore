package net.ccbluex.liquidbounce.injection.backend;

import com.google.common.base.Predicate;
import kotlin.jvm.functions.Function1;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.minecraft.entity.Entity;

final class WorldImpl$getEntitiesInAABBexcluding$1<T> implements Predicate<Entity> {
    final Function1 $predicate;

    public final boolean apply(Entity entity) {
        Object value = entity == null ? null : (IEntity) new EntityImpl<Entity>(entity);
        return ((Boolean) this.$predicate.invoke(value)).booleanValue();
    }

    WorldImpl$getEntitiesInAABBexcluding$1(Function1 predicate) {
        this.$predicate = predicate;
    }
}
