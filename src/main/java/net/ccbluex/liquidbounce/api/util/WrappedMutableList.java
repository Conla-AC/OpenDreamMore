package net.ccbluex.liquidbounce.api.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import net.ccbluex.liquidbounce.api.util.WrappedMutableList.WrappedMutableCollectionIterator;
import org.jetbrains.annotations.NotNull;

public final class WrappedMutableList<O, T, C extends List<O>>
        extends WrappedMutableCollection<O, T, C> implements List<T>, KMutableList {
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
        return ((List<?>) this.getWrapped()).lastIndexOf(this.getUnwrapper().invoke((T) element));
    }

    @Override
    public void add(int index, T element) {
        ((List) this.getWrapped()).add(index, this.getUnwrapper().invoke(element));
    }

    @Override
    public boolean addAll(int index, @NotNull Collection<? extends T> elements) {
        Intrinsics.checkParameterIsNotNull(elements, "");
        List wrapped = this.getWrapped();
        Iterable<? extends T> $this$map$iv = elements;
        Function1<T, O> transform$iv = this.getUnwrapper();

        ArrayList<O> destination$iv$iv = new ArrayList<O>(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

        for (T item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(transform$iv.invoke(item$iv$iv));
        }

        return wrapped.addAll(index, (List) destination$iv$iv);
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator() {
        return new WrappedMutableCollectionIterator(((List) this.getWrapped()).listIterator(), this.getWrapper(), this.getUnwrapper());
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator(int index) {
        return new WrappedMutableCollectionIterator(((List) this.getWrapped()).listIterator(index), this.getWrapper(), this.getUnwrapper());
    }

    public T removeAt(int index) {
        return this.getWrapper().invoke((O) ((List<?>) this.getWrapped()).remove(index));
    }

    @Override
    public final T remove(int index) {
        return this.removeAt(index);
    }

    @Override
    public T set(int index, T element) {
        O previous = this.getWrapped().set(index, this.getUnwrapper().invoke(element));
        return this.getWrapper().invoke(previous);
    }

    @Override
    @NotNull
    public List<T> subList(int fromIndex, int toIndex) {
        return new WrappedMutableList(((List) this.getWrapped()).subList(fromIndex, toIndex), this.getUnwrapper(), this.getWrapper());
    }

    private static <X> X checkedWrappedArgs(X wrapped, Object unwrapper, Object wrapper) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        Intrinsics.checkParameterIsNotNull(unwrapper, "");
        Intrinsics.checkParameterIsNotNull(wrapper, "");
        return wrapped;
    }

    public WrappedMutableList(
            @NotNull C wrapped,
            @NotNull Function1<? super T, ? extends O> unwrapper,
            @NotNull Function1<? super O, ? extends T> wrapper) {
        super((C) checkedWrappedArgs(wrapped, unwrapper, wrapper), unwrapper, wrapper);
    }

    public static final class WrappedMutableCollectionIterator<O, T>
            implements ListIterator<T>, KMutableListIterator {
        @NotNull private final ListIterator<O> wrapped;
        @NotNull private final Function1<O, T> wrapper;
        @NotNull private final Function1<T, O> unwrapper;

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

        @Override
        public void add(T element) {
            this.wrapped.add(this.unwrapper.invoke(element));
        }

        @Override
        public void remove() {
            this.wrapped.remove();
        }

        @Override
        public void set(T element) {
            this.wrapped.set(this.unwrapper.invoke(element));
        }

        @NotNull
        public final ListIterator<O> getWrapped() {
            return this.wrapped;
        }

        @NotNull
        public final Function1<O, T> getWrapper() {
            return this.wrapper;
        }

        @NotNull
        public final Function1<T, O> getUnwrapper() {
            return this.unwrapper;
        }

        public WrappedMutableCollectionIterator(
                @NotNull ListIterator<O> wrapped,
                @NotNull Function1<? super O, ? extends T> wrapper,
                @NotNull Function1<? super T, ? extends O> unwrapper) {
            Intrinsics.checkParameterIsNotNull(wrapped, "");
            Intrinsics.checkParameterIsNotNull(wrapper, "");
            Intrinsics.checkParameterIsNotNull(unwrapper, "");
            this.wrapped = wrapped;
            this.wrapper = (Function1<O, T>) wrapper;
            this.unwrapper = (Function1<T, O>) unwrapper;
        }
    }
}
