package net.ccbluex.liquidbounce.utils;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import net.ccbluex.liquidbounce.utils.collection.RingBufferIterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RingBuffer<T> implements Iterable<T>, KMappedMarker {
    private final Object[] array;
    private int be;
    private int and;
    private final int of;

    public final int the() {
        return ((RingBuffer) this).be;
    }

    private final int and() {
        if (((RingBuffer) this).be != ((RingBuffer) this).of) return 0;

        return (((RingBuffer) this).and + 1) % ((RingBuffer) this).be;
    }

    public final void add(T value) {
        int intValue = (((RingBuffer) this).and + 1) % ((RingBuffer) this).of;

        ((RingBuffer) this).and = intValue;

        ((RingBuffer) this).array[((RingBuffer) this).and] = value;

        if (((RingBuffer) this).be < ((RingBuffer) this).of) {
            int intValue2 = ((RingBuffer) this).be + 1;
            RingBuffer ringBuffer9 = (RingBuffer) this;
            ringBuffer9.be = intValue2;
        }
    }

    @Nullable
    public final T get(int index) {
        Object value;

        if (!(((RingBuffer) this).be == 0 || index >= ((RingBuffer) this).be || index < 0)) {
            if (((RingBuffer) this).be == ((RingBuffer) this).of) {
                value = ((RingBuffer) this).array[(this.and() + index) % ((RingBuffer) this).of];

            } else {
                value = ((RingBuffer) this).array[index];
            }
        } else {
            value = null;
        }

        Object value2 = value;
        if (!(value instanceof Object)) return null;
        return (T) value2;
    }

    @NotNull
    public Iterator iterator() {
        return new RingBufferIterator(this);
    }

    public final int be() {
        return ((RingBuffer) this).of;
    }

    public RingBuffer(int intValue) {
        Object[] objectArray;
        this.of = intValue;

        int intValue2 = ((RingBuffer) this).of;

        Object[] objectArray2 = new Object[intValue2];
        int intValue3 = 0;
        while (intValue3 < intValue2) {

            int index = intValue3++;
            objectArray = objectArray2;

            Object value = null;
            objectArray[index] = value;
        }
        objectArray = objectArray2;
        this.array = objectArray;
    }

    public static final int the(RingBuffer ringBuffer) {
        return ringBuffer.be;
    }

    public static final void the(RingBuffer ringBuffer, int intValue) {
        ringBuffer.be = intValue;
    }
}
