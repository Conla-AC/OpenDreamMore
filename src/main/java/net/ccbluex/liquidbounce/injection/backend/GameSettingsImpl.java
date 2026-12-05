package net.ccbluex.liquidbounce.injection.backend;

import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.WEnumPlayerModelParts;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IGameSettings;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IKeyBinding;
import net.ccbluex.liquidbounce.api.util.WrappedSet;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EnumPlayerModelParts;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GameSettingsImpl implements IGameSettings {
    @NotNull private final GameSettings wrapped;

    @Override
    public boolean getEntityShadows() {
        return this.wrapped.field_181151_V;
    }

    @Override
    public void setEntityShadows(boolean value2) {
        this.wrapped.field_181151_V = value2;
    }

    @Override
    public int getGuiScale() {
        return (int) this.wrapped.field_74333_Y;
    }

    public void setGuiScale(int value2) {
        this.wrapped.field_74333_Y = value2;
    }

    @Override
    public float getGammaSetting() {
        return this.wrapped.field_74333_Y;
    }

    @Override
    public void setGammaSetting(float value2) {
        this.wrapped.field_74333_Y = value2;
    }

    @Override
    @NotNull
    public Set<WEnumPlayerModelParts> getModelParts() {
        Set<EnumPlayerModelParts> set = this.wrapped.func_178876_d();
        Intrinsics.checkExpressionValueIsNotNull(set, "");
        return new WrappedSet(set, (Function1) GameSettingsImpl$modelParts$1.INSTANCE, (Function1) GameSettingsImpl$modelParts$2.INSTANCE);
    }

    @Override
    public float getMouseSensitivity() {
        return this.wrapped.field_74341_c;
    }

    @Override
    @NotNull
    public IKeyBinding getKeyBindAttack() {
        KeyBinding keyBinding = this.wrapped.field_74312_F;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");

        return new KeyBindingImpl(keyBinding);
    }

    @Override
    @NotNull
    public IKeyBinding getKeyBindUseItem() {
        KeyBinding keyBinding = this.wrapped.field_74313_G;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");

        return new KeyBindingImpl(keyBinding);
    }

    @Override
    @NotNull
    public IKeyBinding getKeyBindJump() {
        KeyBinding keyBinding = this.wrapped.field_74314_A;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");

        return new KeyBindingImpl(keyBinding);
    }

    @Override
    @NotNull
    public IKeyBinding getKeyBindSneak() {
        KeyBinding keyBinding = this.wrapped.field_74311_E;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");

        return new KeyBindingImpl(keyBinding);
    }

    @Override
    @NotNull
    public IKeyBinding getKeyBindForward() {
        KeyBinding keyBinding = this.wrapped.field_74351_w;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");

        return new KeyBindingImpl(keyBinding);
    }

    @Override
    @NotNull
    public IKeyBinding getKeyBindBack() {
        KeyBinding keyBinding = this.wrapped.field_74368_y;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");

        return new KeyBindingImpl(keyBinding);
    }

    @Override
    @NotNull
    public IKeyBinding getKeyBindRight() {
        KeyBinding keyBinding = this.wrapped.field_74366_z;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");

        return new KeyBindingImpl(keyBinding);
    }

    @Override
    @NotNull
    public IKeyBinding getKeyBindLeft() {
        KeyBinding keyBinding = this.wrapped.field_74370_x;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");

        return new KeyBindingImpl(keyBinding);
    }

    @Override
    @NotNull
    public IKeyBinding getKeyBindSprint() {
        KeyBinding keyBinding = this.wrapped.field_151444_V;
        Intrinsics.checkExpressionValueIsNotNull(keyBinding, "");

        return new KeyBindingImpl(keyBinding);
    }

    @Override
    public boolean isKeyDown(@NotNull IKeyBinding key) {
        Intrinsics.checkParameterIsNotNull(key, "");

        return GameSettings.func_100015_a(((KeyBindingImpl) key).getWrapped());
    }

    @Override
    public void setModelPartEnabled(@NotNull WEnumPlayerModelParts modelParts, boolean enabled) {
        Intrinsics.checkParameterIsNotNull(modelParts, "");
        GameSettings wrapped = this.wrapped;

        EnumPlayerModelParts enumPlayerModelParts;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$1[modelParts.ordinal()]) {
            case 1:
                enumPlayerModelParts = EnumPlayerModelParts.CAPE;
                break;
            case 2:
                enumPlayerModelParts = EnumPlayerModelParts.JACKET;
                break;
            case 3:
                enumPlayerModelParts = EnumPlayerModelParts.LEFT_SLEEVE;
                break;
            case 4:
                enumPlayerModelParts = EnumPlayerModelParts.RIGHT_SLEEVE;
                break;
            case 5:
                enumPlayerModelParts = EnumPlayerModelParts.LEFT_PANTS_LEG;
                break;
            case 6:
                enumPlayerModelParts = EnumPlayerModelParts.RIGHT_PANTS_LEG;
                break;
            case 7:
                enumPlayerModelParts = EnumPlayerModelParts.HAT;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }

        wrapped.func_178878_a(enumPlayerModelParts, enabled);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof GameSettingsImpl && Intrinsics.areEqual(((GameSettingsImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final GameSettings getWrapped() {
        return this.wrapped;
    }

    public GameSettingsImpl(@NotNull GameSettings wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
