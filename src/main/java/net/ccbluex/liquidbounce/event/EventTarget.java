package net.ccbluex.liquidbounce.event;

import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(
        allowedTargets = {
            AnnotationTarget.FUNCTION,
            AnnotationTarget.PROPERTY_GETTER,
            AnnotationTarget.PROPERTY_SETTER
        })
@Retention(value = AnnotationRetention.RUNTIME)
@java.lang.annotation.Retention(value = RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {ElementType.METHOD})
public @interface EventTarget {
    public boolean ignoreCondition() default false;
}
