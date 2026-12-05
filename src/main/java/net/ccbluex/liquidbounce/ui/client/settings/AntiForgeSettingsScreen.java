package net.ccbluex.liquidbounce.ui.client.settings;

import java.io.IOException;
import java.util.List;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.features.network.CustomPayloadBrandListener;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;

public class AntiForgeSettingsScreen extends WrappedGuiScreen {
    private final IGuiScreen the;
    private IGuiButton be;
    private IGuiButton and;
    private IGuiButton of;
    private IGuiButton a;

    public AntiForgeSettingsScreen(IGuiScreen iGuiScreen) {
        this.the = iGuiScreen;
    }

    @Override
    public void initGui() {
        byte byteValue;
        byte byteValue2;
        byte byteValue3;
        List buttonList;
        IClassProvider classProvider;
        int intValue;
        int intValue2;
        StringBuilder textBuilder;
        String text;

        byteValue3 = 4;
        byteValue2 = 100;
        byteValue = 2;
        buttonList = this.representedScreen.getButtonList();
        classProvider = MinecraftInstance.classProvider;
        intValue = this.representedScreen.getWidth() / byteValue - byteValue2;
        intValue2 = this.representedScreen.getHeight() / byteValue3;
        intValue2 += 35;
        textBuilder = new StringBuilder();
        textBuilder = textBuilder.append("Enabled (");
        textBuilder = textBuilder.append(CustomPayloadBrandListener.the ? "On" : "Off");
        StringBuilder textBuilder2 = textBuilder;
        IGuiButton guiButton;
        IGuiButton guiButton2 = guiButton = classProvider.createGuiButton(1, intValue, intValue2, textBuilder2.append(")").toString());
        this.be = guiButton;
        buttonList.add(guiButton2);
        buttonList = this.representedScreen.getButtonList();
        classProvider = MinecraftInstance.classProvider;
        intValue = this.representedScreen.getWidth() / byteValue - byteValue2;
        intValue2 = this.representedScreen.getHeight() / byteValue3;

        intValue2 += 75;
        textBuilder = new StringBuilder();
        textBuilder = textBuilder.append("Block FML (");
        textBuilder = textBuilder.append(!CustomPayloadBrandListener.be ? "Off" : "On");
        StringBuilder textBuilder3 = textBuilder;
        IGuiButton guiButton3;
        IGuiButton guiButton4 = guiButton3 = classProvider.createGuiButton(byteValue, intValue, intValue2, textBuilder3.append(")").toString());
        this.and = guiButton3;
        buttonList.add(guiButton4);
        buttonList = this.representedScreen.getButtonList();
        classProvider = MinecraftInstance.classProvider;

        intValue = this.representedScreen.getWidth() / byteValue - byteValue2;
        intValue2 = this.representedScreen.getHeight() / byteValue3;
        intValue2 = intValue2 + 50 + 50;
        textBuilder = new StringBuilder();
        textBuilder = textBuilder.append("Block FML Proxy Packet (");
        textBuilder = textBuilder.append(!CustomPayloadBrandListener.and ? "Off" : "On");
        StringBuilder textBuilder4 = textBuilder;
        IGuiButton guiButton5;
        IGuiButton guiButton6 = guiButton5 = classProvider.createGuiButton(3, intValue, intValue2, textBuilder4.append(")").toString());
        this.of = guiButton5;
        buttonList.add(guiButton6);
        buttonList = this.representedScreen.getButtonList();
        classProvider = MinecraftInstance.classProvider;
        intValue = this.representedScreen.getWidth() / byteValue - byteValue2;
        intValue2 = this.representedScreen.getHeight() / byteValue3 + 50 + 75;
        textBuilder = new StringBuilder();
        textBuilder = textBuilder.append("Block Payload Packets (");
        if (!CustomPayloadBrandListener.of && !CustomPayloadBrandListener.of) {
            text = "Off";
        } else {
            text = "On";
        }

        textBuilder = textBuilder.append(text);

        StringBuilder textBuilder5 = textBuilder;
        IGuiButton guiButton7;
        IGuiButton guiButton8 = guiButton7 = classProvider.createGuiButton(byteValue3, intValue, intValue2, textBuilder5.append(")").toString());
        this.a = guiButton7;
        buttonList.add(guiButton8);
        buttonList = this.representedScreen.getButtonList();
        IClassProvider classProvider2 = MinecraftInstance.classProvider;
        int intValue3 = this.representedScreen.getWidth() / byteValue - byteValue2;
        intValue = this.representedScreen.getHeight() / byteValue3;

        intValue = intValue + 55 + byteValue2;

        buttonList.add(classProvider2.createGuiButton(0, intValue3, intValue + 5, "Back"));
    }

