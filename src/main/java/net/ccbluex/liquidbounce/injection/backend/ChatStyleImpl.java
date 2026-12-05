package net.ccbluex.liquidbounce.injection.backend;

import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.ccbluex.liquidbounce.api.minecraft.util.IChatStyle;
import net.ccbluex.liquidbounce.api.minecraft.util.WEnumChatFormatting;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.event.ClickEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ChatStyleImpl implements IChatStyle {
    @NotNull private final Style wrapped;

    @Override
    @Nullable
    public IClickEvent getChatClickEvent() {
        IClickEvent iClickEvent;
        ClickEvent clickEvent = this.wrapped.func_150235_h();
        if (clickEvent != null) {
            iClickEvent = new ClickEventImpl(clickEvent);
        } else {
            iClickEvent = null;
        }
        return iClickEvent;
    }

    @Override
    public void setChatClickEvent(@Nullable IClickEvent value) {
        Style wrapped = this.wrapped;
        ClickEvent clickEvent;
        if (value != null) {
            Style wrapped2 = this.wrapped;

            if (value == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.ClickEventImpl");
            }

            ClickEvent wrapped3 = ((ClickEventImpl) value).getWrapped();
            wrapped = wrapped2;
            clickEvent = wrapped3;
        } else {
            clickEvent = null;
        }

        wrapped.func_150241_a(clickEvent);
    }

    @Override
    public boolean getUnderlined() {
        return this.wrapped.func_150234_e();
    }

    @Override
    public void setUnderlined(boolean value2) {
        this.wrapped.func_150228_d(value2);
    }

    @Override
    @Nullable
    public WEnumChatFormatting getColor() {
        WEnumChatFormatting wEnumChatFormatting;
        TextFormatting textFormatting = this.wrapped.func_150215_a();
        if (textFormatting != null) {
            switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$3[
                    textFormatting.ordinal()]) {
                case 1:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.BLACK;
                        break;
                    }
                case 2:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.DARK_BLUE;
                        break;
                    }
                case 3:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.DARK_GREEN;
                        break;
                    }
                case 4:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.DARK_AQUA;
                        break;
                    }
                case 5:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.DARK_RED;
                        break;
                    }
                case 6:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.DARK_PURPLE;
                        break;
                    }
                case 7:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.GOLD;
                        break;
                    }
                case 8:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.GRAY;
                        break;
                    }
                case 9:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.DARK_GRAY;
                        break;
                    }
                case 10:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.BLUE;
                        break;
                    }
                case 11:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.GREEN;
                        break;
                    }
                case 12:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.AQUA;
                        break;
                    }
                case 13:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.RED;
                        break;
                    }
                case 14:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.LIGHT_PURPLE;
                        break;
                    }
                case 15:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.YELLOW;
                        break;
                    }
                case 16:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.WHITE;
                        break;
                    }
                case 17:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.OBFUSCATED;
                        break;
                    }
                case 18:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.BOLD;
                        break;
                    }
                case 19:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.STRIKETHROUGH;
                        break;
                    }
                case 20:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.UNDERLINE;
                        break;
                    }
                case 21:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.ITALIC;
                        break;
                    }
                case 22:
                    {
                        wEnumChatFormatting = WEnumChatFormatting.RESET;
                        break;
                    }
                default:
                    {
                        throw new NoWhenBranchMatchedException();
                    }
            }
        } else {
            wEnumChatFormatting = null;
        }
        return wEnumChatFormatting;
    }

    @Override
    public void setColor(@Nullable WEnumChatFormatting value) {
        Style wrapped = this.wrapped;
        TextFormatting textFormatting;
        if (value != null) {
            Style wrapped2 = this.wrapped;

            TextFormatting textFormatting2;
            switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$4[value.ordinal()]) {
                case 1:
                    textFormatting2 = TextFormatting.BLACK;
                    break;
                case 2:
                    textFormatting2 = TextFormatting.DARK_BLUE;
                    break;
                case 3:
                    textFormatting2 = TextFormatting.DARK_GREEN;
                    break;
                case 4:
                    textFormatting2 = TextFormatting.DARK_AQUA;
                    break;
                case 5:
                    textFormatting2 = TextFormatting.DARK_RED;
                    break;
                case 6:
                    textFormatting2 = TextFormatting.DARK_PURPLE;
                    break;
                case 7:
                    textFormatting2 = TextFormatting.GOLD;
                    break;
                case 8:
                    textFormatting2 = TextFormatting.GRAY;
                    break;
                case 9:
                    textFormatting2 = TextFormatting.DARK_GRAY;
                    break;
                case 10:
                    textFormatting2 = TextFormatting.BLUE;
                    break;
                case 11:
                    textFormatting2 = TextFormatting.GREEN;
                    break;
                case 12:
                    textFormatting2 = TextFormatting.AQUA;
                    break;
                case 13:
                    textFormatting2 = TextFormatting.RED;
                    break;
                case 14:
                    textFormatting2 = TextFormatting.LIGHT_PURPLE;
                    break;
                case 15:
                    textFormatting2 = TextFormatting.YELLOW;
                    break;
                case 16:
                    textFormatting2 = TextFormatting.WHITE;
                    break;
                case 17:
                    textFormatting2 = TextFormatting.OBFUSCATED;
                    break;
                case 18:
                    textFormatting2 = TextFormatting.BOLD;
                    break;
                case 19:
                    textFormatting2 = TextFormatting.STRIKETHROUGH;
                    break;
                case 20:
                    textFormatting2 = TextFormatting.UNDERLINE;
                    break;
                case 21:
                    textFormatting2 = TextFormatting.ITALIC;
                    break;
                case 22:
                    textFormatting2 = TextFormatting.RESET;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }

            TextFormatting textFormatting3 = textFormatting2;
            wrapped = wrapped2;
            textFormatting = textFormatting3;
        } else {
            textFormatting = null;
        }

        wrapped.func_150238_a(textFormatting);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ChatStyleImpl && Intrinsics.areEqual(((ChatStyleImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Style getWrapped() {
        return this.wrapped;
    }

    public ChatStyleImpl(@NotNull Style wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
