package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.minecraft.client.gui.GuiButton;
import org.jetbrains.annotations.NotNull;

final class GuiScreenImpl$buttonList$1 extends FunctionReference implements Function1 {
    public static final GuiScreenImpl$buttonList$1 INSTANCE = new GuiScreenImpl$buttonList$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((IGuiButton) value);
    }

    @NotNull
    public final GuiButton invoke(@NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "");

        return ((GuiButtonImpl) iGuiButton).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(GuiButtonImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;)Lnet/minecraft/client/gui/GuiButton;";
    }

    GuiScreenImpl$buttonList$1() {
        super(1);
    }
}
