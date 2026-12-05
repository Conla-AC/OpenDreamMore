package net.ccbluex.liquidbounce.utils.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value = RetentionPolicy.CLASS)
@Target(value = {ElementType.TYPE})
public @interface ClassProtectionOptions {
    public static final String of = "maximum-with-warnings".toString();
    public static final String and = "maximum".toString();
    public static final String be = "disable".toString();
    public static final String the = "enable".toString();

    public String the();
}
