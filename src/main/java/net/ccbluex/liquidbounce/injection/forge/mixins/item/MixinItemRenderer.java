package net.ccbluex.liquidbounce.injection.forge.mixins.item;

import java.util.Objects;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.render.Animations;
import net.ccbluex.liquidbounce.features.module.modules.render.AntiBlind;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemShield;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {ItemRenderer.class})
public abstract class MixinItemRenderer {
    float delay = 0.0f;
    Stopwatch rotateTimer = new Stopwatch();
    @Shadow private ItemStack field_187467_d;
    @Shadow private ItemStack field_187468_e;
    @Shadow private float field_187469_f;
    @Shadow private float field_187470_g;
    @Shadow private float field_187471_h;
    @Shadow private float field_187472_i;
    @Shadow @Final private Minecraft field_78455_a;

    private static void jello(EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        int side2 = p_187459_1_ == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179109_b(0.56f, -0.52f, -0.71999997f);
        GlStateManager.func_179114_b(-102.25f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 13.365f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 78.05f, 0.0f, 0.0f, 1.0f);
        float floatValue = MathHelper.func_76126_a(swingProgress * swingProgress * (float) Math.PI);
        float floatValue2 = MathHelper.func_76126_a(MathHelper.func_76129_c(swingProgress) * (float) Math.PI);
        GlStateManager.func_179114_b(floatValue * -35.0f, 0.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(floatValue2 * 0.0f, 0.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(floatValue2 * 20.0f, 1.0f, 1.0f, 1.0f);
    }

    private static void sigmaold(
            EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        int side2 = p_187459_1_ == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179109_b(0.56f, -0.52f, -0.71999997f);
        GlStateManager.func_179109_b(0.0f, equippedProg * -0.6f, 0.0f);
        GlStateManager.func_179114_b(-102.25f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 13.365f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 78.05f, 0.0f, 0.0f, 1.0f);
        float floatValue = MathHelper.func_76126_a(swingProgress * swingProgress * (float) Math.PI);
        float floatValue2 = MathHelper.func_76126_a(MathHelper.func_76129_c(swingProgress) * (float) Math.PI);
        GlStateManager.func_179114_b(floatValue * -15.0f, 0.0f, 1.0f, 0.2f);
        GlStateManager.func_179114_b(floatValue2 * -10.0f, 0.2f, 0.1f, 1.0f);
        GlStateManager.func_179114_b(floatValue2 * -30.0f, 1.3f, 0.1f, 0.2f);
    }

    private static void WindMill(
            EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        int side2 = p_187459_1_ == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179137_b((double) side2 * 0.56, -0.52 + (double) equippedProg * -0.6, -0.72);
        GlStateManager.func_179137_b((double) side2 * -0.1414214, 0.08, 0.1414214);
        GlStateManager.func_179114_b(-102.25f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 13.365f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 78.05f, 0.0f, 0.0f, 1.0f);
        double f = Math.sin((double) (swingProgress * swingProgress) * Math.PI);
        double doubleValue = Math.sin(Math.sqrt(swingProgress) * Math.PI);
        GlStateManager.func_179114_b((float) (f * -20.0), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -20.0), 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -50.0), 1.0f, 0.0f, 0.0f);
    }

