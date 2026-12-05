package net.ccbluex.liquidbounce.injection.backend.utils;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.injection.backend.BackendWrapperCtorChecks;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;

public final class GuiPasswordField extends GuiTextField {
    @Override
    public void func_146194_f() {
        String realText = this.func_146179_b();
        StringBuilder textBuilder = new StringBuilder();
        int i = 0;
        String text = this.func_146179_b();
        Intrinsics.checkExpressionValueIsNotNull(text, "");

        for (int intValue = text.length(); i < intValue; i++) {
            textBuilder.append('*');
        }

        this.func_146180_a(textBuilder.toString());
        super.func_146194_f();
        this.func_146180_a(realText);
    }

    public GuiPasswordField(
            int componentId,
            @NotNull FontRenderer fontrendererObj,
            int x,
            int y,
            int par5Width,
            int par6Height) {
        super(componentId, BackendWrapperCtorChecks.require(fontrendererObj), x, y, par5Width, par6Height);
    }
}
