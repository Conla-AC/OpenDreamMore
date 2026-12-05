package net.ccbluex.liquidbounce.script.api.global;

import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ClickGuiIntegerValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import org.jetbrains.annotations.NotNull;

public final class Setting {
    public static final Setting INSTANCE;

    @JvmStatic
    @NotNull
    public static final BoolValue recoveredMethod_81c6d6ce24ac(@NotNull JSObject settingInfo) {
        Intrinsics.checkParameterIsNotNull(settingInfo, "");
        Object member = settingInfo.getMember("name");
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        String name = (String) member;
        Object member2 = settingInfo.getMember("default");
        if (member2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
        }
        boolean flag = (Boolean) member2;
        return new BoolValue(name, flag);
    }

    @JvmStatic
    @NotNull
    public static final IntegerValue integer(@NotNull JSObject settingInfo) {
        Intrinsics.checkParameterIsNotNull(settingInfo, "");
        Object member = settingInfo.getMember("name");
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        String name = (String) member;
        Object member2 = settingInfo.getMember("default");
        if (member2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
        }
        int intValue = ((Number) member2).intValue();
        Object member3 = settingInfo.getMember("min");
        if (member3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
        }
        int min = ((Number) member3).intValue();
        Object member4 = settingInfo.getMember("max");
        if (member4 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
        }
        int max = ((Number) member4).intValue();
        return new IntegerValue(name, intValue, min, max);
    }

    @JvmStatic
    @NotNull
    public static final FloatValue recoveredMethod_bf7ca7d84989(@NotNull JSObject settingInfo) {
        Intrinsics.checkParameterIsNotNull(settingInfo, "");
        Object member = settingInfo.getMember("name");
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        String name = (String) member;
        Object member2 = settingInfo.getMember("default");
        if (member2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
        }
        float f = ((Number) member2).floatValue();
        Object member3 = settingInfo.getMember("min");
        if (member3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
        }
        float min = ((Number) member3).floatValue();
        Object member4 = settingInfo.getMember("max");
        if (member4 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
        }
        float max = ((Number) member4).floatValue();
        return new FloatValue(name, f, min, max);
    }

    @JvmStatic
    @NotNull
    public static final TextValue text(@NotNull JSObject settingInfo) {
        Intrinsics.checkParameterIsNotNull(settingInfo, "");
        Object member = settingInfo.getMember("name");
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        String name = (String) member;
        Object member2 = settingInfo.getMember("default");
        if (member2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        String text = (String) member2;
        return new TextValue(name, text);
    }

    @JvmStatic
    @NotNull
    public static final ClickGuiIntegerValue block(@NotNull JSObject settingInfo) {
        Intrinsics.checkParameterIsNotNull(settingInfo, "");
        Object member = settingInfo.getMember("name");
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        String name = (String) member;
        Object member2 = settingInfo.getMember("default");
        if (member2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
        }
        int intValue = ((Number) member2).intValue();
        return new ClickGuiIntegerValue(name, intValue);
    }

    @JvmStatic
    @NotNull
    public static final ListValue list(@NotNull JSObject settingInfo) {
        Intrinsics.checkParameterIsNotNull(settingInfo, "");
        Object member = settingInfo.getMember("name");
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        String name = (String) member;
        Object value = ScriptUtils.convert((Object) settingInfo.getMember("values"), String[].class);
        if (value == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        }
        String[] values = (String[]) value;
        Object member2 = settingInfo.getMember("default");
        if (member2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        String text = (String) member2;
        return new ListValue(name, values, text);
    }

    private Setting() {}

    static {
        Setting setting;
        INSTANCE = setting = new Setting();
    }
}
