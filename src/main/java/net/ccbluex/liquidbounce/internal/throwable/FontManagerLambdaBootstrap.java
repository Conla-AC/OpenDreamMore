package net.ccbluex.liquidbounce.internal.throwable;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaConversionException;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.ccbluex.liquidbounce.utils.Throwables;

public class FontManagerLambdaBootstrap extends Throwable {
    public static Throwable e(Throwable throwable) {
        if (ExceptionCaptureSlots.n == null) {
            Throwable throwable2;
            ExceptionCaptureSlots.n = throwable2 = throwable;
        }
        return throwable;
    }

    public static CallSite Jn(
            MethodHandles.Lookup lookup,
            String text,
            MethodType methodType,
            MethodType methodType2,
            MethodHandle methodHandle,
            MethodType methodType3) {
        try {
            return LambdaMetafactory.metafactory(lookup, text, methodType, methodType2, methodHandle, methodType3);
        } catch (LambdaConversionException exception) {
            throw Throwables.rethrow(exception);
        }
    }
}
