package net.ccbluex.liquidbounce.utils.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value = RetentionPolicy.CLASS)
@Target(value = {ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
public @interface ProtectionLevelOptions {
    public static final String and = "maximum".toString();
    public static final String be = "normal".toString();
    public static final String the = "disable".toString();

    public String the();
}
