package net.ccbluex.liquidbounce.utils.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value = RetentionPolicy.CLASS)
@Target(value = {ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
public @interface EnableDisableMarker {
    public static final String be = "disable".toString();
    public static final String the = "enable".toString();

    public String the();
}
