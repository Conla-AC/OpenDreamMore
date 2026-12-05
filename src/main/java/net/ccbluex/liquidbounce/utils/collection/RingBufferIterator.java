package net.ccbluex.liquidbounce.utils.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.markers.KMappedMarker;
import net.ccbluex.liquidbounce.utils.RingBuffer;

public final class RingBufferIterator implements Iterator, KMappedMarker {
    private final AtomicInteger be;
    final RingBuffer the;

    @Override
    public boolean hasNext() {
        AtomicInteger atomicInteger = this.be;

        RingBuffer ringBuffer = this.the;
        return atomicInteger.get() < ringBuffer.the();
    }

    public Object next() {
        int andIncrement = this.be.getAndIncrement();

        Object value = this.the.get(andIncrement);
        if (value == null) throw new NoSuchElementException();
        return value;
    }

    public RingBufferIterator(RingBuffer ringBuffer) {
        this.the = ringBuffer;
        this.be = new AtomicInteger(0);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
