package net.ccbluex.liquidbounce.features.module;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.injection.backend.Backend;
import net.ccbluex.liquidbounce.ui.client.hud.element.NotificationStatus;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Module extends MinecraftInstance implements Listenable {
    private boolean isSupported;
    private boolean expanded;
    private float keyBindY;
    @JvmField public float alpha;
    @NotNull private String name;
    @NotNull private String spacedName;
    @NotNull private String description;
    @NotNull private Module$AutoDisableMode autoDisableMode;
    @NotNull private ModuleCategory category;
    private int keyBind;
    private boolean array;
    private final boolean canEnable;
    private float slideStep;
    private boolean state;
    private final float hue;
    private float slide;
    private float higt;

    public final boolean isSupported() {
        return this.isSupported;
    }

    public final void setSupported(boolean flag) {
        this.isSupported = flag;
    }

    public final boolean getExpanded() {
        return this.expanded;
    }

    public final void setExpanded(boolean flag) {
        this.expanded = flag;
    }

    public final float getKeyBindY() {
        return this.keyBindY;
    }

    public final void setKeyBindY(float f) {
        this.keyBindY = f;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        this.name = text;
    }

    @NotNull
    public final String getSpacedName() {
        return this.spacedName;
    }

    public final void setSpacedName(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        this.spacedName = text;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        this.description = text;
    }

    @NotNull
    public final Module$AutoDisableMode getAutoDisableMode() {
        return this.autoDisableMode;
    }

    public final void setAutoDisableMode(@NotNull Module$AutoDisableMode module$AutoDisableMode) {
        Intrinsics.checkParameterIsNotNull((Object) module$AutoDisableMode, "");

        this.autoDisableMode = module$AutoDisableMode;
    }

    @NotNull
    public final ModuleCategory getCategory() {
        return this.category;
    }

    public final void setCategory(@NotNull ModuleCategory moduleCategory) {
        Intrinsics.checkParameterIsNotNull((Object) moduleCategory, "");

        this.category = moduleCategory;
    }

    public final int getKeyBind() {
        return this.keyBind;
    }

    public final void setKeyBind(int intValue) {
        this.keyBind = intValue;

        if (LiquidBounce.INSTANCE.the()) return;
        LiquidBounce he3 = LiquidBounce.INSTANCE;

        FileConfigBase million2 = LiquidBounce.INSTANCE.to().in;

        he3.to().be(million2);
    }

    public final boolean getArray() {
        return this.array;
    }

    public final void setArray(boolean flag) {
        int n2AsInt = flag ? 1 : 0;
        LiquidBounce he2;

        do {
            this.array = n2AsInt != 0;
        } while (n2AsInt < 0);

        if (!(he2 = LiquidBounce.INSTANCE).the() && n2AsInt >= 0) {
            do {
                LiquidBounce he3 = LiquidBounce.INSTANCE;

                FileConfigBase million2 = LiquidBounce.INSTANCE.to().in;

                he3.to().be(million2);
            } while (n2AsInt < 0);
        }
    }

    public final float getSlideStep() {
        return this.slideStep;
    }

    public final void setSlideStep(float f) {
        this.slideStep = f;
    }

    private final String addSpaces(String text) {
        StringBuilder textBuilder = new StringBuilder();
        boolean flag = false;
        int intValue = 0;
        int intValue2 = text.length();

        for (; (intValue < intValue2); intValue++) {
            char character = text.charAt(intValue);

            boolean flag2;
            if (!Character.isUpperCase(character)) {
                flag2 = false;
            } else {
                if (!flag) {
                    textBuilder.append(' ');
                }

                flag2 = true;
            }

            flag = flag2;
            textBuilder.append(character);
        }

        String text2 = textBuilder.toString();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        return text2;
    }

    public final boolean getState() {
        return this.state;
    }

    public final void setState(boolean flag) {
        if (this.state == flag) return;
        try {
            this.onToggle(flag);
            if (flag) {
                this.onEnable();
                this.state = this.canEnable;
            } else {
                this.state = false;
                this.onDisable();
            }
        } catch (Exception failure) {
            this.state = false;
            if (flag) {
                try {
                    this.onDisable();
                } catch (Exception cleanupFailure) {
                    failure.addSuppressed(cleanupFailure);
                }
            }
            ClientUtils.getLogger().error("Failed to " + (flag ? "enable " : "disable ") + this.name, failure);
            if (!LiquidBounce.INSTANCE.the()) {
                LiquidBounce.INSTANCE.getHud().the(new Notification(this.name, "Could not " + (flag ? "enable" : "disable") + "; see latest.log", NotificationStatus.ERROR, 0, 0, 24, null));
            }
            return;
        }
        if (!LiquidBounce.INSTANCE.the()) {
            if (flag) {
                LiquidBounce.INSTANCE.I().the().the();
                LiquidBounce.INSTANCE.getHud().the(new Notification(this.name, "Enabled", NotificationStatus.SUCCESS, 0, 0, 24, null));
            } else {
                LiquidBounce.INSTANCE.I().be().the();
                LiquidBounce.INSTANCE.getHud().the(new Notification(this.name, "Disabled", NotificationStatus.ERROR, 0, 0, 24, null));
            }
        }
        LiquidBounce.INSTANCE.to().be(LiquidBounce.INSTANCE.to().in);
    }

    public final float getHue() {
        return this.hue;
    }

    public final float getSlide() {
        return this.slide;
    }

    public final void setSlide(float f) {
        this.slide = f;
    }

    public final float getHigt() {
        return this.higt;
    }

    public final void setHigt(float f) {
        this.higt = f;
    }

    @Nullable
    public String getTag() {
        return null;
    }

    public final void toggle() {
        this.setState(!this.state);
    }

    public void onToggle(boolean flag) {}

    public void onEnable() {}

    public void onDisable() {}

    @Nullable
    public Value getValue(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        for (Value<?> value : this.getValues()) {
            if (StringsKt__StringsJVMKt.equals(value.getName(), text, true)) return value;
        }
        return null;
    }

    @NotNull
    public List<Value<?>> getValues() {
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
                value2 = Module.<Object, RuntimeException>sourceRethrowForFieldRead(exception);
            }
            collection2.add(value2);
        }
        Iterable iterable = (List) collection;

        value = iterable;
        collection = new ArrayList();

        Iterator<?> iterator3 = ((Iterable<?>) value).iterator();
        while (iterator3.hasNext()) {
            Object e = iterator3.next();
            if (!(e instanceof Value)) continue;
            collection.add(e);
        }
        return (List<Value<?>>) (List<?>) collection;
    }

    @SuppressWarnings("unchecked")
    private static <R, E extends Throwable> R sourceRethrowForFieldRead(Throwable throwable)
            throws E {
        throw (E) throwable;
    }

    @Override
    public boolean handleEvents() {
        return this.state;
    }

    public Module() {
        this.array = true;
        ModuleInfo moduleInfo = this.getClass().getAnnotation(ModuleInfo.class);
        if (moduleInfo == null) {
            Intrinsics.throwNpe();
        }

        this.name = moduleInfo.name();

        this.spacedName = this.addSpaces(this.name);
        this.autoDisableMode = moduleInfo.autoDisableMode();
        this.description = moduleInfo.description();
        this.category = moduleInfo.category();

        this.setKeyBind(moduleInfo.keyBind());

        this.setArray(moduleInfo.array());
        this.canEnable = moduleInfo.canEnable();
        Backend backend = Backend.INSTANCE;
        this.isSupported = ArraysKt___ArraysKt.contains(moduleInfo.supportedVersions(), backend.getREPRESENTED_BACKEND_VERSION());
        this.hue = (float) Math.random();
    }
}
