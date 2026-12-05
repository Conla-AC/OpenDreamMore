package net.ccbluex.liquidbounce.ui.client.cape;

import java.io.IOException;
import java.util.List;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.ui.client.accounts.AltAccountManagerScreen;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.system.SystemTrayNotifier;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

public final class CapeSettingsScreen extends WrappedGuiScreen {
    private IGuiButton be;
    private IGuiTextField and;
    private String of;
    private final AltAccountManagerScreen a;
    @NotNull private static String in;
    private static boolean to;
    public static final CapeSettingsCompanion the;

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);

        this.be = MinecraftInstance.classProvider.createGuiButton(1, ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 100, 105, "Disable Cape");

        List<IGuiButton> list = ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList();

        IGuiButton iGuiButton2 = this.be;
        if (iGuiButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        list.add(iGuiButton2);

        ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                2,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2
                                        - 100,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 4
                                        + 96,
                                "Donate to get Cape"));

        ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                0,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2
                                        - 100,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 4
                                        + 120,
                                "Back"));
        IFontRenderer iFontRenderer = FontCatalog.and;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");

        this.and = MinecraftInstance.classProvider.createGuiPasswordField(666, iFontRenderer, ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 100, 80, 200, 20);

        IGuiTextField iGuiTextField2 = this.and;
        if (iGuiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiTextField2.setFocused(true);

        IGuiTextField iGuiTextField3 = this.and;
        if (iGuiTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiTextField3.setMaxStringLength(Integer.MAX_VALUE);

        IGuiTextField iGuiTextField4 = this.and;
        if (iGuiTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiTextField4.setText(in);
        super.initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float f) {
        ((WrappedGuiScreen) this).getRepresentedScreen().drawBackground(0);

        RenderUtilities.of(
                30.0F,
                30.0F,
                (float) ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() - 30.0F,
                (float) ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() - 30.0F,
                Integer.MIN_VALUE);

        FontCatalog.be.drawCenteredString("Donator Cape", (float)((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2.0f, 36.0F, 0xFFFFFF);

        FontCatalog.be.drawCenteredString(
                this.of,
                (float) ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2.0f,
                (float) ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 4.0F + 80.0F,
                0xFFFFFF);

        IGuiTextField iGuiTextField = this.and;
        if (iGuiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiTextField.drawTextBox();

        FontCatalog.and.drawCenteredString("§7Transfer Code:", (float)((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2.0f - 65.0F, 66.0F, 0xFFFFFF);

        IGuiButton iGuiButton = this.be;
        if (iGuiButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiButton.setDisplayString(!to ? "Enable Cape" : "Disable Cape");
        super.drawScreen(mouseX, mouseY, f);
    }

    @Override
    public void actionPerformed(@NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "");
        if (!iGuiButton.getEnabled()) {
            return;
        }
        switch (iGuiButton.getId()) {
            default:
                {
                    return;
                }
            case 0:
                {
                    AltAccountManagerScreen person2 = this.a;
                    MinecraftInstance.mc.displayGuiScreen(((WrappedGuiScreen) person2).getRepresentedScreen());
                    return;
                }
            case 1:
                {
                    IGuiButton iGuiButton2 = this.be;
                    if (iGuiButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    }
                    iGuiButton2.setEnabled(false);
                    ThreadsKt.thread(true, false, null, null, -1, new CapeToggleRequest(this));
                    return;
                }
            case 2:
        }
        SystemTrayNotifier.the("https://donate.liquidbounce.net");
    }

    @Override
    public void keyTyped(char c, int keyCode) {
        if (1 != keyCode) {
            IGuiTextField iGuiTextField = this.and;
            if (iGuiTextField == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            if (iGuiTextField.isFocused()) {
                IGuiTextField iGuiTextField2 = this.and;
                if (iGuiTextField2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                iGuiTextField2.textboxKeyTyped(c, keyCode);
            }
            try {
                super.keyTyped(c, keyCode);
            } catch (IOException exception) {
                throw Throwables.rethrow(exception);
            }
            return;
        }

        AltAccountManagerScreen person2 = this.a;
        MinecraftInstance.mc.displayGuiScreen(((WrappedGuiScreen) person2).getRepresentedScreen());
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        IGuiTextField iGuiTextField = this.and;
        if (iGuiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiTextField.mouseClicked(mouseX, mouseY, mouseButton);
        try {
            super.mouseClicked(mouseX, mouseY, mouseButton);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    @Override
    public void updateScreen() {
        IGuiTextField iGuiTextField = this.and;
        if (iGuiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        iGuiTextField.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        String text;

        Keyboard.enableRepeatEvents(false);

        IGuiTextField iGuiTextField = this.and;
        if (iGuiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        in = text = iGuiTextField.getText();
        super.onGuiClosed();
    }

    public CapeSettingsScreen(@NotNull AltAccountManagerScreen person2) {
        Intrinsics.checkParameterIsNotNull(person2, "");
        this.a = person2;
        this.of = "";
    }

    static {
        String text;
        the = new CapeSettingsCompanion(null);
        in = text = "";
        to = true;
    }

    public static final IGuiTextField the(CapeSettingsScreen history2) {
        IGuiTextField iGuiTextField = history2.and;
        if (iGuiTextField != null) return iGuiTextField;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return iGuiTextField;
    }

    public static final void the(CapeSettingsScreen history2, IGuiTextField iGuiTextField) {
        history2.and = iGuiTextField;
    }

    public static final String be(CapeSettingsScreen history2) {
        return history2.of;
    }

    public static final void the(CapeSettingsScreen history2, String text) {
        history2.of = text;
    }

    public static final IGuiButton and(CapeSettingsScreen history2) {
        IGuiButton iGuiButton = history2.be;
        if (iGuiButton != null) return iGuiButton;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return iGuiButton;
    }

    public static final void the(CapeSettingsScreen history2, IGuiButton iGuiButton) {
        history2.be = iGuiButton;
    }

    public static final String the() {
        return in;
    }

    public static final void the(String text) {
        String text2;
        in = text2 = text;
    }

    public static final boolean be() {
        return to;
    }

    public static final void the(boolean flag) {
        to = flag;
    }
}
