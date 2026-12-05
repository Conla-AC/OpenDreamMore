package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

final class EntityLivingBaseImpl$activePotionEffects$1 extends FunctionReference
        implements Function1 {
    public static final EntityLivingBaseImpl$activePotionEffects$1 INSTANCE = new EntityLivingBaseImpl$activePotionEffects$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((IPotionEffect) value);
    }

    @NotNull
    public final PotionEffect invoke(@NotNull IPotionEffect iPotionEffect) {
        Intrinsics.checkParameterIsNotNull(iPotionEffect, "");

        return ((PotionEffectImpl) iPotionEffect).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(PotionEffectImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/potion/IPotionEffect;)Lnet/minecraft/potion/PotionEffect;";
    }

    EntityLivingBaseImpl$activePotionEffects$1() {
        super(1);
    }
}
