package net.ccbluex.liquidbounce.ui.client.hud.element;

import java.lang.annotation.RetentionPolicy;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;

@Retention(value = AnnotationRetention.RUNTIME)
@java.lang.annotation.Retention(value = RetentionPolicy.RUNTIME)
public @interface HudElementInfo {
    public String the();

    public boolean be() default false;

    public boolean and() default false;

    public boolean of() default false;

    public int a() default 0;
}
