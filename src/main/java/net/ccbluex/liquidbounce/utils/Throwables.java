package net.ccbluex.liquidbounce.utils;

/** 保留 Kotlin/JVM 不受 Java 检查异常声明限制的抛出行为。 */
public final class Throwables {
    private Throwables() {}

    @SuppressWarnings("unchecked")
    public static <Failure extends Throwable> RuntimeException rethrow(Throwable failure)
            throws Failure {
        throw (Failure) failure;
    }
}
