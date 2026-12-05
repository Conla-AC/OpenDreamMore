package net.ccbluex.liquidbounce.features.module.modules.movement;

import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;

@ModuleInfo(
        name = "Sprint",
        description = "Automatically sprints all the time.",
        category = ModuleCategory.MOVEMENT)
public class Sprint extends Module {
    public final BoolValue allDirectionsValue;
    public final BoolValue blindnessValue;
    public final BoolValue foodValue;
    public final BoolValue checkServerSideValue;
    public final BoolValue checkServerSideOnlyGroundValue;

    public Sprint() {
        this.allDirectionsValue = new BoolValue("AllDirections", true);
        this.blindnessValue = new BoolValue("Blindness", true);
        this.foodValue = new BoolValue("Food", true);
        this.checkServerSideValue = new BoolValue("CheckServerSide", false);
        this.checkServerSideOnlyGroundValue = new BoolValue("CheckServerSideOnlyGround", false);
    }

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {

        if (!(!MovementUtils.of()
                || MinecraftInstance.mc.getThePlayer().isSneaking()
                || ((Boolean) ((Value) this.blindnessValue).get()).booleanValue()
                        && MinecraftInstance.mc.getThePlayer().isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.BLINDNESS))
                || ((Boolean) ((Value) this.foodValue).get()).booleanValue()
                        && !((float)
                                        MinecraftInstance.mc.getThePlayer().getFoodStats().getFoodLevel()
                                > 6.0F)
                        && !MinecraftInstance.mc.getThePlayer().getCapabilities().getAllowFlying()
                || ((Boolean) ((Value) this.checkServerSideValue).get()).booleanValue()
                        && !(!MinecraftInstance.mc.getThePlayer().getOnGround()
                                && ((Boolean)((Value) this.checkServerSideOnlyGroundValue).get()).booleanValue())
                        && !(((Boolean) ((Value) this.allDirectionsValue).get()).booleanValue()
                                || RotationUtils.the == null)
                        && RotationUtils.the(new Rotation(MinecraftInstance.mc.getThePlayer().getRotationYaw(), MinecraftInstance.mc.getThePlayer().getRotationPitch()))
                                > 30.0D)) {

            if (!((Boolean) ((Value) this.allDirectionsValue).get()).booleanValue()
                    && !(MinecraftInstance.mc.getThePlayer().getMovementInput().getMoveForward()
                            >= 0.8F)) {
                return;
            }
            MinecraftInstance.mc.getThePlayer().setSprinting(true);
            return;
        }
        MinecraftInstance.mc.getThePlayer().setSprinting(false);
    }
}
