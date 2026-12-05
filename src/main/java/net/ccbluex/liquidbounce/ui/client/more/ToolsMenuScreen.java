package net.ccbluex.liquidbounce.ui.client.more;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.jetbrains.annotations.NotNull;

public final class ToolsMenuScreen extends WrappedGuiScreen {
    private final IGuiScreen the;

    @Override
    public void initGui() {
        ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                1,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2
                                        - 100,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 4
                                        + 48
                                        + 25,
                                "Port Scanner"));

        ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                0,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2
                                        - 100,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 4
                                        + 48
                                        + 50
                                        + 5,
                                "Back"));
    }

    @Override
    public void actionPerformed(@NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "");
        switch (iGuiButton.getId()) {
            case 0:
                {
                    MinecraftInstance.mc.displayGuiScreen(this.the);
                    return;
                }
            default:
                {
                    return;
                }
            case 1:
        }

        MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new PortScannerScreen(((WrappedGuiScreen) this).getRepresentedScreen())));
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float f) {
        ((WrappedGuiScreen) this).getRepresentedScreen().drawBackground(0);

        FontCatalog.to.drawCenteredString(
                "Tools",
                (float) ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2.0f,
                (float) ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 8.0F + 5.0F,
                4673984,
                true);
        super.drawScreen(mouseX, mouseY, f);
    }

    @Override
    public void keyTyped(char c, int keyCode) {
        if (1 == keyCode) {
            MinecraftInstance.mc.displayGuiScreen(this.the);
            return;
        }
        try {
            super.keyTyped(c, keyCode);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    public ToolsMenuScreen(@NotNull IGuiScreen iGuiScreen) {
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "");
        this.the = iGuiScreen;
    }
}
