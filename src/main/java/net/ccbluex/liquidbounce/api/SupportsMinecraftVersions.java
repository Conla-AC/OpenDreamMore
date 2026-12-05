package net.ccbluex.liquidbounce.api;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(value = RetentionPolicy.RUNTIME)
public @interface SupportsMinecraftVersions {
    public MinecraftVersion[] value();
}