    private static void Push(EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        int side2 = p_187459_1_ == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179137_b((double) side2 * 0.56, -0.52 + (double) equippedProg * -0.6, -0.72);
        GlStateManager.func_179137_b((double) side2 * -0.1414214, 0.08, 0.1414214);
        GlStateManager.func_179114_b(-102.25f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 13.365f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 78.05f, 0.0f, 0.0f, 1.0f);
        double f = Math.sin((double) (swingProgress * swingProgress) * Math.PI);
        double doubleValue = Math.sin(Math.sqrt(swingProgress) * Math.PI);
        GlStateManager.func_179114_b((float) (f * -10.0), 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -10.0), 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -10.0), 1.0f, 1.0f, 1.0f);
    }

    private static void Flux(EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        int side2 = p_187459_1_ == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179137_b((double) side2 * 0.56, -0.52 + (double) equippedProg * -0.6, -0.72);
        GlStateManager.func_179137_b((double) side2 * -0.1414214, 0.08, 0.1414214);
        GlStateManager.func_179114_b(-102.25f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 13.365f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 78.05f, 0.0f, 0.0f, 1.0f);
        double f = Math.sin((double) (swingProgress * swingProgress) * Math.PI);
        double doubleValue = Math.sin(Math.sqrt(swingProgress) * Math.PI);
        GlStateManager.func_179114_b((float) (f * -30.0), 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -15.0), 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -15.0), 1.0f, 1.0f, 1.0f);
    }

    private static void test(EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        int side2 = p_187459_1_ == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179137_b((double) side2 * 0.56, -0.52 + (double) equippedProg * -0.6, -0.72);
        GlStateManager.func_179137_b((double) side2 * -0.1414214, 0.08, 0.1414214);
        GlStateManager.func_179114_b(-102.25f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 13.365f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 78.05f, 0.0f, 0.0f, 1.0f);
        Math.sin((double) (swingProgress * swingProgress) * Math.PI);
        double doubleValue = Math.sin(Math.sqrt(swingProgress) * Math.PI);
        GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, -1.0f);
        GlStateManager.func_179114_b(-10.0f, 1.0f, 0.0f, -1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -40.0), 1.0f, -0.0f, 1.0f);
    }

    private static void transformSideFirstPersonBlock(
            EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        int side2 = p_187459_1_ == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179137_b((double) side2 * 0.56, -0.52 + (double) equippedProg * -0.6, -0.72);
        GlStateManager.func_179137_b((double) side2 * -0.1414214, 0.08, 0.1414214);
        GlStateManager.func_179114_b(-102.25f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 13.365f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 78.05f, 0.0f, 0.0f, 1.0f);
        double f = Math.sin((double) (swingProgress * swingProgress) * Math.PI);
        double doubleValue = Math.sin(Math.sqrt(swingProgress) * Math.PI);
        GlStateManager.func_179114_b((float) (f * -20.0), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -20.0), 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -80.0), 1.0f, 0.0f, 0.0f);
    }

    private static void SmoothBlock(
            EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        int side2 = p_187459_1_ == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179137_b((double) side2 * 0.56, -0.52 + (double) equippedProg * -0.6, -0.72);
        GlStateManager.func_179137_b((double) side2 * -0.1414214, 0.08, 0.1414214);
        GlStateManager.func_179114_b(-102.25f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 13.365f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) side2 * 78.05f, 0.0f, 0.0f, 1.0f);
        double f = Math.sin((double) (swingProgress * swingProgress) * Math.PI);
        double doubleValue = Math.sin(Math.sqrt(swingProgress) * Math.PI);
        GlStateManager.func_179114_b((float) (f * -20.0), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -20.0), 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -30.0), 1.0f, 0.0f, 0.0f);
    }

    @Shadow
    protected abstract void func_187463_a(float floatValue, float floatValue2, float floatValue3);

    @Shadow
    protected abstract void func_187453_a(EnumHandSide enumHandSide, float floatValue);

    @Shadow
    protected abstract void func_187454_a(
            float floatValue, EnumHandSide enumHandSide, ItemStack itemStack);

    @Shadow
    protected abstract void func_187456_a(
            float floatValue, float floatValue2, EnumHandSide enumHandSide);

    @Shadow
    protected abstract void func_187465_a(
            float floatValue, EnumHandSide enumHandSide, float floatValue2, ItemStack itemStack);

    @Shadow
    protected abstract void func_187459_b(EnumHandSide enumHandSide, float floatValue);

    @Shadow
    public abstract void func_187462_a(
            EntityLivingBase entityLivingBase,
            ItemStack itemStack,
            ItemCameraTransforms.TransformType transformType,
            boolean flag);

    private void doItemRenderGLTranslate() {
        GlStateManager.func_179109_b(((Float) Animations.a.get()).floatValue(), ((Float) Animations.in.get()).floatValue(), ((Float) Animations.to.get()).floatValue());
    }

    @Overwrite
    public void func_187457_a(
            AbstractClientPlayer player2,
            float p_187457_2_,
            float p_187457_3_,
            EnumHand hand2,
            float p_187457_5_,
            ItemStack stack,
            float p_187457_7_) {
        boolean flag = hand2 == EnumHand.MAIN_HAND;
        EnumHandSide enumhandside = flag ? player2.func_184591_cq() : player2.func_184591_cq().func_188468_a();
        GlStateManager.func_179094_E();
        if (stack.func_190926_b()) {
            if (flag && !player2.func_82150_aj()) {
                this.func_187456_a(p_187457_7_, p_187457_5_, enumhandside);
            }
        } else if (stack.func_77973_b() instanceof ItemMap) {
            if (flag && this.field_187468_e.func_190926_b()) {
                this.func_187463_a(p_187457_3_, p_187457_7_, p_187457_5_);
            } else {
                this.func_187465_a(p_187457_7_, enumhandside, p_187457_5_, stack);
            }
        } else if (!(stack.func_77973_b() instanceof ItemShield)) {
            boolean flag1;
            KillAura killAura = (KillAura) LiquidBounce.moduleManager.requireModule(KillAura.class);
            Animations anim = (Animations) LiquidBounce.moduleManager.requireModule(Animations.class);
            boolean flag2 = flag1 = enumhandside == EnumHandSide.RIGHT;
            if (player2.func_184587_cr()
                    && player2.func_184605_cv() > 0
                    && player2.func_184600_cs() == hand2) {
                int j = flag1 ? 1 : -1;
                EnumAction enumaction = killAura.you() ? EnumAction.BLOCK : stack.func_77975_n();
                switch (enumaction) {
                    case NONE:
                        {
                            this.func_187459_b(enumhandside, p_187457_7_);
                            break;
                        }
                    case BLOCK:
                        {
                            MixinItemRenderer.transformSideFirstPersonBlock(enumhandside, p_187457_7_, p_187457_5_);
                            break;
                        }
                    case EAT:
                    case DRINK:
                        {
                            this.func_187454_a(p_187457_2_, enumhandside, stack);
                            this.func_187459_b(enumhandside, p_187457_7_);
                            break;
                        }
                    case BOW:
                        {
                            this.func_187459_b(enumhandside, p_187457_7_);
                            GlStateManager.func_179109_b((float) j * -0.2785682f, 0.18344387f, 0.15731531f);
                            GlStateManager.func_179114_b(-13.935f, 1.0f, 0.0f, 0.0f);
                            GlStateManager.func_179114_b((float) j * 35.3f, 0.0f, 1.0f, 0.0f);
                            GlStateManager.func_179114_b((float) j * -9.785f, 0.0f, 0.0f, 1.0f);
                            float floatValue = (float) stack.func_77988_m() - ((float) this.field_78455_a.field_71439_g.func_184605_cv() - p_187457_2_ + 1.0f);
                            float floatValue2 = floatValue / 20.0f;
                            floatValue2 = (floatValue2 * floatValue2 + floatValue2 * 2.0f) / 3.0f;
                            if (floatValue2 > 1.0f) {
                                floatValue2 = 1.0f;
                            }
                            if (floatValue2 > 0.1f) {
                                float floatValue3 = MathHelper.func_76126_a((floatValue - 0.1f) * 1.3f) * (floatValue2 - 0.1f);
                                GlStateManager.func_179109_b(floatValue3 * 0.0f, floatValue3 * 0.004f, floatValue3 * 0.0f);
                            }
                            GlStateManager.func_179109_b(floatValue2 * 0.0f, floatValue2 * 0.0f, floatValue2 * 0.04f);
                            GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f + floatValue2 * 0.2f);
                            GlStateManager.func_179114_b((float) j * 45.0f, 0.0f, -1.0f, 0.0f);
                        }
                }
            } else if (this.field_78455_a.field_71439_g.func_184614_ca().func_77973_b() != null
                    && this.field_78455_a.field_71439_g.func_184614_ca().func_77973_b()
                            instanceof ItemSword
                    && (killAura.getTarget() != null && killAura.you()
                            || this.field_78455_a.field_71474_y.field_74313_G.field_74513_e)
                    && anim.getState()) {
                float SP;
                GlStateManager.func_179109_b(((Float) Animations.the.get()).floatValue(), ((Float) Animations.be.get()).floatValue(), ((Float) Animations.and.get()).floatValue());
                float f = SP = !!((Boolean) Animations.I.get()) ? p_187457_7_ : 0.0f;
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("1.7")) {
                    MixinItemRenderer.transformSideFirstPersonBlock(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("Old")) {
                    MixinItemRenderer.transformSideFirstPersonBlock(enumhandside, -0.1f + SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("Push")) {
                    MixinItemRenderer.Push(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("WindMill")) {
                    MixinItemRenderer.WindMill(enumhandside, -0.2f + SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("Smooth")) {
                    MixinItemRenderer.SmoothBlock(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("Flux")) {
                    MixinItemRenderer.Flux(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("test")) {
                    MixinItemRenderer.test(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("BigGod")) {
                    this.ETB(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("avatar")) {
                    this.avatar(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("SigmaOld")) {
                    MixinItemRenderer.sigmaold(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("Tap")) {
                    this.tap(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("Zoom")) {
                    this.Zoom(enumhandside, SP, p_187457_5_);
                }
                if (((String) Animations.recoveredField_54ad99569329.get()).equals("Jello")) {
                    MixinItemRenderer.jello(enumhandside, SP, p_187457_5_);
                }
                GlStateManager.func_179152_a(((Float) Animations.of.get()).floatValue(), ((Float) Animations.of.get()).floatValue(), ((Float) Animations.of.get()).floatValue());
            } else {
                if (((Boolean) Animations.it.get()).booleanValue()) {
                    GlStateManager.func_179109_b(((Float) Animations.a.get()).floatValue(), ((Float) Animations.in.get()).floatValue(), ((Float) Animations.to.get()).floatValue());
                }
                float f = -0.4f * MathHelper.func_76126_a(MathHelper.func_76129_c(p_187457_5_) * (float) Math.PI);
                float floatValue4 = 0.2f * MathHelper.func_76126_a(MathHelper.func_76129_c(p_187457_5_) * ((float) Math.PI * 2));
                float floatValue5 = -0.2f * MathHelper.func_76126_a(p_187457_5_ * (float) Math.PI);

                GlStateManager.func_179109_b((float)(flag1 ? 1 : -1) * f, floatValue4, floatValue5);
                this.func_187459_b(enumhandside, p_187457_7_);
                this.func_187453_a(enumhandside, p_187457_5_);
                this.rotateItemAnim();
                if (((Boolean) Animations.it.get()).booleanValue()) {
                    GlStateManager.func_179152_a(
                            ((Float) Animations.have.get()).floatValue(),
                            ((Float) Animations.have.get()).floatValue(),
                            ((Float) Animations.have.get()).floatValue());
                }
            }
            this.func_187462_a(
                    player2,
                    stack,
                    flag1
                            ? ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND
                            : ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND,
                    !flag1);
        }
        GlStateManager.func_179121_F();
    }

    private void Zoom(float p_178096_1_, float p_178096_2_) {
        GlStateManager.func_179109_b(0.56f, -0.52f, -0.71999997f);
        GlStateManager.func_179109_b(0.0f, p_178096_1_ * -0.6f, 0.0f);
        GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
        float floatValue = MathHelper.func_76126_a(p_178096_2_ * p_178096_2_ * (float) Math.PI);
        float floatValue2 = MathHelper.func_76126_a(MathHelper.func_76129_c(p_178096_2_) * (float) Math.PI);
        GlStateManager.func_179114_b(floatValue * -20.0f, 0.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(floatValue2 * -20.0f, 0.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(floatValue2 * -20.0f, 0.0f, 0.0f, 0.0f);
    }

    private void tap(EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        float smooth = swingProgress * 0.8f - swingProgress * swingProgress * 0.8f;
        GlStateManager.func_179109_b(0.56f, -0.52f, -0.71999997f);
        GlStateManager.func_179109_b(0.0f, equippedProg * -0.15f, 0.0f);
        GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
        MathHelper.func_76126_a(swingProgress * swingProgress * (float) Math.PI);
        MathHelper.func_76126_a(MathHelper.func_76129_c(swingProgress) * (float) Math.PI);
        GlStateManager.func_179114_b(smooth * -90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179152_a(0.37f, 0.37f, 0.37f);
    }

    private void rotateItemAnim() {
        if (((String) Animations.you.get()).equalsIgnoreCase("RotateY")) {
            GlStateManager.func_179114_b(this.delay, 0.0f, 1.0f, 0.0f);
        }
        if (((String) Animations.you.get()).equalsIgnoreCase("RotateXY")) {
            GlStateManager.func_179114_b(this.delay, 1.0f, 1.0f, 0.0f);
        }
        if (((String) Animations.you.get()).equalsIgnoreCase("Custom")) {
            GlStateManager.func_179114_b(
                    this.delay,
                    ((Float) Animations.he.get()).floatValue(),
                    ((Float) Animations.with.get()).floatValue(),
                    ((Float) Animations.on.get()).floatValue());
        }
        if (this.rotateTimer.the(1L)) {
            this.delay += 1.0f;
            this.delay += ((Float) Animations.recoveredField_c78dbdefa30e.get()).floatValue();
            this.rotateTimer.the();
        }
        if (this.delay > 360.0f) {
            this.delay = 0.0f;
        }
    }

    private void Zoom(EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        GlStateManager.func_179109_b(0.56f, -0.52f, -0.71999997f);
        GlStateManager.func_179109_b(0.0f, equippedProg * -0.6f, 0.0f);
        GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
        float floatValue = MathHelper.func_76126_a(swingProgress * swingProgress * (float) Math.PI);
        float floatValue2 = MathHelper.func_76126_a(MathHelper.func_76129_c(swingProgress) * (float) Math.PI);
        GlStateManager.func_179114_b(floatValue * -20.0f, 0.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(floatValue2 * -20.0f, 0.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(floatValue2 * -20.0f, 0.0f, 0.0f, 0.0f);
    }

    private void ETB(EnumHandSide p_187459_1_, float equipProgress, float swingProgress) {
        GlStateManager.func_179109_b(0.56f, -0.52f, -0.71999997f);
        GlStateManager.func_179109_b(0.0f, equipProgress * -0.6f, 0.0f);
        GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
        double f = Math.sin(swingProgress * swingProgress * (float) Math.PI);
        double doubleValue = Math.sin(Math.sqrt(swingProgress) * 3.1415927410125732);
        GlStateManager.func_179114_b((float) (f * -34.0), 0.0f, 1.0f, 0.2f);
        GlStateManager.func_179114_b((float)(doubleValue * -20.700000762939453D), 0.2f, 0.1f, 1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -68.5999984741211D), 1.3f, 0.1f, 0.2f);
    }

    private void avatar(EnumHandSide p_187459_1_, float equippedProg, float swingProgress) {
        GlStateManager.func_179109_b(0.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
        float f = MathHelper.func_76126_a(swingProgress * swingProgress * (float) Math.PI);
        float floatValue = MathHelper.func_76126_a(MathHelper.func_76129_c(swingProgress) * (float) Math.PI);
        GlStateManager.func_179114_b(f * -20.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(floatValue * -20.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(floatValue * -40.0f, 1.0f, 0.0f, 0.0f);
    }

    @Inject(
            method = {"renderFireInFirstPerson"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void renderFireInFirstPerson(CallbackInfo callbackInfo) {
        AntiBlind antiBlind = (AntiBlind) LiquidBounce.moduleManager.requireModule(AntiBlind.class);
        if (antiBlind.getState() && ((Boolean) antiBlind.getFireValue().get()).booleanValue()) {
            callbackInfo.cancel();
        }
    }

    @Overwrite
    public void func_78441_a() {
        Animations oldhiting = (Animations) LiquidBounce.moduleManager.requireModule(Animations.class);
        this.field_187470_g = this.field_187469_f;
        this.field_187472_i = this.field_187471_h;
        EntityPlayerSP entityplayersp = this.field_78455_a.field_71439_g;
        ItemStack itemstack = entityplayersp.func_184614_ca();
        ItemStack itemstack1 = entityplayersp.func_184592_cb();
        if (entityplayersp.func_184838_M()) {
            this.field_187469_f = MathHelper.func_76131_a(this.field_187469_f - 0.4f, 0.0f, 1.0f);
            this.field_187471_h = MathHelper.func_76131_a(this.field_187471_h - 0.4f, 0.0f, 1.0f);
        } else {
            float f = entityplayersp.func_184825_o(1.0f);
            boolean requipM = ForgeHooksClient.shouldCauseReequipAnimation(this.field_187467_d, itemstack, entityplayersp.field_71071_by.field_70461_c);
            boolean requipO = ForgeHooksClient.shouldCauseReequipAnimation(this.field_187468_e, itemstack1, -1);
            if (!requipM && !Objects.equals(this.field_187467_d, itemstack)) {
                this.field_187467_d = itemstack;
            }
            if (!requipM && !Objects.equals(this.field_187468_e, itemstack1)) {
                this.field_187468_e = itemstack1;
            }
            float number = !!((Boolean) Animations.that.get()) ? 1.0f : f * f * f;
            this.field_187469_f += MathHelper.func_76131_a((!requipM ? number : 0.0f) - this.field_187469_f, -0.4f, 0.4f);
            this.field_187471_h += MathHelper.func_76131_a((float)(!requipO ? 1 : 0) - this.field_187471_h, -0.4f, 0.4f);
        }
        if (this.field_187469_f < 0.1f) {
            this.field_187467_d = itemstack;
        }
        if (this.field_187471_h < 0.1f) {
            this.field_187468_e = itemstack1;
        }
    }
}
