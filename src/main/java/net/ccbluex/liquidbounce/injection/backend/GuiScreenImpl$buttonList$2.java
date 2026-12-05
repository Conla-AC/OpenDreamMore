package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.minecraft.client.gui.GuiButton;
import org.jetbrains.annotations.NotNull;

final class GuiScreenImpl$buttonList$2 extends FunctionReference implements Function1 {
    public static final GuiScreenImpl$buttonList$2 INSTANCE = new GuiScreenImpl$buttonList$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((GuiButton) value);
    }

    @NotNull
    public final IGuiButton invoke(@NotNull GuiButton guiButton) {
        Intrinsics.checkParameterIsNotNull(guiButton, "");

        return new GuiButtonImpl(guiButton);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(GuiButtonImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/client/gui/GuiButton;)Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;";
    }

    GuiScreenImpl$buttonList$2() {
        super(1);
    }
}
