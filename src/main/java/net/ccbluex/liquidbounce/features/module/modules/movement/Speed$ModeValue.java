package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

public final class Speed$ModeValue extends ListValue {
    final Speed the;

    protected void the(@NotNull String text, @NotNull String text2) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(text2, "");

        if (!((Module) this.the).getState()) return;

        ((Module) this.the).onDisable();
    }

    @Override
    public void onChange(Object value, Object value2) {
        String text = (String) value2;

        this.the((String) value, text);
    }

    protected void be(@NotNull String text, @NotNull String text2) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(text2, "");

        if (((Module) this.the).getState()) {
            ((Module) this.the).onEnable();
        }
    }

    @Override
    public void onChanged(Object value, Object value2) {
        String text = (String) value2;

        this.be((String) value, text);
    }

    public Speed$ModeValue(Speed speed, String text, String[] stringArray, String text2) {
        super(text, stringArray, text2);
        this.the = speed;
    }
}
