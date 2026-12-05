package net.ccbluex.liquidbounce.utils.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value = RetentionPolicy.CLASS)
@Target(value = {ElementType.TYPE})
public @interface PerformanceHint {
    public static final String be = "strong".toString();
    public static final String the = "fast".toString();

    public String the();
}
