package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.entity.IEnumCreatureAttribute;
import net.minecraft.entity.EnumCreatureAttribute;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EnumCreatureAttributeImpl implements IEnumCreatureAttribute {
    @NotNull private final EnumCreatureAttribute wrapped;

    public boolean equals(@Nullable Object other) {
        return other instanceof EnumCreatureAttributeImpl && ((EnumCreatureAttributeImpl) other).wrapped == this.wrapped;
    }

    @NotNull
    public final EnumCreatureAttribute getWrapped() {
        return this.wrapped;
    }

    public EnumCreatureAttributeImpl(@NotNull EnumCreatureAttribute wrapped) {
        Intrinsics.checkParameterIsNotNull((Object) wrapped, "");
        this.wrapped = wrapped;
    }
}