    @Override
    public void actionPerformed(IGuiButton iGuiButton) {
        switch (iGuiButton.getId()) {
            case 4:
                {
                    CustomPayloadBrandListener.of = !CustomPayloadBrandListener.of;

                    StringBuilder textBuilder = new StringBuilder();
                    String text = !CustomPayloadBrandListener.of ? "Off" : "On";

                    StringBuilder textBuilder2 = textBuilder.append("Block Payload Packets (").append(text);
                    this.be.setDisplayString(((Object) textBuilder2.append(")")).toString());

                    FileConfigBase million2 = LiquidBounce.it.in;

                    LiquidBounce.it.be(million2);
                    return;
                }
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
                {
                    CustomPayloadBrandListener.the = !CustomPayloadBrandListener.the;

                    StringBuilder textBuilder3 = new StringBuilder();

                    String text2 = !CustomPayloadBrandListener.the ? "Off" : "On";

                    StringBuilder textBuilder4 = textBuilder3.append("Enabled (").append(text2);
                    this.be.setDisplayString(((Object) textBuilder4.append(")")).toString());

                    FileConfigBase million3 = LiquidBounce.it.in;

                    LiquidBounce.it.be(million3);
                    return;
                }
            case 2:
                {
                    CustomPayloadBrandListener.be = !CustomPayloadBrandListener.be;

                    StringBuilder textBuilder5 = new StringBuilder();
                    String text3 = !CustomPayloadBrandListener.be ? "Off" : "On";

                    StringBuilder textBuilder6 = textBuilder5.append("Block FML (").append(text3);
                    this.be.setDisplayString(((Object) textBuilder6.append(")")).toString());

                    FileConfigBase million4 = LiquidBounce.it.in;

                    LiquidBounce.it.be(million4);
                    return;
                }
            case 3:
        }

        CustomPayloadBrandListener.and = !CustomPayloadBrandListener.and;

        StringBuilder textBuilder7 = new StringBuilder();
        String text4 = !CustomPayloadBrandListener.and ? "Off" : "On";

        StringBuilder textBuilder8 = textBuilder7.append("Block FML Proxy Packet (").append(text4);
        this.be.setDisplayString(((Object) textBuilder8.append(")")).toString());

        FileConfigBase million5 = LiquidBounce.it.in;

        LiquidBounce.it.be(million5);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float f) {
        ((WrappedGuiScreen) this).representedScreen.drawBackground(0);

        FontCatalog.to.drawCenteredString(
                "AntiForge",
                (int) ((float) ((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f),
                (int)
                        ((float) ((WrappedGuiScreen) this).representedScreen.getHeight() / 8.0F
                                + 5.0F),
                4673984,
                true);
        super.drawScreen(mouseX, mouseY, f);
    }

    @Override
    public void keyTyped(char c, int keyCode) {
        if (1 != keyCode) {
            try {
                super.keyTyped(c, keyCode);
            } catch (IOException exception) {
                throw Throwables.rethrow(exception);
            }
            return;
        }

        MinecraftInstance.mc.displayGuiScreen(this.the);
    }
}
