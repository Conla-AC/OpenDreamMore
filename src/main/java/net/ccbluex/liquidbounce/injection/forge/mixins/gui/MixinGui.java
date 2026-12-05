package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = {Gui.class})
public abstract class MixinGui {
    @Shadow protected float field_73735_i;

    @Shadow
    public abstract void func_73729_b(
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            int intValue6);
}
