package net.ccbluex.liquidbounce.features.command.commands;

import com.google.gson.JsonObject;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

final class ValueConfigSerializer implements Consumer {
    final JsonObject the;

    public void accept(Object value) {
        this.the((Value) value);
    }

    public final void the(@NotNull Value value2) {
        Intrinsics.checkParameterIsNotNull(value2, "");

        this.the.add(value2.getName(), value2.toJson());
    }

    ValueConfigSerializer(JsonObject jsonObject) {
        this.the = jsonObject;
    }
}
