package net.ccbluex.liquidbounce.injection.backend.utils;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.util.IWrappedFontRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FontRendererWrapper extends FontRenderer {
    @NotNull private final IWrappedFontRenderer wrapped;

    @Override
    public int func_78276_b(@Nullable String text, int x, int y, int color) {
        return this.wrapped.drawString(text, x, y, color);
    }

    @Override
    public int func_175065_a(
            @Nullable String text, float x, float y, int color, boolean dropShadow) {
        return this.wrapped.drawString(text, x, y, color, dropShadow);
    }

    @Override
    public int func_175063_a(@Nullable String text, float x, float y, int color) {
        return this.wrapped.drawStringWithShadow(text, x, y, color);
    }

    @Override
    public int func_175064_b(char character) {
        return this.wrapped.getColorCode(character);
    }

    @Override
    public int func_78256_a(@Nullable String text) {
        return this.wrapped.getStringWidth(text);
    }

    @Override
    public int func_78263_a(char character) {
        return this.wrapped.getCharWidth(character);
    }

    @NotNull
    public final IWrappedFontRenderer getWrapped() {
        return this.wrapped;
    }

    private static IWrappedFontRenderer checkedWrapped(IWrappedFontRenderer wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        return wrapped;
    }

    private static Minecraft checkedMinecraft(Minecraft minecraft) {
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
        return minecraft;
    }

    public FontRendererWrapper(@NotNull IWrappedFontRenderer wrapped) {
        this(checkedWrapped(wrapped), Minecraft.func_71410_x().field_71474_y, new ResourceLocation("textures/font/ascii.png"), checkedMinecraft(Minecraft.func_71410_x()));
    }

    private FontRendererWrapper(
            IWrappedFontRenderer wrapped,
            GameSettings gameSettings,
            ResourceLocation resourceLocation,
            Minecraft minecraft) {
        super(gameSettings, resourceLocation, minecraft.func_110434_K(), false);
        this.wrapped = wrapped;
    }
}
