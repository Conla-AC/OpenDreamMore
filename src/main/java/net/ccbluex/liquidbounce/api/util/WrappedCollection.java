package net.ccbluex.liquidbounce.api.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

public class WrappedCollection<O, T, C extends Collection<? extends O>>
        implements Collection<T>, KMappedMarker {
    @NotNull private final C wrapped;
    @NotNull private final Function1<T, O> unwrapper;
    @NotNull private final Function1<O, T> wrapper;

    public int getSize() {
        return this.wrapped.size();
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public boolean contains(Object element) {
        return this.wrapped.contains(this.unwrapper.invoke((T) element));
    }

    @Override
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkParameterIsNotNull(elements, "");
        Iterable<?> $this$forEach$iv = elements;

        Iterator<?> iterator2 = $this$forEach$iv.iterator();
        while (iterator2.hasNext()) {
            Object element$iv;
            Object it2 = element$iv = iterator2.next();

            if (!this.wrapped.contains(this.unwrapper.invoke((T) it2))) continue;
            return true;
        }
        return false;
    }

    @Override
    public boolean isEmpty() {
        return this.wrapped.isEmpty();
    }

    @Override
    @NotNull
    public Iterator<T> iterator() {
        return new WrappedCollectionIterator(this.wrapped.iterator(), this.wrapper);
    }

    @NotNull
    public final C getWrapped() {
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

    public WrappedCollection(
            @NotNull C wrapped,
            @NotNull Function1<? super T, ? extends O> unwrapper,
            @NotNull Function1<? super O, ? extends T> wrapper) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        Intrinsics.checkParameterIsNotNull(unwrapper, "");
        Intrinsics.checkParameterIsNotNull(wrapper, "");
        this.wrapped = wrapped;
        this.unwrapper = (Function1<T, O>) unwrapper;
        this.wrapper = (Function1<O, T>) wrapper;
    }

    @Override
    public boolean add(T t) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean remove(Object value) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeIf(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override
    public <T> T[] toArray(T[] TArray) {
        return (T[]) CollectionToArray.toArray(this, TArray);
    }

    public static final class WrappedCollectionIterator<O, T>
            implements Iterator<T>, KMappedMarker {
        @NotNull private final Iterator<O> wrapped;
        @NotNull private final Function1<O, T> unwrapper;

        @Override
        public boolean hasNext() {
            return this.wrapped.hasNext();
        }

        @Override
        public T next() {
            return this.unwrapper.invoke(this.wrapped.next());
        }

        @NotNull
        public final Iterator<O> getWrapped() {
            return this.wrapped;
        }

        @NotNull
        public final Function1<O, T> getUnwrapper() {
            return this.unwrapper;
        }

        public WrappedCollectionIterator(
                @NotNull Iterator<? extends O> wrapped,
                @NotNull Function1<? super O, ? extends T> unwrapper) {
            Intrinsics.checkParameterIsNotNull(wrapped, "");
            Intrinsics.checkParameterIsNotNull(unwrapper, "");
            this.wrapped = (Iterator<O>) (Iterator<?>) wrapped;
            this.unwrapper = (Function1<O, T>) unwrapper;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
