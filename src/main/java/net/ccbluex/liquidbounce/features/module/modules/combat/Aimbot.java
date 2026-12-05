package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityUtils;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Aimbot",
        description = "Automatically faces selected entities around you.",
        category = ModuleCategory.COMBAT)
public final class Aimbot extends Module {
    private final FloatValue rangeValue;
    private final FloatValue turnSpeedValue;
    private final FloatValue fOVValue;
    private final BoolValue centerValue;
    private final BoolValue lockValue;
    private final BoolValue onClickValue;
    private final BoolValue jitterValue;
    private final Stopwatch have;

    @EventTarget
    public final void onStrafe(@NotNull StrafeEvent strafeEvent) {
        Intrinsics.checkParameterIsNotNull(strafeEvent, "");
        if (MinecraftInstance.mc.getGameSettings().getKeyBindAttack().isKeyDown()) {
            this.have.the();
        }

        if ((Boolean) this.onClickValue.get() && this.have.the(250L << 8193)) {
            return;
        }

        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            IEntityPlayerSP player2 = player;

            float floatValue = ((Number) this.rangeValue.get()).floatValue();
            IWorldClient world = MinecraftInstance.mc.getTheWorld();
            if (world == null) {
                Intrinsics.throwNpe();
            }

            Iterable loadedEntityList = world.getLoadedEntityList();
            boolean flag;
            ArrayList valueList = new ArrayList();
            boolean flag2;

            for (Object value : loadedEntityList) {
                boolean flag3;

                IEntity entity = (IEntity) value;
                if (EntityTargetingUtils.the(entity, true)
                        && player2.canEntityBeSeen(entity)
                        && EntityUtils.the(player2, entity) <= floatValue
                        && RotationUtils.the(entity)
                                <= ((Number) this.fOVValue.get()).doubleValue()) {
                    flag3 = true;
                } else {
                    flag3 = false;
                }

                if (flag3) {
                    valueList.add(value);
                }
            }

            loadedEntityList = valueList;

            IEntity target = null;
            Iterator iterator = loadedEntityList.iterator();
            if (iterator.hasNext()) {
                Object value2 = iterator.next();
                if (!iterator.hasNext()) {
                    target = (IEntity) value2;
                } else {
                    double doubleValue = RotationUtils.the((IEntity) value2);

                    do {
                        Object value3 = iterator.next();

                        double doubleValue2 = RotationUtils.the((IEntity) value3);
                        if (Double.compare(doubleValue, doubleValue2) > 0) {
                            value2 = value3;
                            doubleValue = doubleValue2;
                        }
                    } while (iterator.hasNext());

                    target = (IEntity) value2;
                }
            } else {
                target = null;
            }

            IEntity entity2 = target;
            if (target != null
                    && ((Boolean) this.lockValue.get()
                            || !RotationUtils.the(entity2, (double) floatValue))) {
                Rotation rotation = new Rotation(player2.getRotationYaw(), player2.getRotationPitch());

                Boolean center = (Boolean) this.centerValue.get();
                Rotation rotation2;
                if (center) {
                    rotation2 = RotationUtils.be(RotationUtils.the(entity2.getEntityBoundingBox()), true);
                } else {
                    rotation2 = RotationUtils.be(entity2.getEntityBoundingBox(), false, false, true, false, floatValue).be();
                }

                Rotation rotation3 = RotationUtils.the(rotation, rotation2, (float)(((Number) this.turnSpeedValue.get()).doubleValue() + Math.random()));
                Intrinsics.checkExpressionValueIsNotNull(rotation3, "");

                IEntityPlayer player3 = player2;
                rotation3.toPlayer(player3);

                if ((Boolean) this.jitterValue.get()) {
                    flag = Random.Default.nextBoolean();

                    boolean flag4 = Random.Default.nextBoolean();

                    boolean flag5 = Random.Default.nextBoolean();

                    flag2 = Random.Default.nextBoolean();
                    if (flag) {
                        float rotationYaw = player2.getRotationYaw();
                        float floatValue2;
                        if (!flag5) {
                            floatValue2 = RandomUtils.the.nextFloat(0.0F, 1.0F);
                        } else {
                            floatValue2 = -RandomUtils.the.nextFloat(0.0F, 1.0F);
                        }

                        player2.setRotationYaw(rotationYaw + floatValue2);
                    }

                    if (flag4) {
                        float rotationPitch = player2.getRotationPitch();
                        float floatValue3;
                        if (flag2) {
                            floatValue3 = -RandomUtils.the.nextFloat(0.0F, 1.0F);
                        } else {
                            floatValue3 = RandomUtils.the.nextFloat(0.0F, 1.0F);
                        }

                        player2.setRotationPitch(rotationPitch + floatValue3);

                        if (!(player2.getRotationPitch() > 90)) {
                            if (player2.getRotationPitch() < -90) {
                                player2.setRotationPitch(-90.0F);
                            }
                        } else {
                            player2.setRotationPitch(90.0F);
                        }
                    }
                }
            }
        }
    }

    public Aimbot() {
        this.rangeValue = new FloatValue("Range", 4.4F, 1.0f, 8.0F);
        this.turnSpeedValue = new FloatValue("TurnSpeed", 2.0f, 1.0f, 180.0F);
        this.fOVValue = new FloatValue("FOV", 180.0F, 1.0f, 180.0F);
        this.centerValue = new BoolValue("Center", false);
        this.lockValue = new BoolValue("Lock", true);
        this.onClickValue = new BoolValue("OnClick", false);
        this.jitterValue = new BoolValue("Jitter", false);
        this.have = new Stopwatch();
    }
}
