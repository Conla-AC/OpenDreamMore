package net.ccbluex.liquidbounce.event;

public class CancellableEvent extends Event {
    private boolean isCancelled;

    public final boolean isCancelled() {
        return this.isCancelled;
    }

    public final void be() {
        this.isCancelled = true;
    }
}
