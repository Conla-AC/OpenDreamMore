package net.ccbluex.liquidbounce.api.util;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class WrappedArray<O, T> implements IWrappedArray<T> {
    @NotNull private final O[] wrapped;
    @NotNull private final Function1<T, O> unwrapper;
    @NotNull private final Function1<O, T> wrapper;

    @Override
    public T get(int index) {
        return this.wrapper.invoke(this.wrapped[index]);
    }

    @Override
    public void set(int index, T value2) {
        this.wrapped[index] = this.unwrapper.invoke(value2);
    }

    @Override
    @NotNull
    public Iterator<T> iterator() {
        return new WrappedCollection.WrappedCollectionIterator<O, T>(ArrayIteratorKt.iterator(this.wrapped), this.wrapper);
    }

    @NotNull
    public final O[] getWrapped() {
        return this.wrapped;
    }

    @NotNull
    public final Function1<T, O> getUnwrapper() {
        return this.unwrapper;
    }

    @NotNull
    public final Function1<O, T> getWrapper() {
        return this.wrapper;
    }

    public WrappedArray(
            @NotNull O[] wrapped,
            @NotNull Function1<? super T, ? extends O> unwrapper,
            @NotNull Function1<? super O, ? extends T> wrapper) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        Intrinsics.checkParameterIsNotNull(unwrapper, "");
        Intrinsics.checkParameterIsNotNull(wrapper, "");
        this.wrapped = wrapped;
        this.unwrapper = (Function1<T, O>) unwrapper;
        this.wrapper = (Function1<O, T>) wrapper;
    }
}
