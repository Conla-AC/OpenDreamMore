package net.ccbluex.liquidbounce.utils.collection;

import java.util.Collection;
import java.util.LinkedList;

public final class BoundedLinkedList extends LinkedList {
    private final int the;

    public BoundedLinkedList(int intValue) {
        this.the = intValue;
    }

    public BoundedLinkedList(Collection collection, int intValue) {
        super(collection);
        this.the = intValue;
    }

    @Override
    public boolean add(Object value) {
        if (this.size() >= this.the) {
            this.removeFirst();
        }
        return super.add(value);
    }

    public boolean the() {
        return this.size() >= this.the;
    }
}
