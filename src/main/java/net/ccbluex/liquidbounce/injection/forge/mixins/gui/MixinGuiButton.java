package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import java.awt.Color;
import net.ccbluex.liquidbounce.ui.font.AtlasFontRenderer;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.utils.animation.EasingUtils;
import net.ccbluex.liquidbounce.utils.render.MinecraftTextColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {GuiButton.class})
public abstract class MixinGuiButton extends Gui {
    @Shadow @Final protected static ResourceLocation field_146122_a;
    @Shadow public boolean field_146125_m;
    @Shadow public int field_146128_h;
    @Shadow public int field_146129_i;
    @Shadow public int field_146120_f;
    @Shadow public int field_146121_g;
    @Shadow public boolean field_146124_l;
    @Shadow public String field_146126_j;
    @Shadow protected boolean field_146123_n;
    private float cut;
    private float alpha;
    private double animation = 0.1f;

    @Shadow
    protected abstract void func_146119_b(Minecraft minecraft, int intValue, int intValue2);

    @Overwrite
    public void func_191745_a(Minecraft mc, int mouseX, int mouseY, float partialTicks) {
        if (this.field_146125_m) {
            AtlasFontRenderer fr = UiFontCatalog.and;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n =
                    mouseX >= this.field_146128_h
                            && mouseY >= this.field_146129_i
                            && mouseX < this.field_146128_h + this.field_146120_f
                            && mouseY < this.field_146129_i + this.field_146121_g;
            GlStateManager.func_179147_l();
            this.animation =
                    EasingUtils.be((float) this.animation, this.field_146123_n ? 0.3f : 0.1f, 10.0f / (float) Minecraft.func_175610_ah(), 4.0f / (float) Minecraft.func_175610_ah());
            if (this.field_146124_l) {
                RenderUtilities.of(
                        (double) this.field_146128_h,
                        (double) ((float) (this.field_146129_i + this.field_146121_g) - 1.5f),
                        (double) (this.field_146128_h + this.field_146120_f),
                        (double) (this.field_146129_i + this.field_146121_g),
                        MinecraftTextColorUtils.the(new Color(90, 184, 255).getRGB(), 0.95f),
                        MinecraftTextColorUtils.the(new Color(90, 184, 255).getRGB(), 0.95f));
            } else {
                RenderUtilities.of(
                        (double) this.field_146128_h,
                        (double) ((float) (this.field_146129_i + this.field_146121_g) - 1.5f),
                        (double) (this.field_146128_h + this.field_146120_f),
                        (double) (this.field_146129_i + this.field_146121_g),
                        MinecraftTextColorUtils.the(new Color(90, 184, 255).getRGB(), 0.95f),
                        MinecraftTextColorUtils.the(new Color(90, 184, 255).getRGB(), 0.95f));
            }
            RenderUtilities.of(
                    this.field_146128_h,
                    this.field_146129_i,
                    this.field_146128_h + this.field_146120_f,
                    (float) (this.field_146129_i + this.field_146121_g) - 1.5f,
                    new Color(0, 0, 0, 180).getRGB());
            if (this.field_146124_l) {
                RenderUtilities.of(
                        this.field_146128_h,
                        this.field_146129_i,
                        this.field_146128_h + this.field_146120_f,
                        this.field_146129_i + this.field_146121_g,
                        MinecraftTextColorUtils.the(new Color(225, 225, 225).getRGB(), (float) this.animation));
            } else {
                RenderUtilities.of(
                        this.field_146128_h,
                        this.field_146129_i,
                        this.field_146128_h + this.field_146120_f,
                        this.field_146129_i + this.field_146121_g,
                        MinecraftTextColorUtils.the(new Color(255, 255, 255).getRGB(), 0.1f));
            }
            this.func_146119_b(mc, mouseX, mouseY);
            fr.and(
                    this.field_146126_j,
                    this.field_146128_h + this.field_146120_f / 2 - fr.the(this.field_146126_j) / 2,
                    (float) this.field_146129_i + (float) this.field_146121_g / 2.0f - 5.0f,
                    Color.WHITE.getRGB());
        }
    }
}
