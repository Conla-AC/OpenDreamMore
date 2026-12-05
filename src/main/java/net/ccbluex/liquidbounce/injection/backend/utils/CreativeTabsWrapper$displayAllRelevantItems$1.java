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

final class CreativeTabsWrapper$displayAllRelevantItems$1 extends FunctionReference
        implements Function1 {
    public static final CreativeTabsWrapper$displayAllRelevantItems$1 INSTANCE = new CreativeTabsWrapper$displayAllRelevantItems$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((IItemStack) value);
    }

    @NotNull
    public final ItemStack invoke(@NotNull IItemStack iItemStack) {
        Intrinsics.checkParameterIsNotNull(iItemStack, "");

        return ((ItemStackImpl) iItemStack).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(ItemStackImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;)Lnet/minecraft/item/ItemStack;";
    }

    CreativeTabsWrapper$displayAllRelevantItems$1() {
        super(1);
    }
}
