package net.ccbluex.liquidbounce.injection.backend.utils;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImplKt;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

final class CreativeTabsWrapper$displayAllRelevantItems$2 extends FunctionReference
        implements Function1 {
    public static final CreativeTabsWrapper$displayAllRelevantItems$2 INSTANCE = new CreativeTabsWrapper$displayAllRelevantItems$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((ItemStack) value);
    }

    @NotNull
    public final IItemStack invoke(@NotNull ItemStack itemStack) {
        Intrinsics.checkParameterIsNotNull(itemStack, "");

        return new ItemStackImpl(itemStack);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(ItemStackImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/item/ItemStack;)Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;";
    }

    CreativeTabsWrapper$displayAllRelevantItems$2() {
        super(1);
    }
}
