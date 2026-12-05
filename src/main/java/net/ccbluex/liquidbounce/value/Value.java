package net.ccbluex.liquidbounce.value;

import com.google.gson.JsonElement;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.function.AlwaysEnabledPredicate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class Value<T> {
    private Function0<Boolean> displayableFunc;
    private boolean textHovered;
    @NotNull private final String name;
    private T value;

    public final boolean getTextHovered() {
        return ((Value) this).textHovered;
    }

    public final void setTextHovered(boolean flag) {
        ((Value) this).textHovered = flag;
    }

    @NotNull
    public final Value displayable(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkParameterIsNotNull(function0, "");
        Function0 function02 = function0;

        ((Value) this).displayableFunc = function02;
        return this;
    }

    public final boolean to() {
        Value<?> value2 = this;

        return value2.displayableFunc.invoke();
    }

    public final void set(T value) {
        if (Intrinsics.areEqual(value, ((Value) this).value)) return;

        Object value2 = ((Value) this).get();
        try {
            Object value3 = value;

            ((Value) this).onChange(value2, value3);
            Object value4 = value;

            ((Value) this).changeValue(value4);
            Object value5 = value;

            ((Value) this).onChanged(value2, value5);
            LiquidBounce he2 = LiquidBounce.INSTANCE;

            FileConfigBase million2 = LiquidBounce.INSTANCE.to().in;

            he2.to().be(million2);
            return;
        } catch (Exception exception) {
            Exception exception2 = exception;

            StringBuilder textBuilder = new StringBuilder();

            String name = ((Value) this).name;

            StringBuilder textBuilder2 = textBuilder.append("[ValueSystem (").append(name);
            Class<?> type = exception2.getClass();
            String name2 = type.getName();

            StringBuilder textBuilder3 = textBuilder2.append(")]: ").append(name2);

            String message = ((Throwable) exception2).getMessage();

            StringBuilder textBuilder4 = textBuilder3.append(" (").append(message).append(") [").append(value2);
            Object value6 = value;

            StringBuilder textBuilder5 = textBuilder4.append(" >> ").append(value6);
            ClientUtils.getLogger().error(((Object) textBuilder5.append(']')).toString());
            return;
        }
    }

    public final T get() {
        return this.value;
    }

    public void changeValue(Object value) {
        ((Value) this).value = (T) value;
    }

    @Nullable
    public abstract JsonElement toJson();

    public abstract void fromJson(@NotNull JsonElement jsonElement);

    protected void onChange(Object value, Object value2) {}

    protected void onChanged(Object value, Object value2) {}

    @NotNull
    public final String getName() {
        return ((Value) this).name;
    }

    public final T getValue() {
        return this.value;
    }

    public final void setValue(Object value) {
        ((Value) this).value = (T) value;
    }

    public Value(@NotNull String text, T value) {
        Intrinsics.checkParameterIsNotNull(text, "");
        this.name = text;
        this.value = value;
        this.displayableFunc = AlwaysEnabledPredicate.the;
    }
}
