package net.ccbluex.liquidbounce.features.module;

import java.lang.annotation.RetentionPolicy;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import net.ccbluex.liquidbounce.api.MinecraftVersion;

@Retention(value = AnnotationRetention.RUNTIME)
@java.lang.annotation.Retention(value = RetentionPolicy.RUNTIME)
public @interface ModuleInfo {
    public String name();

    public String description();

    public ModuleCategory category();

    public Module$AutoDisableMode autoDisableMode() default Module$AutoDisableMode.NONE;

    public int keyBind() default 0;

    public boolean canEnable() default true;

    public boolean array() default true;

    public MinecraftVersion[] supportedVersions() default {
        MinecraftVersion.MC_1_8, MinecraftVersion.MC_1_12
    };
}
