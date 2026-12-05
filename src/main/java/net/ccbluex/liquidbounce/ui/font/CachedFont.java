package net.ccbluex.liquidbounce.ui.font;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public final class CachedFont {
    private final int displayList;
    private long lastUsage;
    private boolean deleted;

    protected final void finalize() {
        if (this.deleted) return;

        GL11.glDeleteLists(this.displayList, 1);
    }

    public final int the() {
        return this.displayList;
    }

    public final long be() {
        return this.lastUsage;
    }

    public final void setLastUsage(long l) {
        this.lastUsage = l;
    }

    public final boolean and() {
        return this.deleted;
    }

    public final void setDeleted(boolean flag) {
        this.deleted = flag;
    }

    public CachedFont(int intValue, long l, boolean flag) {
        this.displayList = intValue;
        this.lastUsage = l;
        this.deleted = flag;
    }

    public CachedFont(
            int intValue,
            long l,
            boolean flag,
            int intValue2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(intValue, l, (intValue2 & 4) != 0 ? false : flag);
    }

    public final int of() {
        return this.displayList;
    }

    public final long a() {
        return this.lastUsage;
    }

    public final boolean in() {
        return this.deleted;
    }

    @NotNull
    public final CachedFont copy(int intValue, long l, boolean flag) {
        return new CachedFont(intValue, l, flag);
    }

    public static CachedFont the(
            CachedFont cachedFont,
            int displayList,
            long l,
            boolean deleted,
            int intValue,
            Object value) {
        if ((intValue & 1) != 0) {
            displayList = cachedFont.displayList;
        }
        if ((intValue & 2) != 0) {
            l = cachedFont.lastUsage;
        }
        if ((intValue & 4) != 0) {
            deleted = cachedFont.deleted;
        }

        return cachedFont.copy(displayList, l, deleted);
    }

    @NotNull
    public String toString() {
        return "CachedFont(displayList=" + this.displayList + ", lastUsage=" + this.lastUsage + ", deleted=" + this.deleted + ")";
    }

    public int hashCode() {
        int intValue = (Integer.hashCode(this.displayList) * 31 + Long.hashCode(this.lastUsage)) * 31;

        int intValue2 = this.deleted ? 1 : 0;
        if (intValue2 != 0) {
            intValue2 = 1;
        }
        return intValue + intValue2;
    }

    public boolean equals(@Nullable Object value) {
        if (this != value) {
            if (!(value instanceof CachedFont)) return false;
            CachedFont cachedFont = (CachedFont) value;

            if (this.displayList != cachedFont.displayList) return false;

            if (this.lastUsage != cachedFont.lastUsage) return false;

            if (this.deleted != cachedFont.deleted) return false;
        }

        return true;
    }
}
