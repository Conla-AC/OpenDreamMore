package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.misc.ComponentOnHover;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.injection.backend.ClassProviderImpl;
import net.ccbluex.liquidbounce.ui.client.MouseParticleEffect;
import net.ccbluex.liquidbounce.utils.ClientRuntimeHooks;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {GuiScreen.class})
public abstract class MixinGuiScreen {
    @Shadow public Minecraft field_146297_k;
    @Shadow public List<GuiButton> field_146292_n;
    @Shadow public int field_146294_l;
    @Shadow protected List<GuiLabel> field_146293_o = Lists.newArrayList();
    @Shadow public int field_146295_m;
    @Shadow public FontRenderer field_146289_q;
    @Shadow public int field_146287_f;
    @Shadow public long field_146288_g;
    @Shadow public int field_146298_h;
    @Shadow protected GuiButton field_146290_a;

    @Shadow
    public void func_73876_c() {}

    @Shadow
    protected abstract void func_175272_a(
            ITextComponent textComponent, int intValue, int intValue2);

    @Shadow
    public abstract void func_146283_a(List<String> strings, int intValue, int intValue2);

    @Shadow
    public abstract void func_146276_q_();

    @Overwrite
    public void func_73863_a(int p_drawScreen_1_, int p_drawScreen_2_, float p_drawScreen_3_) {
        int j;
        for (j = 0; j < this.field_146292_n.size(); ++j) {
            this.field_146292_n.get(j).func_191745_a(this.field_146297_k, p_drawScreen_1_, p_drawScreen_2_, p_drawScreen_3_);
        }
        for (j = 0; j < this.field_146293_o.size(); ++j) {
            this.field_146293_o.get(j).func_146159_a(this.field_146297_k, p_drawScreen_1_, p_drawScreen_2_);
        }
        if (LiquidBounce.we() != null) {
            LiquidBounce.we().the(p_drawScreen_1_, p_drawScreen_2_);
        }
    }

    @Inject(
            method = {"drawWorldBackground"},
            at = {@At(value = "HEAD")})
    private void drawWorldBackground(CallbackInfo callbackInfo) {
        if (((Boolean)((HUD) LiquidBounce.moduleManager.requireModule(HUD.class)).getInventoryParticleValue().get()).booleanValue()
                && this.field_146297_k.field_71439_g != null) {
            ScaledResolution scaledResolution = new ScaledResolution(this.field_146297_k);
            int width = scaledResolution.func_78326_a();
            int height = scaledResolution.func_78328_b();
            MouseParticleEffect.the(Mouse.getX() * width / this.field_146297_k.field_71443_c, height - Mouse.getY() * height / this.field_146297_k.field_71440_d - 1);
        }
    }

