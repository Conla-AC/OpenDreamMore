package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "BowAimbot",
        description = "Automatically aims at players when using a bow.",
        category = ModuleCategory.COMBAT)
public final class BowAimbot extends Module {
    private final BoolValue silentValue;
    private final BoolValue predictValue;
    private final BoolValue throughWallsValue;
    private final FloatValue predictSizeValue;
    private final ListValue priorityValue;
    private final BoolValue markValue;
    private IEntity target;

    @Override
    public void onDisable() {
        IEntity iEntity = null;

        this.target = iEntity;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IItem item;
        IClassProvider classProvider;

        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        this.target = (IEntity) null;
        classProvider = MinecraftInstance.classProvider;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            IItemStack itemStack = player.getItemInUse();
            if (itemStack != null) {
                item = itemStack.getItem();

            } else {
                item = null;
            }
        } else {
            item = null;
        }

        if (classProvider.isItemBow(item)) {
            boolean throughWalls = (Boolean) this.throughWallsValue.get();

            IEntity entity = this.getTarget(throughWalls, (String) this.priorityValue.get());
            if (entity == null) {
                return;
            }

            this.target = entity;
            IEntity entity2 = this.target;

            boolean silent = (Boolean) this.silentValue.get();

            boolean predict = (Boolean) this.predictValue.get();

            RotationUtils.the(entity2, silent, predict, ((Number) this.predictSizeValue.get()).floatValue());
        }
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");

        if (this.target == null) {
            return;
        }

        if (StringsKt__StringsJVMKt.equals((String)((Value) this.priorityValue).get(), "Multi", true)) {
            return;
        }

        if (!((Boolean) ((Value) this.markValue).get()).booleanValue()) {
            return;
        }

        RenderUtilities.the(this.target, new Color(37, 126, 255, 70));
    }

    private final IEntity getTarget(boolean flag, String text) {
        int intValue;

        IWorldClient world = MinecraftInstance.mc.getTheWorld();
        if (world == null) {
            Intrinsics.throwNpe();
        }

        Iterable loadedEntityList = world.getLoadedEntityList();

        ArrayList valueList = new ArrayList();

        for (Object value : loadedEntityList) {
            boolean flag2;

            IEntity entity = (IEntity) value;
            if (MinecraftInstance.classProvider.isEntityLivingBase(entity)
                    && EntityTargetingUtils.the(entity, true)) {
                if (!flag) {
                    IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                    if (player == null) {
                        Intrinsics.throwNpe();
                    }
                    if (player.canEntityBeSeen(entity)) {

                        flag2 = true;

                    } else {
                        flag2 = false;
                    }
                } else {
                    flag2 = true;
                }
            } else {
                flag2 = false;
            }

            if (flag2) {
                valueList.add(value);
            }
        }

        List valueList2 = valueList;

        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.toUpperCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");

        text2.hashCode();

        switch (text2) {
            case "HEALTH":
                {
                    Iterable iterable = valueList2;

                    Iterator iterator = iterable.iterator();
                    Object value2;
                    if (!iterator.hasNext()) {
                        value2 = null;
                    } else {
                        Object value3 = iterator.next();
                        if (!iterator.hasNext()) {
                            value2 = value3;
                        } else {
                            float health = ((IEntity) value3).asEntityLivingBase().getHealth();

                            while (true) {
                                Object value4 = iterator.next();

                                float health2 = ((IEntity) value4).asEntityLivingBase().getHealth();
                                intValue = Float.compare(health, health2);
                                if (intValue > 0) {
                                    value3 = value4;
                                    health = health2;
                                }

                                if (!iterator.hasNext()) {
                                    break;
                                }
                            }

                            value2 = value3;
                        }
                    }

                    return (IEntity) value2;
                }

            case "DIRECTION":
                {
                    Iterable iterable2 = valueList2;

                    Iterator iterator2 = iterable2.iterator();
                    Object value5;
                    if (iterator2.hasNext()) {
                        Object value6 = iterator2.next();
                        if (iterator2.hasNext()) {
                            double doubleValue = RotationUtils.the((IEntity) value6);

                            do {
                                Object value7 = iterator2.next();

                                double doubleValue2 = RotationUtils.the((IEntity) value7);
                                if (Double.compare(doubleValue, doubleValue2) > 0) {
                                    value6 = value7;
                                    doubleValue = doubleValue2;
                                }
                            } while (iterator2.hasNext());

                            value5 = value6;
                        } else {
                            value5 = value6;
                        }
                    } else {
                        value5 = null;
                    }

                    return (IEntity) value5;
                }

            case "DISTANCE":
                {
                    Iterable iterable3 = valueList2;

                    Iterator iterator3 = iterable3.iterator();
                    Object value8;
                    if (!iterator3.hasNext()) {
                        value8 = null;
                    } else {
                        Object value9 = iterator3.next();
                        if (!iterator3.hasNext()) {
                            value8 = value9;
                        } else {
                            IEntity entity2 = (IEntity) value9;

                            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                            if (player2 == null) {
                                Intrinsics.throwNpe();
                            }

                            float distanceToEntity = player2.getDistanceToEntity(entity2);

                            do {
                                Object value10 = iterator3.next();
                                IEntity entity3 = (IEntity) value10;

                                IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                                if (player3 == null) {
                                    Intrinsics.throwNpe();
                                }

                                float distanceToEntity2 = player3.getDistanceToEntity(entity3);
                                if (Float.compare(distanceToEntity, distanceToEntity2) > 0) {
                                    value9 = value10;
                                    distanceToEntity = distanceToEntity2;
                                }
                            } while (iterator3.hasNext());

                            value8 = value9;
                        }
                    }

                    return (IEntity) value8;
                }
        }

        return null;
    }

    public final boolean hasTarget() {
        if (this.target == null) return false;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        IEntity iEntity = this.target;
        if (iEntity == null) {
            Intrinsics.throwNpe();
        }
        return player.canEntityBeSeen(iEntity);
    }

    public BowAimbot() {
        this.silentValue = new BoolValue("Silent", true);
        this.predictValue = new BoolValue("Predict", true);
        this.throughWallsValue = new BoolValue("ThroughWalls", false);
        this.predictSizeValue = new FloatValue("PredictSize", 2.0f, 0.1F, 5.0F);
        String[] stringArray = new String[] {"Health", "Distance", "Direction"};

        this.priorityValue = new ListValue("Priority", stringArray, "Direction");
        this.markValue = new BoolValue("Mark", true);
    }
}
