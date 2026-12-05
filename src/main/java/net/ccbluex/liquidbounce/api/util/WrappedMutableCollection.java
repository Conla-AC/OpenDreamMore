package net.ccbluex.liquidbounce.api.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

public class WrappedMutableCollection<O, T, C extends Collection<O>>
        extends WrappedCollection<O, T, C> implements Collection<T>, KMutableCollection {
    @Override
    public boolean add(T element) {
        return this.getWrapped().add(this.getUnwrapper().invoke(element));
    }

    @Override
    public boolean addAll(@NotNull Collection<? extends T> elements) {
        Intrinsics.checkParameterIsNotNull(elements, "");
        Collection wrapped = this.getWrapped();
        Iterable<? extends T> $this$map$iv = elements;
        Function1<T, O> transform$iv = this.getUnwrapper();

        ArrayList<O> destination$iv$iv = new ArrayList<O>(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

        for (T item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(transform$iv.invoke(item$iv$iv));
        }

        return wrapped.addAll((List) destination$iv$iv);
    }

    @Override
    public void clear() {
        this.getWrapped().clear();
    }

    @Override
    @NotNull
    public Iterator<T> iterator() {
        return new WrappedCollectionIterator(this.getWrapped().iterator(), this.getWrapper());
    }

    @Override
    public boolean remove(Object element) {
        return this.getWrapped().remove(this.getUnwrapper().invoke((T) element));
    }

    @Override
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkParameterIsNotNull(elements, "");
        Collection wrapped = this.getWrapped();
        Iterable<?> $this$map$iv = elements;
        Function1<T, O> transform$iv = this.getUnwrapper();

        ArrayList<O> destination$iv$iv = new ArrayList<O>(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(transform$iv.invoke((T) item$iv$iv));
        }

        return wrapped.addAll((List) destination$iv$iv);
    }

    @Override
    public boolean retainAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkParameterIsNotNull(elements, "");
        Collection wrapped = this.getWrapped();
        Iterable<?> $this$map$iv = elements;
        Function1<T, O> transform$iv = this.getUnwrapper();

        ArrayList<O> destination$iv$iv = new ArrayList<O>(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(transform$iv.invoke((T) item$iv$iv));
        }

        return wrapped.addAll((List) destination$iv$iv);
    }

    private static <X> X checkedWrappedArgs(X wrapped, Object unwrapper, Object wrapper) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        Intrinsics.checkParameterIsNotNull(unwrapper, "");
        Intrinsics.checkParameterIsNotNull(wrapper, "");
        return wrapped;
    }

    public WrappedMutableCollection(
            @NotNull C wrapped,
            @NotNull Function1<? super T, ? extends O> unwrapper,
            @NotNull Function1<? super O, ? extends T> wrapper) {
        super(checkedWrappedArgs(wrapped, unwrapper, wrapper), unwrapper, wrapper);
    }

    public static final class WrappedCollectionIterator<O, T>
            implements Iterator<T>, KMutableIterator {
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

        @Override
        public void remove() {
            this.wrapped.remove();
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
    }
}
