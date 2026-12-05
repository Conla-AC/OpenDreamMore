package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import java.text.DecimalFormat;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.account.MojangAuthenticator;
import net.ccbluex.liquidbounce.features.misc.AutoReconnectSettings;
import net.ccbluex.liquidbounce.features.network.CustomPayloadBrandListener;
import net.ccbluex.liquidbounce.ui.client.multiplayer.ServerReconnectHelper;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraftforge.fml.client.config.GuiSlider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = {GuiDisconnected.class})
public abstract class MixinGuiDisconnected extends MixinGuiScreen {
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#0");
    @Shadow private int field_175353_i;
    private GuiButton reconnectButton;
    private GuiSlider autoReconnectDelaySlider;
    private GuiButton forgeBypassButton;
    private int reconnectTimer;

    @Inject(
            method = {"initGui"},
            at = {@At(value = "RETURN")})
    private void initGui(CallbackInfo callbackInfo) {
        this.reconnectTimer = 0;
        this.reconnectButton =
                new GuiButton(1, this.field_146294_l / 2 - 100, this.field_146295_m / 2 + this.field_175353_i / 2 + this.field_146289_q.field_78288_b + 22, 98, 20, "Reconnect");
        this.field_146292_n.add(this.reconnectButton);
        this.drawReconnectDelaySlider();
        this.field_146292_n.add(
                new GuiButton(3, this.field_146294_l / 2 - 100, this.field_146295_m / 2 + this.field_175353_i / 2 + this.field_146289_q.field_78288_b + 44, 98, 20, "Random alt"));
        this.field_146292_n.add(
                new GuiButton(4, this.field_146294_l / 2 + 2, this.field_146295_m / 2 + this.field_175353_i / 2 + this.field_146289_q.field_78288_b + 44, 98, 20, "Random username"));
        this.forgeBypassButton =
                new GuiButton(
                        5,
                        this.field_146294_l / 2 - 100,
                        this.field_146295_m / 2
                                + this.field_175353_i / 2
                                + this.field_146289_q.field_78288_b
                                + 66,
                        "Bypass AntiForge: " + (CustomPayloadBrandListener.the ? "On" : "Off"));
        this.field_146292_n.add(this.forgeBypassButton);
        this.updateSliderText();
    }

    @Inject(
            method = {"actionPerformed"},
            at = {@At(value = "HEAD")})
    private void actionPerformed(GuiButton button, CallbackInfo callbackInfo) {
        switch (button.field_146127_k) {
            case 1:
                {
                    ServerReconnectHelper.the();
                    break;
                }
            case 4:
                {
                    MojangAuthenticator.the(RandomUtils.be(RandomUtils.nextInt(5, 16)));
                    ServerReconnectHelper.the();
                    break;
                }
            case 5:
                {
                    CustomPayloadBrandListener.the = !CustomPayloadBrandListener.the;
                    this.forgeBypassButton.field_146126_j = "Bypass AntiForge: " + (CustomPayloadBrandListener.the ? "On" : "Off");
                    LiquidBounce.it.be(LiquidBounce.it.in);
                }
        }
    }

    @Override
    public void func_73876_c() {
        if (AutoReconnectSettings.and.the()) {
            ++this.reconnectTimer;
            if (this.reconnectTimer > AutoReconnectSettings.and.be() / 50) {
                ServerReconnectHelper.the();
            }
        }
    }

    @Inject(
            method = {"drawScreen"},
            at = {@At(value = "RETURN")})
    private void drawScreen(CallbackInfo callbackInfo) {
        if (AutoReconnectSettings.and.the()) {
            this.updateReconnectButton();
        }
    }

    private void drawReconnectDelaySlider() {
        this.autoReconnectDelaySlider =
                new GuiSlider(
                        2,
                        this.field_146294_l / 2 + 2,
                        this.field_146295_m / 2
                                + this.field_175353_i / 2
                                + this.field_146289_q.field_78288_b
                                + 22,
                        98,
                        20,
                        "AutoReconnect: ",
                        "ms",
                        1000.0,
                        60000.0,
                        AutoReconnectSettings.and.be(),
                        false,
                        true,
                        guiSlider -> {
                            AutoReconnectSettings.and.the(guiSlider.getValueInt());
                            this.reconnectTimer = 0;
                            this.updateReconnectButton();
                            this.updateSliderText();
                        });
        this.field_146292_n.add(this.autoReconnectDelaySlider);
    }

    private void updateSliderText() {
        if (this.autoReconnectDelaySlider == null) {
            return;
        }
        this.autoReconnectDelaySlider.field_146126_j =
                !AutoReconnectSettings.and.the()
                        ? "AutoReconnect: Off"
                        : "AutoReconnect: "
                                + DECIMAL_FORMAT.format((double) AutoReconnectSettings.and.be() / 1000.0)
                                + "s";
    }

    private void updateReconnectButton() {
        if (this.reconnectButton != null) {
            this.reconnectButton.field_146126_j =
                    "Reconnect"
                            + (AutoReconnectSettings.and.the()
                                    ? " ("
                                            + (AutoReconnectSettings.and.be() / 1000
                                                    - this.reconnectTimer / 20)
                                            + ")"
                                    : "");
        }
    }
}
