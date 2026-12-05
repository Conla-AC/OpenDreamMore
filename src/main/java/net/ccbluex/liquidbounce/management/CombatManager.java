package net.ccbluex.liquidbounce.management;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EntityKillEvent;
import net.ccbluex.liquidbounce.event.Event;
import net.ccbluex.liquidbounce.event.EventManager;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.utils.ClientRuntimeHooks;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.entity.EntityUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ProtectionMarkerOf
public final class CombatManager extends MinecraftInstance implements Listenable {
    private final Stopwatch the;
    private boolean inCombat;
    private int kills;
    @Nullable private IEntityLivingBase target;
    @NotNull private final Stopwatch a;
    private final ArrayList<IEntityLivingBase> attackedList;

    public final boolean getInCombat() {
        return this.inCombat;
    }

    public final void setInCombat(boolean flag) {
        this.inCombat = flag;
    }

    public final int getKills() {
        return this.kills;
    }

    public final void setKills(int intValue) {
        this.kills = intValue;
    }

    @Nullable
    public final IEntityLivingBase getTarget() {
        return this.target;
    }

    public final void setTarget(@Nullable IEntityLivingBase iEntityLivingBase) {
        this.target = iEntityLivingBase;
    }

    @NotNull
    public final Stopwatch of() {
        return this.a;
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkParameterIsNotNull(attackEvent, "");

        if (attackEvent.getTargetEntity() instanceof IEntityLivingBase) {
            this.target = (IEntityLivingBase) attackEvent.getTargetEntity();

            this.attackedList.add((IEntityLivingBase) attackEvent.getTargetEntity());
        }
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");

        if (this.target != null) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            IEntity entity = player;
            if (this.target == null) {
                Intrinsics.throwNpe();
            }
            double doubleValue;
            if (((doubleValue = EntityUtils.the(entity, this.target) - 7) == 0.0
                            ? 0
                            : (doubleValue < 0.0 ? -1 : 1))
                    <= 0) {
                if (this.target == null) {
                    Intrinsics.throwNpe();
                }
                if (!(this.target.getHealth() <= 0)) {
                    if (this.target == null) {
                        Intrinsics.throwNpe();
                    }
                    if (this.target.isDead()) {

                        this.target = (IEntityLivingBase) null;
                    }
                } else {

                    this.target = (IEntityLivingBase) null;
                }
            } else {

                this.target = (IEntityLivingBase) null;
            }
        }

        this.inCombat = false;
        long longValue = -1997182082;

        longValue >>>= 17984;

        longValue >>>= 3136;

        long longValue2 = longValue ^ 9223372035856184395L << 25345;

        if (!this.the.the(longValue2)) {
            this.inCombat = true;
        } else {

            if (this.target != null) {
                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                if (player2 == null) {
                    Intrinsics.throwNpe();
                }
                if (this.target == null) {
                    Intrinsics.throwNpe();
                }
                if (!(player2.getDistanceToEntity(this.target) > 7) && this.inCombat) {
                    if (this.target == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!this.target.isDead()) {
                        this.inCombat = true;

                    } else {
                        this.target = (IEntityLivingBase) null;
                    }
                } else {
                    this.target = (IEntityLivingBase) null;
                }
            }

            Iterable attackedList = this.attackedList;

            ArrayList valueList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(attackedList, 10));

            Iterator iterator = attackedList.iterator();

            while (true) {
                if (!iterator.hasNext()) {
                    attackedList = valueList;

                    for (Object value : attackedList) {
                        IEntityLivingBase entity2 = (IEntityLivingBase) value;

                        if (entity2.isDead() || entity2.getHealth() <= 0) {
                            this.attackedList.remove(entity2);

                            this.kills = this.kills + 1;

                            EventManager eventManager = LiquidBounce.INSTANCE.getEventManager();
                            Event event2 = new EntityKillEvent(entity2);

                            eventManager.callEvent(event2);
                        }
                    }

                    return;
                }

                valueList.add((IEntityLivingBase) iterator.next());
            }
        }
    }

    @EventTarget
    public final void onWorld(@NotNull WorldEvent worldEvent) {
        Intrinsics.checkParameterIsNotNull(worldEvent, "");

        ClientRuntimeHooks.the.be();
    }

    public CombatManager() {
        this.the = new Stopwatch();
        this.a = new Stopwatch();
        this.attackedList = new ArrayList();
    }
}
