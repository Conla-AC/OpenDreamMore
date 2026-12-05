package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.function.Consumer;
import javax.vecmath.Vector3d;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityRaycastUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.math.VectorPathUtils;

@ModuleInfo(
        name = "TeleportHit",
        description = "Allows to hit entities from far away.",
        category = ModuleCategory.COMBAT)
public class TeleportHit extends Module {
    private IEntityLivingBase the;
    private boolean be;

    @EventTarget
    public void onMotion(MotionEvent motionEvent) {
        if (motionEvent.be() != EventState.PRE) {
            return;
        }
        IEntity entity = EntityRaycastUtils.the(100.0D, MinecraftInstance.classProvider::isEntityLivingBase);
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            return;
        }
        if (MinecraftInstance.mc.getGameSettings().getKeyBindAttack().isKeyDown()
                && EntityTargetingUtils.the(entity, true)
                && entity.getDistanceSqToEntity(iEntityPlayerSP) >= 1.0) {
            this.the = entity.asEntityLivingBase();
        }
        if (this.the == null) {
            this.be = false;
            return;
        }
        if (!this.be) {
            this.be = true;
            return;
        }
        if (iEntityPlayerSP.getFallDistance() > 0.0F) {
            WVec3 wVec3;

            WVec3 wVec32 = wVec3 = RotationUtils.be(new Rotation(iEntityPlayerSP.getRotationYaw(), 0.0f));

            double d = iEntityPlayerSP.getPosX() + wVec32.getXCoord() * (double)(iEntityPlayerSP.getDistanceToEntity(this.the) - 1.0f);
            WVec3 wVec33 = wVec3;

            double doubleValue = iEntityPlayerSP.getPosZ() + wVec33.getZCoord() * (double)(iEntityPlayerSP.getDistanceToEntity(this.the) - 1.0f);

            VectorPathUtils.the(d, (double)((WVec3i) this.the.getPosition()).getY() + 0.25D + 1.0, doubleValue, 4.0D).forEach(
                            (Consumer<Vector3d>)
                                    point -> {
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(point.getX(), point.getY(), point.getZ(), false));
                                    });
            iEntityPlayerSP.swingItem();

            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketUseEntity((IEntity) this.the, ICPacketUseEntity.WAction.ATTACK));

            iEntityPlayerSP.onCriticalHit(this.the);

            this.be = false;
            Object value = null;

            this.the = (IEntityLivingBase) value;
            return;
        }
        if (iEntityPlayerSP.getOnGround()) {
            iEntityPlayerSP.jump();
        }
    }
}
