package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.misc.HandshakeAddressSpoofer;
import net.ccbluex.liquidbounce.injection.backend.GuiScreenImplKt;
import net.ccbluex.liquidbounce.ui.client.more.ToolsMenuScreen;
import net.ccbluex.liquidbounce.ui.client.settings.AntiForgeSettingsScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = {GuiMultiplayer.class})
public abstract class MixinGuiMultiplayer extends MixinGuiScreen {
    private GuiButton bungeeCordSpoofButton;

    @Inject(
            method = {"initGui"},
            at = {@At(value = "RETURN")})
    private void initGui(CallbackInfo callbackInfo) {
        this.field_146292_n.add(new GuiButton(997, 5, 8, 98, 20, "AntiForge"));
        this.bungeeCordSpoofButton = new GuiButton(998, 108, 8, 98, 20, "BungeeCord Spoof: " + (HandshakeAddressSpoofer.the ? "On" : "Off"));
        this.field_146292_n.add(this.bungeeCordSpoofButton);
        this.field_146292_n.add(new GuiButton(999, this.field_146294_l - 104, 8, 98, 20, "Tools"));
    }

    @Inject(
            method = {"actionPerformed"},
            at = {@At(value = "HEAD")})
    private void actionPerformed(GuiButton button, CallbackInfo callbackInfo) {
        switch (button.field_146127_k) {
            case 997:
                {
                    this.field_146297_k.func_147108_a(
                            GuiScreenImplKt.unwrap(
                                    LiquidBounce.wrapper.getClassProvider().wrapGuiScreen(new AntiForgeSettingsScreen(GuiScreenImplKt.wrap((GuiScreen)((Object) this))))));
                    break;
                }
            case 998:
                {
                    HandshakeAddressSpoofer.the = !HandshakeAddressSpoofer.the;
                    this.bungeeCordSpoofButton.field_146126_j = "BungeeCord Spoof: " + (HandshakeAddressSpoofer.the ? "On" : "Off");
                    LiquidBounce.it.be(LiquidBounce.it.in);
                    break;
                }
            case 999:
                {
                    this.field_146297_k.func_147108_a(
                            GuiScreenImplKt.unwrap(LiquidBounce.wrapper.getClassProvider().wrapGuiScreen(new ToolsMenuScreen(GuiScreenImplKt.wrap((GuiScreen)((Object) this))))));
                }
        }
    }
}
