package net.ccbluex.liquidbounce.injection.forge.mixins.entity;

import java.util.Objects;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.misc.NameProtect;
import net.ccbluex.liquidbounce.features.module.modules.render.NoFOV;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {AbstractClientPlayer.class})
public abstract class MixinAbstractClientPlayer extends MixinEntityPlayer {
    @Inject(
            method = {"getFovModifier"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void getFovModifier(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        NoFOV fovModule = (NoFOV) LiquidBounce.moduleManager.requireModule(NoFOV.class);
        if (Objects.requireNonNull(fovModule).getState()) {
            float newFOV = ((Float) fovModule.getFovValue().get()).floatValue();
            if (!this.func_184587_cr()) {
                callbackInfoReturnable.setReturnValue(Float.valueOf(newFOV));
                return;
            }
            if (this.func_184607_cu().func_77973_b() != Items.field_151031_f) {
                callbackInfoReturnable.setReturnValue(Float.valueOf(newFOV));
                return;
            }

            float floatValue = (float) this.func_184605_cv() / 20.0f;
            floatValue = floatValue > 1.0f ? 1.0f : floatValue * floatValue;
            callbackInfoReturnable.setReturnValue(Float.valueOf(newFOV *= 1.0f - floatValue * 0.15f));
        }
    }

    @Inject(
            method = {"getLocationSkin()Lnet/minecraft/util/ResourceLocation;"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void getSkin(CallbackInfoReturnable<ResourceLocation> callbackInfoReturnable) {
        NameProtect nameProtect = (NameProtect) LiquidBounce.moduleManager.requireModule(NameProtect.class);
        if (Objects.requireNonNull(nameProtect).getState()
                && ((Boolean) nameProtect.skinProtectValue.get()).booleanValue()) {
            if (!((Boolean) nameProtect.allPlayersValue.get()).booleanValue()
                    && !Objects.equals(this.func_146103_bH().getName(), Minecraft.func_71410_x().field_71439_g.func_146103_bH().getName())) {
                return;
            }
            callbackInfoReturnable.setReturnValue(DefaultPlayerSkin.func_177334_a(this.func_110124_au()));
        }
    }
}
