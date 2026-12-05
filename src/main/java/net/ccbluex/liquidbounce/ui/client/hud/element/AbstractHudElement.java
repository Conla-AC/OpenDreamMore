package net.ccbluex.liquidbounce.ui.client.hud.element;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.internal.synthetic.EnumSwitchMappingsForHudAnchor;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractHudElement extends MinecraftInstance {
    @NotNull private final HudElementInfo the;
    private float be;
    @Nullable private Border and;
    private boolean of;
    private float a;
    private float in;
    private double to;
    private double have;
    @NotNull private HudAnchor it;

    @NotNull
    public final HudElementInfo the() {
        return this.the;
    }

    public final float be() {
        if (this.the.of()) {
            return 1.0f;
        }

        return this.be;
    }

    public final void the(float f) {
        if (this.the.of()) {
            return;
        }

        this.be = f;
    }

    @NotNull
    public final String and() {
        return this.the.the();
    }

    public final double of() {
        HudHorizontalAnchor everything$be = this.it.the();
        switch (EnumSwitchMappingsForHudAnchor.the[((Enum) everything$be).ordinal()]) {
            case 1:
                {
                    return this.to;
                }
            case 2:
                {
                    IMinecraft iMinecraft = MinecraftInstance.mc;
                    Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "");

                    return (double)(MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledWidth() / 2) - this.to;
                }
            case 3:
                {
                    IMinecraft iMinecraft = MinecraftInstance.mc;
                    Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "");

                    return (double) MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledWidth() - this.to;
                }
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void the(double d) {
        HudHorizontalAnchor everything$be = this.it.the();
        switch (EnumSwitchMappingsForHudAnchor.be[((Enum) everything$be).ordinal()]) {
            case 2:
            case 3:
                {
                    this.to = this.to - d;
                    return;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
            case 1:
        }

        this.to = this.to + d;
    }

    public final double a() {
        double d;

        HudVerticalAnchor everything$and = this.it.be();
        switch (EnumSwitchMappingsForHudAnchor.and[((Enum) everything$and).ordinal()]) {
            case 3:
                {
                    IMinecraft iMinecraft = MinecraftInstance.mc;
                    Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "");

                    d = (double) MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledHeight() - this.have;
                    return d;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
            case 1:
                {
                    d = this.have;
                    return d;
                }
            case 2:
        }
        IMinecraft iMinecraft = MinecraftInstance.mc;
        Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "");

        d = (double)(MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledHeight() / 2) - this.have;
        return d;
    }

    public final void be(double d) {
        HudVerticalAnchor everything$and = this.it.be();
        switch (EnumSwitchMappingsForHudAnchor.of[((Enum) everything$and).ordinal()]) {
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
            case 1:
                {
                    this.have = this.have + d;
                    return;
                }
            case 2:
            case 3:
        }

        this.have = this.have - d;
    }

    @Nullable
    public final Border in() {
        return this.and;
    }

    public final void the(@Nullable Border border) {
        this.and = border;
    }

    public final boolean to() {
        return this.of;
    }

    public final void the(boolean flag) {
        this.of = flag;
    }

    public final float have() {
        return this.a;
    }

    public final void be(float f) {
        this.a = f;
    }

    public final float it() {
        return this.in;
    }

    public final void and(float f) {
        this.in = f;
    }

    @NotNull
    public List<Value<?>> I() {
        Field[] fieldArray = this.getClass().getDeclaredFields();
        Intrinsics.checkExpressionValueIsNotNull(fieldArray, "");

        Object value = fieldArray;
        Collection collection = new ArrayList(fieldArray.length);

        Field[] fieldArray2 = (Field[]) value;
        int length = fieldArray2.length;
        for (int i = 0; i < length; ++i) {
            Field field2;
            Field field3 = field2 = fieldArray2[i];
            Collection collection2 = collection;

            Intrinsics.checkExpressionValueIsNotNull(field3, "");
            field3.setAccessible(true);
            Object value2;
            try {
                value2 = field3.get(this);
            } catch (IllegalAccessException exception) {
                value2 = AbstractHudElement.<Object, RuntimeException>sourceRethrowForFieldRead(exception);
            }
            collection2.add(value2);
        }
        Iterable iterable = (List) collection;

        value = iterable;
        collection = new ArrayList();

        Iterator<?> iterator3 = ((Iterable<?>) value).iterator();
        while (iterator3.hasNext()) {
            Object e = iterator3.next();

            if (!(e instanceof Value)) {
                continue;
            }
            collection.add(e);
        }
        return (List<Value<?>>) (List<?>) collection;
    }

    @SuppressWarnings("unchecked")
    private static <R, E extends Throwable> R sourceRethrowForFieldRead(Throwable throwable)
            throws E {
        throw (E) throwable;
    }

    public boolean that() {
        return true;
    }

    public void recoveredMethod_ca378a2b6897() {}

    @Nullable
    public abstract Border you();

    public void he() {}

    public void with() {}

    public boolean the(double d, double doubleValue) {
        Border border;

        Border border2 = this.and;
        if (border2 == null) return false;

        float f = (border = border2).be();

        float floatValue = border.of();

        float floatValue2 = Math.min(f, floatValue);

        floatValue = border.and();

        float floatValue3 = border.a();

        f = Math.min(floatValue, floatValue3);

        floatValue3 = border.be();

        float floatValue4 = border.of();

        floatValue = Math.max(floatValue3, floatValue4);

        floatValue4 = border.and();

        floatValue3 = Math.max(floatValue4, border.a());
        if (!((double) floatValue2 <= d)) return false;
        if (!((double) f <= doubleValue)) return false;
        if (!((double) floatValue >= d)) return false;
        return (double) floatValue3 >= doubleValue;
    }

    public void the(double d, double doubleValue, int intValue) {}

    public void the(char c, int intValue) {}

    public final double on() {
        return this.to;
    }

    public final void and(double d) {
        this.to = d;
    }

    public final double recoveredMethod_65ea33ed25a7() {
        return this.have;
    }

    public final void of(double d) {
        this.have = d;
    }

    @NotNull
    public final HudAnchor say() {
        return this.it;
    }

    public final void the(@NotNull HudAnchor everything2) {
        Intrinsics.checkParameterIsNotNull(everything2, "");

        this.it = everything2;
    }

    public AbstractHudElement(
            double d, double doubleValue, float f, @NotNull HudAnchor everything2) {
        Intrinsics.checkParameterIsNotNull(everything2, "");
        this.to = d;
        this.have = doubleValue;
        this.it = everything2;
        HudElementInfo policy2 = this.getClass().getAnnotation(HudElementInfo.class);
        if (policy2 == null) {
            throw new IllegalArgumentException("Passed element with missing element info");
        }
        this.the = policy2;
        this.be = 1.0f;

        this.the(f);
    }

    public AbstractHudElement(
            double d,
            double doubleValue,
            float f,
            HudAnchor everything2,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this((intValue & 1) != 0 ? 2.0D : d, (intValue & 2) != 0 ? 2.0D : doubleValue, (intValue & 4) != 0 ? 1.0f : f, (intValue & 8) != 0 ? HudAnchor.the.the() : everything2);
    }

    public AbstractHudElement() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }
}
