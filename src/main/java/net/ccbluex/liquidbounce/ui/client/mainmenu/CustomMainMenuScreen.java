package net.ccbluex.liquidbounce.ui.client.mainmenu;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.ui.client.accounts.AltAccountManagerScreen;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import org.jetbrains.annotations.NotNull;

public final class CustomMainMenuScreen extends WrappedGuiScreen {
    @Override
    public void initGui() {
        int intValue = (int)((double)((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 3.5D);

        List<IGuiButton> list = ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList();

        int intValue2 = ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 50;
        String text = I18n.func_135052_a("Singleplayer", new Object[0]);
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        list.add(MinecraftInstance.classProvider.createGuiButton(1, intValue2, intValue, 100, 20, text));

        List<IGuiButton> list2 = ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList();

        int intValue3 = ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 50;
        String text2 = I18n.func_135052_a("Multiplayer", new Object[0]);
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        list2.add(MinecraftInstance.classProvider.createGuiButton(2, intValue3, intValue + 24, 100, 20, text2));

        ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                100,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2
                                        - 50,
                                intValue + 48,
                                100,
                                20,
                                "AltManager"));

        List<IGuiButton> list3 = ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList();

        int intValue4 = ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 50;
        String text3 = I18n.func_135052_a("Options...", new Object[0]);
        Intrinsics.checkExpressionValueIsNotNull(text3, "");
        list3.add(MinecraftInstance.classProvider.createGuiButton(0, intValue4, intValue + 72, 100, 20, text3));

        List<IGuiButton> list4 = ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList();

        int intValue5 = ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 50;
        String text4 = I18n.func_135052_a("Quit Game", new Object[0]);
        Intrinsics.checkExpressionValueIsNotNull(text4, "");
        list4.add(MinecraftInstance.classProvider.createGuiButton(4, intValue5, intValue + 96, 100, 20, text4));
        super.initGui();
    }

    @Override
    public void drawScreen(int intValue, int intValue2, float f) {
        ScaledResolution scaledResolution = new ScaledResolution(CustomMainMenuScreen.the());

        int intValue3 = (int)((double)((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 3.5D);
        RenderUtilities.the(MinecraftInstance.classProvider.createResourceLocation("more/bg.png"), 0, 0, scaledResolution.func_78326_a(), scaledResolution.func_78328_b());
        FontCatalog.I.drawCenteredStringWithShadow("More", (float) scaledResolution.func_78326_a() / 2.0f, (float) intValue3 - 30.0F, -1);

        ((WrappedGuiScreen) this).getRepresentedScreen().superDrawScreen(intValue, intValue2, f);
    }

    @Override
    public void actionPerformed(@NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "");
        switch (iGuiButton.getId()) {
            case 0:
                {
                    MinecraftInstance.mc.displayGuiScreen(
                            MinecraftInstance.classProvider.createGuiOptions(((WrappedGuiScreen) this).getRepresentedScreen(), MinecraftInstance.mc.getGameSettings()));
                    return;
                }
            case 1:
                {
                    MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.createGuiSelectWorld(((WrappedGuiScreen) this).getRepresentedScreen()));
                    return;
                }
            case 2:
                {
                    MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.createGuiMultiplayer(((WrappedGuiScreen) this).getRepresentedScreen()));
                    return;
                }
            case 4:
                {
                    MinecraftInstance.mc.shutdown();
                    return;
                }
            case 100:
                {
                    MinecraftInstance.mc.displayGuiScreen(
                            MinecraftInstance.classProvider.wrapGuiScreen(new AltAccountManagerScreen(((WrappedGuiScreen) this).getRepresentedScreen())));
                    return;
                }
        }
    }

    public static final Minecraft the() {
        return MinecraftInstance.minecraft;
    }
}
