package net.ccbluex.liquidbounce.api.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

public class WrappedList<O, T, C extends List<? extends O>> extends WrappedCollection<O, T, C>
        implements List<T>, KMappedMarker {
    @Override
    public T get(int index) {
        return this.getWrapper().invoke((O) ((List<?>) this.getWrapped()).get(index));
    }

    @Override
    public int indexOf(Object element) {
        return ((List<?>) this.getWrapped()).indexOf(this.getUnwrapper().invoke((T) element));
    }

    @Override
    public int lastIndexOf(Object element) {
        return ((List<?>) this.getWrapped()).indexOf(this.getUnwrapper().invoke((T) element));
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator() {
        return new WrappedCollectionIterator(((List) this.getWrapped()).listIterator(), this.getWrapper());
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator(int index) {
        return new WrappedCollectionIterator(((List) this.getWrapped()).listIterator(index), this.getWrapper());
    }

    @Override
    @NotNull
    public List<T> subList(int fromIndex, int toIndex) {
        return new WrappedList(((List) this.getWrapped()).subList(fromIndex, toIndex), this.getUnwrapper(), this.getWrapper());
    }

    private static <X> X checkedWrappedArgs(X wrapped, Object unwrapper, Object wrapper) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        Intrinsics.checkParameterIsNotNull(unwrapper, "");
        Intrinsics.checkParameterIsNotNull(wrapper, "");
        return wrapped;
    }

    public WrappedList(
            @NotNull C wrapped,
            @NotNull Function1<? super T, ? extends O> unwrapper,
            @NotNull Function1<? super O, ? extends T> wrapper) {
        super((C) checkedWrappedArgs(wrapped, unwrapper, wrapper), unwrapper, wrapper);
    }

    @Override
    public void add(int intValue, T t) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(int intValue, Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public T remove(int intValue) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void replaceAll(UnaryOperator<T> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public T set(int intValue, T t) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void sort(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static final class WrappedCollectionIterator<O, T>
            implements ListIterator<T>, KMappedMarker {
        @NotNull private final ListIterator<O> wrapped;
        @NotNull private final Function1<O, T> wrapper;

        @Override
        public boolean hasNext() {
            return this.wrapped.hasNext();
        }

        @Override
        public boolean hasPrevious() {
            return this.wrapped.hasPrevious();
        }

        @Override
        public T next() {
            return this.wrapper.invoke(this.wrapped.next());
        }

        @Override
        public int nextIndex() {
            return this.wrapped.nextIndex();
        }

        @Override
        public T previous() {
            return this.wrapper.invoke(this.wrapped.previous());
        }

        @Override
        public int previousIndex() {
            return this.wrapped.previousIndex();
        }

        @NotNull
        public final ListIterator<O> getWrapped() {
            return this.wrapped;
        }

        @NotNull
        public final Function1<O, T> getWrapper() {
            return this.wrapper;
        }

        public WrappedCollectionIterator(
                @NotNull ListIterator<? extends O> wrapped,
                @NotNull Function1<? super O, ? extends T> wrapper) {
            Intrinsics.checkParameterIsNotNull(wrapped, "");
            Intrinsics.checkParameterIsNotNull(wrapper, "");
            this.wrapped = (ListIterator<O>) (ListIterator<?>) wrapped;
            this.wrapper = (Function1<O, T>) wrapper;
        }

        @Override
        public void add(T t) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override
        public void set(T t) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
