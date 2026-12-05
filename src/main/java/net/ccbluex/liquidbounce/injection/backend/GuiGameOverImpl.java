package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiGameOver;
import net.minecraft.client.gui.GuiGameOver;
import org.jetbrains.annotations.NotNull;

public final class GuiGameOverImpl<T extends GuiGameOver> extends GuiScreenImpl<T>
        implements IGuiGameOver {
    @Override
    public int getEnableButtonsTimer() {
        return ((GuiGameOver) this.getWrapped()).field_146347_a;
    }

    public GuiGameOverImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
