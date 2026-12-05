package net.ccbluex.liquidbounce.injection.backend.utils;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.injection.backend.GuiButtonImpl;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GuiScreenWrapper extends GuiScreen {
    @NotNull private final WrappedGuiScreen wrapped;

    @Override
    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.wrapped.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public void func_73866_w_() {
        this.wrapped.initGui();
    }

    @Override
    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) {
        try {
            this.wrapped.mouseClicked(mouseX, mouseY, mouseButton);
        } catch (IOException exception) {
            throw Throwables.<RuntimeException>rethrow(exception);
        }
    }

    @Override
    public void func_73876_c() {
        this.wrapped.updateScreen();
    }

    @Override
    public void func_146274_d() {
        try {
            this.wrapped.handleMouseInput();
        } catch (IOException exception) {
            throw Throwables.<RuntimeException>rethrow(exception);
        }
    }

    @Override
    protected void func_73869_a(char typedChar, int keyCode) {
        try {
            this.wrapped.keyTyped(typedChar, keyCode);
        } catch (IOException exception) {
            throw Throwables.<RuntimeException>rethrow(exception);
        }
    }

    @Override
    protected void func_146284_a(@Nullable GuiButton guiButton) {
        if (guiButton != null) {

            WrappedGuiScreen wrappedGuiScreen = this.wrapped;

            IGuiButton iGuiButton = new GuiButtonImpl(guiButton);
            try {
                wrappedGuiScreen.actionPerformed(iGuiButton);
            } catch (IOException exception) {
                throw Throwables.<RuntimeException>rethrow(exception);
            }
        }
    }

    @Override
    public void func_146281_b() {
        this.wrapped.onGuiClosed();
    }

    @Override
    protected void func_146286_b(int mouseX, int mouseY, int state) {
        this.wrapped.mouseReleased(mouseX, mouseY, state);
    }

    @Override
    public boolean func_73868_f() {
        return this.wrapped.doesGuiPauseGame();
    }

    public final void superMouseReleased(int mouseX, int mouseY, int state) {
        super.func_146286_b(mouseX, mouseY, state);
    }

    public final void superKeyTyped(char typedChar, int keyCode) {
        try {
            super.func_73869_a(typedChar, keyCode);
        } catch (IOException exception) {
            throw Throwables.<RuntimeException>rethrow(exception);
        }
    }

    public final void superHandleMouseInput() {
        try {
            super.func_146274_d();
        } catch (IOException exception) {
            throw Throwables.<RuntimeException>rethrow(exception);
        }
    }

    public final void superMouseClicked(int mouseX, int mouseY, int mouseButton) {
        try {
            super.func_73864_a(mouseX, mouseY, mouseButton);
        } catch (IOException exception) {
            throw Throwables.<RuntimeException>rethrow(exception);
        }
    }

    public final void superDrawScreen(int mouseX, int mouseY, float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }

    @NotNull
    public final WrappedGuiScreen getWrapped() {
        return this.wrapped;
    }

    public GuiScreenWrapper(@NotNull WrappedGuiScreen wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
