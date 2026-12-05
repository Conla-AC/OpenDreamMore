package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.player.InventoryCleaner;
import net.ccbluex.liquidbounce.features.module.modules.world.ChestStealer;
import net.ccbluex.liquidbounce.injection.implementations.IMixinGuiContainer;
import net.ccbluex.liquidbounce.utils.render.EaseUtils;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = {GuiContainer.class})
public abstract class MixinGuiContainer extends MixinGuiScreen implements IMixinGuiContainer {
    private GuiButton stealButton;
    private GuiButton chestStealerButton;
    private GuiButton invManagerButton;
    private GuiButton killAuraButton;
    private float progress = 0.0f;
    private long lastMS = 0L;
    private long guiOpenTime = -1L;

    @Shadow
    protected abstract void func_184098_a(
            Slot slot, int intValue, int intValue2, ClickType clickType);

    @Inject(
            method = {"initGui"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    public void injectInitGui(CallbackInfo callbackInfo) {
        int firstY = 0;
        this.killAuraButton = new GuiButton(1024576, 5, 5, 140, 20, "Disable KillAura");
        this.field_146292_n.add(this.killAuraButton);
        this.invManagerButton = new GuiButton(321123, 5, 5 + (firstY += 30), 140, 20, "Disable InvCleaner");
        this.field_146292_n.add(this.invManagerButton);
        this.chestStealerButton = new GuiButton(727, 5, 5 + (firstY += 30), 140, 20, "Disable ChestStealer");
        this.field_146292_n.add(this.chestStealerButton);
        firstY += 30;
    }

    @Inject(
            method = {"drawScreen"},
            at = {@At(value = "HEAD")})
    protected void drawScreenHead(CallbackInfo callbackInfo) {
        this.progress = this.progress >= 1.0f ? 1.0f : (float)(System.currentTimeMillis() - this.lastMS) / 300.0f;
        double trueAnim = EaseUtils.easeOutQuart(this.progress);

        double scale = 1.0 - (double) Math.max(500L - (System.currentTimeMillis() - this.guiOpenTime), 0L) / 500.0;
        ChestStealer cs = (ChestStealer) LiquidBounce.moduleManager.requireModule(ChestStealer.class);
        GL11.glTranslated((1.0 - trueAnim) * ((double) this.field_146294_l / 2.0), (1.0 - trueAnim) * ((double) this.field_146295_m / 2.0), 0.0);
        GL11.glScaled(trueAnim, trueAnim, trueAnim);
        GL11.glPushMatrix();
    }

    @Inject(
            method = {"drawScreen"},
            at = {@At(value = "RETURN")},
            cancellable = true)
    protected void drawScreenReturn(CallbackInfo callbackInfo) {
        GL11.glPopMatrix();
    }

    @Inject(
            method = {"mouseClicked"},
            at = {@At(value = "RETURN")})
    private void mouseClicked(int mouseX, int mouseY, int mouseButton, CallbackInfo callbackInfo) {
        for (Object aButtonList : this.field_146292_n) {
            GuiButton aButtonList2 = (GuiButton) aButtonList;
            if (aButtonList2.func_146116_c(this.field_146297_k, mouseX, mouseY)
                    && aButtonList2.field_146127_k == 1024576) {
                LiquidBounce.moduleManager.requireModule(KillAura.class).setState(false);
            }
            if (!aButtonList2.func_146116_c(this.field_146297_k, mouseX, mouseY)
                    || aButtonList2.field_146127_k != 321123) continue;
            LiquidBounce.moduleManager.requireModule(InventoryCleaner.class).setState(false);
        }
    }

    @Override
    public void publicHandleMouseClick(
            Slot slot, int slotNumber, int clickedButton, ClickType clickType) {
        this.func_184098_a(slot, slotNumber, clickedButton, clickType);
    }
}