    @Inject(
            method = {"drawBackground"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void drawClientBackground(CallbackInfo callbackInfo) {
        GlStateManager.func_179140_f();
        GlStateManager.func_179106_n();
        ScaledResolution scaledResolution = new ScaledResolution(this.field_146297_k);
        int width = scaledResolution.func_78326_a();
        int height = scaledResolution.func_78328_b();
        RenderUtilities.the(ClassProviderImpl.INSTANCE.createResourceLocation("more/bg.png"), 0, 0, width, height);
        MouseParticleEffect.the(Mouse.getX() * width / this.field_146297_k.field_71443_c, height - Mouse.getY() * height / this.field_146297_k.field_71440_d - 1);
        callbackInfo.cancel();
    }

    @Inject(
            method = {"sendChatMessage(Ljava/lang/String;Z)V"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void messageSend(String msg, boolean addToChat, CallbackInfo callbackInfo) {
        if (msg.startsWith(String.valueOf(LiquidBounce.commandManager.getPrefix())) && addToChat) {
            this.field_146297_k.field_71456_v.func_146158_b().func_146239_a(msg);
            LiquidBounce.commandManager.executeCommands(msg);
            callbackInfo.cancel();
        }
    }

    @Inject(
            method = {"handleComponentHover"},
            at = {@At(value = "HEAD")})
    private void handleHoverOverComponent(
            ITextComponent component, int x, int y, CallbackInfo callbackInfo) {
        if (component == null
                || component.func_150256_b().func_150235_h() == null
                || !LiquidBounce.moduleManager.requireModule(ComponentOnHover.class).getState()) {
            return;
        }
        Style chatStyle = component.func_150256_b();
        ClickEvent clickEvent = chatStyle.func_150235_h();
        HoverEvent hoverEvent = chatStyle.func_150210_i();
        this.func_146283_a(
                Collections.singletonList("§c§l" + clickEvent.func_150669_a().func_150673_b().toUpperCase() + ": §a" + clickEvent.func_150668_b()),
                x,
                y - (hoverEvent != null ? 17 : 0));
    }

    @Overwrite
    protected void func_146284_a(GuiButton button) throws IOException {
        this.injectedActionPerformed(button);
    }

    @Overwrite
    public void func_146274_d() throws IOException {
        int i = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
        int j = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
        int k = Mouse.getEventButton();
        if (Mouse.getEventButtonState()) {
            if (this.field_146297_k.field_71474_y.field_85185_A && this.field_146298_h++ > 0) {
                return;
            }
            ClientRuntimeHooks.the((GuiScreen) ((Object) this), i, j, k);
            this.func_73864_a(i, j, this.field_146287_f);
        } else if (k != -1) {
            if (this.field_146297_k.field_71474_y.field_85185_A && --this.field_146298_h > 0) {
                return;
            }
            ClientRuntimeHooks.be((GuiScreen) ((Object) this), i, j, k);
            this.func_146286_b(i, j, k);
        } else if (this.field_146287_f != -1 && this.field_146288_g > 0L) {
            long l = Minecraft.func_71386_F() - this.field_146288_g;
            this.func_146273_a(i, j, this.field_146287_f, l);
        }
    }

    @Overwrite
    public void func_146282_l() throws IOException {
        char c0 = Keyboard.getEventCharacter();
        if (Keyboard.getEventKey() == 0 && c0 >= ' ' || Keyboard.getEventKeyState()) {
            if (LiquidBounce.we() != null) {
                LiquidBounce.we().the(c0, Keyboard.getEventKey());
            }
            this.func_73869_a(c0, Keyboard.getEventKey());
        }
        this.field_146297_k.func_152348_aa();
    }

    @Overwrite
    protected void func_73864_a(int p_mouseClicked_1_, int p_mouseClicked_2_, int p_mouseClicked_3_)
            throws IOException {
        if (ClientRuntimeHooks.the(p_mouseClicked_3_)) {
            for (int i = 0; i < this.field_146292_n.size(); ++i) {
                GuiButton guibutton = this.field_146292_n.get(i);
                if (!guibutton.func_146116_c(this.field_146297_k, p_mouseClicked_1_, p_mouseClicked_2_)) continue;
                GuiScreenEvent.ActionPerformedEvent.Pre event2 = new GuiScreenEvent.ActionPerformedEvent.Pre((GuiScreen)((Object) this), guibutton, this.field_146292_n);
                if (MinecraftForge.EVENT_BUS.post(event2)) break;
                this.field_146290_a = guibutton = event2.getButton();
                guibutton.func_146113_a(this.field_146297_k.func_147118_V());
                this.func_146284_a(guibutton);
                if (!this.equals(this.field_146297_k.field_71462_r)) continue;
                MinecraftForge.EVENT_BUS.post(new GuiScreenEvent.ActionPerformedEvent.Post((GuiScreen)((Object) this), event2.getButton(), this.field_146292_n));
            }
        }
    }

    @Shadow
    protected abstract void func_146286_b(int intValue, int intValue2, int intValue3);

    @Shadow
    protected abstract void func_146273_a(
            int intValue, int intValue2, int intValue3, long longValue);

    @Shadow
    protected abstract void func_73869_a(char character, int intValue) throws IOException;

    protected void injectedActionPerformed(GuiButton button) {}
}
