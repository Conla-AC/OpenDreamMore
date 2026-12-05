package net.ccbluex.liquidbounce.injection.forge.mixins.render;

import com.google.common.base.Predicates;
import java.util.List;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.modules.player.Reach;
import net.ccbluex.liquidbounce.features.module.modules.render.CameraClip;
import net.ccbluex.liquidbounce.features.module.modules.render.NoHurtCam;
import net.ccbluex.liquidbounce.features.module.modules.render.Tracers;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {EntityRenderer.class})
public abstract class MixinEntityRenderer {
    @Shadow private Entity field_78528_u;
    @Final @Shadow private Minecraft field_78531_r;
    @Final @Shadow private float field_78490_B;
    @Shadow private boolean field_78500_U;
    @Shadow private float field_78491_C;

    @Shadow
    public abstract void func_175069_a(ResourceLocation resourceLocation);

    @Shadow
    public abstract void func_78479_a(float floatValue, int intValue);

    @Inject(
            method = {"renderWorldPass"},
            at = {
                @At(
                        value = "FIELD",
                        target = "Lnet/minecraft/client/renderer/EntityRenderer;renderHand:Z",
                        shift = At.Shift.BEFORE)
            })
    private void renderWorldPass(
            int pass2, float partialTicks, long finishTimeNano, CallbackInfo callbackInfo) {
        LiquidBounce.eventManager.callEvent(new Render3DEvent(partialTicks));
    }

