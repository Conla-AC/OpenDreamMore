package net.ccbluex.liquidbounce.api.util;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

public abstract class WrappedGuiScreen extends MinecraftInstance {
    @NotNull public IGuiScreen representedScreen;

    @NotNull
    public final IGuiScreen getRepresentedScreen() {
        IGuiScreen iGuiScreen = this.representedScreen;
        if (iGuiScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        return iGuiScreen;
    }

    public final void setRepresentedScreen(@NotNull IGuiScreen iGuiScreen) {
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "");
        this.representedScreen = iGuiScreen;
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        IGuiScreen iGuiScreen = this.representedScreen;
        if (iGuiScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiScreen.superDrawScreen(mouseX, mouseY, partialTicks);
    }

    public void initGui() {}

    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        IGuiScreen iGuiScreen = this.representedScreen;
        if (iGuiScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiScreen.superMouseClicked(mouseX, mouseY, mouseButton);
    }

    public void updateScreen() {}

    public void handleMouseInput() throws IOException {
        IGuiScreen iGuiScreen = this.representedScreen;
        if (iGuiScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiScreen.superHandleMouseInput();
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException {
        IGuiScreen iGuiScreen = this.representedScreen;
        if (iGuiScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiScreen.superKeyTyped(typedChar, keyCode);
    }

    public void actionPerformed(@NotNull IGuiButton button) throws IOException {
        Intrinsics.checkParameterIsNotNull(button, "");
    }

    public void onGuiClosed() {}

    public void mouseReleased(int mouseX, int mouseY, int state) {
        IGuiScreen iGuiScreen = this.representedScreen;
        if (iGuiScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiScreen.superMouseReleased(mouseX, mouseY, state);
    }

    public boolean doesGuiPauseGame() {
        return false;
    }
}
