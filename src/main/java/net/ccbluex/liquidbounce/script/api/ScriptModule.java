package net.ccbluex.liquidbounce.script.api;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jdk.nashorn.api.scripting.JSObject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.ClickBlockEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.KeyEvent;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.SessionEvent;
import net.ccbluex.liquidbounce.event.SlowDownEvent;
import net.ccbluex.liquidbounce.event.StepConfirmEvent;
import net.ccbluex.liquidbounce.event.StepEvent;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "ScriptModule", description = "Empty", category = ModuleCategory.MISC)
public final class ScriptModule extends Module {
    static final KProperty[] $$delegatedProperties;
    private final HashMap<String, JSObject> events;
    private final LinkedHashMap<String, Value<?>> _values;
    private String _tag;
    @NotNull private final Lazy settings$delegate;
    private final JSObject moduleObject;

    static {
        $$delegatedProperties =
                new KProperty[] {
                    Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ScriptModule.class), "settings", "getSettings()Ljava/util/LinkedHashMap;"))
                };
    }

    @NotNull
    public final LinkedHashMap<String, Value<?>> getSettings() {
        Lazy lazy = this.settings$delegate;

        KProperty kProperty = $$delegatedProperties[0];

        return (LinkedHashMap) lazy.getValue();
    }

    @Override
    @NotNull
    public List<Value<?>> getValues() {
        Collection<Value<?>> collection = this._values.values();
        Intrinsics.checkExpressionValueIsNotNull(collection, "");
        return CollectionsKt.toList((Iterable) collection);
    }

    @Override
    @Nullable
    public String getTag() {
        return this._tag;
    }

    public void setTag(@Nullable String value2) {
        this._tag = value2;
    }

    public final void on(@NotNull String eventName, @NotNull JSObject handler) {
        Intrinsics.checkParameterIsNotNull(eventName, "");
        Intrinsics.checkParameterIsNotNull(handler, "");
        ((Map) this.events).put(eventName, handler);
    }

    @Override
    public void onEnable() {
        ScriptModule.callEvent$default(this, "enable", null, 2, null);
    }

    @Override
    public void onDisable() {
        ScriptModule.callEvent$default(this, "disable", null, 2, null);
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        ScriptModule.callEvent$default(this, "update", null, 2, null);
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "");
        this.callEvent("motion", motionEvent);
    }

    @EventTarget
    public final void onRender2D(@NotNull Render2DEvent render2DEvent) {
        Intrinsics.checkParameterIsNotNull(render2DEvent, "");
        this.callEvent("render2D", render2DEvent);
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");
        this.callEvent("render3D", render3DEvent);
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        this.callEvent("packet", packetEvent);
    }

    @EventTarget
    public final void onJump(@NotNull JumpEvent jumpEvent) {
        Intrinsics.checkParameterIsNotNull(jumpEvent, "");
        this.callEvent("jump", jumpEvent);
    }

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkParameterIsNotNull(attackEvent, "");
        this.callEvent("attack", attackEvent);
    }

    @EventTarget
    public final void onKey(@NotNull KeyEvent keyEvent) {
        Intrinsics.checkParameterIsNotNull(keyEvent, "");
        this.callEvent("key", keyEvent);
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
        this.callEvent("move", moveEvent);
    }

    @EventTarget
    public final void onStep(@NotNull StepEvent stepEvent) {
        Intrinsics.checkParameterIsNotNull(stepEvent, "");
        this.callEvent("step", stepEvent);
    }

    @EventTarget
    public final void onStepConfirm(@NotNull StepConfirmEvent stepConfirmEvent) {
        Intrinsics.checkParameterIsNotNull(stepConfirmEvent, "");
        ScriptModule.callEvent$default(this, "stepConfirm", null, 2, null);
    }

    @EventTarget
    public final void onWorld(@NotNull WorldEvent worldEvent) {
        Intrinsics.checkParameterIsNotNull(worldEvent, "");
        this.callEvent("world", worldEvent);
    }

    @EventTarget
    public final void onSession(@NotNull SessionEvent sessionEvent) {
        Intrinsics.checkParameterIsNotNull(sessionEvent, "");
        ScriptModule.callEvent$default(this, "session", null, 2, null);
    }

    @EventTarget
    public final void onClickBlock(@NotNull ClickBlockEvent clickBlockEvent) {
        Intrinsics.checkParameterIsNotNull(clickBlockEvent, "");
        this.callEvent("clickBlock", clickBlockEvent);
    }

    @EventTarget
    public final void onStrafe(@NotNull StrafeEvent strafeEvent) {
        Intrinsics.checkParameterIsNotNull(strafeEvent, "");
        this.callEvent("strafe", strafeEvent);
    }

    @EventTarget
    public final void onSlowDown(@NotNull SlowDownEvent slowDownEvent) {
        Intrinsics.checkParameterIsNotNull(slowDownEvent, "");
        this.callEvent("slowDown", slowDownEvent);
    }

    private final void callEvent(String eventName, Object payload) {
        try {
            JSObject jSObject = this.events.get(eventName);
            if (jSObject != null) {
                jSObject.call((Object) this.moduleObject, payload);
            }
        } catch (Throwable throwable) {
            ClientUtils.getLogger().error("[ScriptAPI] Exception in module '" + this.getName() + "'!", throwable);
        }
    }

    static void callEvent$default(
            ScriptModule scriptModule,
            String eventName,
            Object payload,
            int intValue,
            Object value) {
        if ((intValue & 2) != 0) {
            payload = null;
        }
        scriptModule.callEvent(eventName, payload);
    }

    private static JSObject checkedModuleObject(JSObject moduleObject) {
        Intrinsics.checkParameterIsNotNull(moduleObject, "");
        return moduleObject;
    }

    public ScriptModule(@NotNull JSObject moduleObject) {
        this(checkedModuleObject(moduleObject), true);
    }

    private ScriptModule(JSObject moduleObject, boolean checked) {
        this.moduleObject = moduleObject;
        this.events = new HashMap();
        this._values = new LinkedHashMap();
        this.settings$delegate = LazyKt.lazy(new ScriptModule$settings$2(this));
        Object member = this.moduleObject.getMember("name");
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        this.setName((String) member);
        Object member2 = this.moduleObject.getMember("description");
        if (member2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        this.setDescription((String) member2);
        Object member3 = this.moduleObject.getMember("category");
        if (member3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        String categoryString = (String) member3;
        for (ModuleCategory category : ModuleCategory.values()) {
            if (!StringsKt.equals(categoryString, category.and(), true)) continue;
            this.setCategory(category);
        }
        if (this.moduleObject.hasMember("settings")) {
            Object member4 = this.moduleObject.getMember("settings");
            if (member4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type jdk.nashorn.api.scripting.JSObject");
            }
            JSObject settings2 = (JSObject) member4;
            for (String settingName : settings2.keySet()) {
                Map map = this._values;

                Intrinsics.checkExpressionValueIsNotNull(settingName, "");
                Object member5 = settings2.getMember(settingName);
                if (member5 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.value.Value<*>");
                }
                map.put(settingName, (Value) member5);
            }
        }
        if (this.moduleObject.hasMember("tag")) {
            Object member6 = this.moduleObject.getMember("tag");
            if (member6 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            this._tag = (String) member6;
        }
    }

    public static final LinkedHashMap access$get_values$p(ScriptModule $this) {
        return $this._values;
    }
}
