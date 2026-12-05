package net.ccbluex.liquidbounce.injection.forge.mixins.client;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.movement.InventoryMove;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = {KeyBinding.class})
public abstract class MixinKeyBinding {
    @Shadow public boolean field_74513_e;

    @Overwrite
    public boolean func_151470_d() {
        return ((InventoryMove) LiquidBounce.moduleManager.getModule(InventoryMove.class)).getState()
                ? this.field_74513_e
                : this.field_74513_e
                        && this.getKeyConflictContext().isActive()
                        && this.getKeyModifier().isActive(this.getKeyConflictContext());
    }

    @Shadow
    public abstract IKeyConflictContext getKeyConflictContext();

    @Shadow
    public abstract KeyModifier getKeyModifier();
}
