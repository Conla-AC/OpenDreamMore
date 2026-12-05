package net.ccbluex.liquidbounce.injection.backend;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import kotlin.jvm.functions.Function0;

final class NetworkManagerImpl$sendPacket$1<F extends Future<?>>
        implements GenericFutureListener<Future<? super Void>> {
    final Function0 $listener;

    public void operationComplete(Future<? super Void> future) {
        this.$listener.invoke();
    }

    NetworkManagerImpl$sendPacket$1(Function0 listener) {
        this.$listener = listener;
    }
}
