package net.ccbluex.liquidbounce.event;

import org.jetbrains.annotations.Nullable;

public final class TextEvent extends Event {
    @Nullable private String text;

    @Nullable
    public final String getText() {
        return this.text;
    }

    public final void setText(@Nullable String text) {
        this.text = text;
    }

    public TextEvent(@Nullable String text) {
        this.text = text;
    }
}
