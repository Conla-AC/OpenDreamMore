package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

final class EntityLivingBaseImpl$activePotionEffects$2 extends FunctionReference
        implements Function1 {
    public static final EntityLivingBaseImpl$activePotionEffects$2 INSTANCE = new EntityLivingBaseImpl$activePotionEffects$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((PotionEffect) value);
    }

    @NotNull
    public final IPotionEffect invoke(@NotNull PotionEffect potionEffect) {
        Intrinsics.checkParameterIsNotNull(potionEffect, "");

        return new PotionEffectImpl(potionEffect);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(PotionEffectImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/potion/PotionEffect;)Lnet/ccbluex/liquidbounce/api/minecraft/potion/IPotionEffect;";
    }

    EntityLivingBaseImpl$activePotionEffects$2() {
        super(1);
    }
}