    @Inject(
            method = {"hurtCameraEffect"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void injectHurtCameraEffect(CallbackInfo callbackInfo) {
        if (LiquidBounce.moduleManager.requireModule(NoHurtCam.class).getState()) {
            callbackInfo.cancel();
        }
    }

    @Inject(
            method = {"orientCamera"},
            at = {
                @At(
                        value = "INVOKE",
                        target =
                                "Lnet/minecraft/util/math/Vec3d;distanceTo(Lnet/minecraft/util/math/Vec3d;)D")
            },
            cancellable = true)
    private void cameraClip(float partialTicks, CallbackInfo callbackInfo) {
        if (LiquidBounce.moduleManager.requireModule(CameraClip.class).getState()) {
            callbackInfo.cancel();
            Entity entity = this.field_78531_r.func_175606_aa();
            float f = entity.func_70047_e();
            if (entity instanceof EntityLivingBase && ((EntityLivingBase) entity).func_70608_bn()) {
                f = (float) ((double) f + 1.0);
                GlStateManager.func_179109_b(0.0f, 0.3f, 0.0f);
                if (!this.field_78531_r.field_71474_y.field_74325_U) {
                    BlockPos blockpos = new BlockPos(entity);
                    IBlockState iblockstate = this.field_78531_r.field_71441_e.func_180495_p(blockpos);
                    ForgeHooksClient.orientBedCamera(this.field_78531_r.field_71441_e, blockpos, iblockstate, entity);
                    GlStateManager.func_179114_b(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks + 180.0f, 0.0f, -1.0f, 0.0f);
                    GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks, -1.0f, 0.0f, 0.0f);
                }
            } else if (this.field_78531_r.field_71474_y.field_74320_O > 0) {
                double doubleValue = this.field_78491_C + (this.field_78490_B - this.field_78491_C) * partialTicks;
                if (this.field_78531_r.field_71474_y.field_74325_U) {
                    GlStateManager.func_179109_b(0.0f, 0.0f, (float) (-doubleValue));
                } else {
                    float field_70177_z = entity.field_70177_z;
                    float field_70125_A = entity.field_70125_A;
                    if (this.field_78531_r.field_71474_y.field_74320_O == 2) {
                        field_70125_A += 180.0f;
                    }
                    if (this.field_78531_r.field_71474_y.field_74320_O == 2) {
                        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    }
                    GlStateManager.func_179114_b(entity.field_70125_A - field_70125_A, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(entity.field_70177_z - field_70177_z, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(0.0f, 0.0f, (float) (-doubleValue));
                    GlStateManager.func_179114_b(field_70177_z - entity.field_70177_z, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179114_b(field_70125_A - entity.field_70125_A, 1.0f, 0.0f, 0.0f);
                }
            } else {
                GlStateManager.func_179109_b(0.0f, 0.0f, -0.1f);
            }
            if (!this.field_78531_r.field_71474_y.field_74325_U) {
                float yaw = entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks + 180.0f;
                float pitch = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks;

                if (entity instanceof EntityAnimal) {
                    EntityAnimal entityanimal = (EntityAnimal) entity;
                    yaw = entityanimal.field_70758_at + (entityanimal.field_70759_as - entityanimal.field_70758_at) * partialTicks + 180.0f;
                }
                IBlockState block = ActiveRenderInfo.func_186703_a(this.field_78531_r.field_71441_e, entity, partialTicks);
                EntityViewRenderEvent.CameraSetup event2 = new EntityViewRenderEvent.CameraSetup((EntityRenderer)((Object) this), entity, block, partialTicks, yaw, pitch, 0.0f);
                MinecraftForge.EVENT_BUS.post(event2);
                GlStateManager.func_179114_b(event2.getRoll(), 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(event2.getPitch(), 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(event2.getYaw(), 0.0f, 1.0f, 0.0f);
            }
            GlStateManager.func_179109_b(0.0f, -f, 0.0f);
            double doubleValue2 = entity.field_70169_q + (entity.field_70165_t - entity.field_70169_q) * (double) partialTicks;
            double doubleValue3 = entity.field_70167_r + (entity.field_70163_u - entity.field_70167_r) * (double) partialTicks + (double) f;
            double doubleValue4 = entity.field_70166_s + (entity.field_70161_v - entity.field_70166_s) * (double) partialTicks;
            this.field_78500_U = this.field_78531_r.field_71438_f.func_72721_a(doubleValue2, doubleValue3, doubleValue4, partialTicks);
        }
    }

    @Inject(
            method = {"setupCameraTransform"},
            at = {
                @At(
                        value = "INVOKE",
                        target = "Lnet/minecraft/client/renderer/EntityRenderer;applyBobbing(F)V",
                        shift = At.Shift.BEFORE)
            })
    private void setupCameraViewBobbingBefore(CallbackInfo callbackInfo) {
        if (LiquidBounce.moduleManager.requireModule(Tracers.class).getState()) {
            GL11.glPushMatrix();
        }
    }

    @Inject(
            method = {"setupCameraTransform"},
            at = {
                @At(
                        value = "INVOKE",
                        target = "Lnet/minecraft/client/renderer/EntityRenderer;applyBobbing(F)V",
                        shift = At.Shift.AFTER)
            })
    private void setupCameraViewBobbingAfter(CallbackInfo callbackInfo) {
        if (LiquidBounce.moduleManager.requireModule(Tracers.class).getState()) {
            GL11.glPopMatrix();
        }
    }

    @Overwrite
    public void func_78473_a(float partialTicks) {
        Entity entity = this.field_78531_r.func_175606_aa();
        if (entity != null && this.field_78531_r.field_71441_e != null) {
            RayTraceResult movingObjectPosition;
            this.field_78531_r.field_71424_I.func_76320_a("pick");
            this.field_78531_r.field_147125_j = null;
            Reach reach2 = (Reach) LiquidBounce.moduleManager.requireModule(Reach.class);
            double doubleValue = reach2.getState() ? (double) reach2.getMaxRange() : (double) this.field_78531_r.field_71442_b.func_78757_d();
            this.field_78531_r.field_71476_x =
                    entity.func_174822_a(reach2.getState() ? (double)((Float) reach2.getBuildReachValue().get()).floatValue() : doubleValue, partialTicks);
            Vec3d vec3d = entity.func_174824_e(partialTicks);
            boolean flag = false;

            double doubleValue2 = doubleValue;
            if (this.field_78531_r.field_71442_b.func_78749_i()) {
                doubleValue = doubleValue2 = 6.0;
            } else if (doubleValue > 3.0) {
                flag = true;
            }
            if (this.field_78531_r.field_71476_x != null) {
                doubleValue2 = this.field_78531_r.field_71476_x.field_72307_f.func_72438_d(vec3d);
            }
            if (reach2.getState()
                    && (movingObjectPosition =
                                    entity.func_174822_a(doubleValue2 = (double)((Float) reach2.getCombatReachValue().get()).floatValue(), partialTicks))
                            != null) {
                doubleValue2 = movingObjectPosition.field_72307_f.func_72438_d(vec3d);
            }
            Vec3d vec3d1 = entity.func_70676_i(1.0f);
            Vec3d vec3d2 = vec3d.func_72441_c(vec3d1.field_72450_a * doubleValue, vec3d1.field_72448_b * doubleValue, vec3d1.field_72449_c * doubleValue);
            this.field_78528_u = null;
            Vec3d vec3d3 = null;

            List<Entity> list =
                    this.field_78531_r.field_71441_e.func_175674_a(
                            entity,
                            entity.func_174813_aQ().func_72321_a(vec3d1.field_72450_a * doubleValue, vec3d1.field_72448_b * doubleValue, vec3d1.field_72449_c * doubleValue).func_72314_b(1.0, 1.0, 1.0),
                            Predicates.and(
                                    EntitySelectors.field_180132_d,
                                    p_apply_1_ -> p_apply_1_ != null && p_apply_1_.func_70067_L()));
            double doubleValue3 = doubleValue2;
            for (Entity entity1 : list) {
                double doubleValue4;
                AxisAlignedBB axisalignedbb = entity1.func_174813_aQ().func_186662_g(entity1.func_70111_Y());
                RayTraceResult raytraceresult = axisalignedbb.func_72327_a(vec3d, vec3d2);
                if (axisalignedbb.func_72318_a(vec3d)) {
                    if (!(doubleValue3 >= 0.0)) continue;
                    this.field_78528_u = entity1;
                    vec3d3 = raytraceresult == null ? vec3d : raytraceresult.field_72307_f;
                    doubleValue3 = 0.0;
                    continue;
                }
                if (raytraceresult == null
                        || !((doubleValue4 = vec3d.func_72438_d(raytraceresult.field_72307_f))
                                        < doubleValue3)
                                && doubleValue3 != 0.0) continue;
                if (entity1.func_184208_bv() == entity.func_184208_bv()
                        && !entity1.canRiderInteract()) {
                    if (doubleValue3 != 0.0) continue;
                    this.field_78528_u = entity1;
                    vec3d3 = raytraceresult.field_72307_f;
                    continue;
                }
                this.field_78528_u = entity1;
                vec3d3 = raytraceresult.field_72307_f;
                doubleValue3 = doubleValue4;
            }
            if (this.field_78528_u != null
                    && flag
                    && vec3d.func_72438_d(vec3d3)
                            > (reach2.getState()
                                    ? (double)
                                            ((Float) reach2.getCombatReachValue().get()).floatValue()
                                    : 3.0)) {
                this.field_78528_u = null;
                this.field_78531_r.field_71476_x = new RayTraceResult(RayTraceResult.Type.MISS, vec3d3, null, new BlockPos(vec3d3));
            }
            if (this.field_78528_u != null
                    && (doubleValue3 < doubleValue2 || this.field_78531_r.field_71476_x == null)) {
                this.field_78531_r.field_71476_x = new RayTraceResult(this.field_78528_u, vec3d3);
                if (this.field_78528_u instanceof EntityLivingBase
                        || this.field_78528_u instanceof EntityItemFrame) {
                    this.field_78531_r.field_147125_j = this.field_78528_u;
                }
            }
            this.field_78531_r.field_71424_I.func_76319_b();
        }
    }
}
