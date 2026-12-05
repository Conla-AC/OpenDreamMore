package net.ccbluex.liquidbounce.features.command.commands;

import com.google.gson.JsonObject;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.features.module.Module;
import org.jetbrains.annotations.NotNull;

final class ModuleConfigSerializer implements Consumer {
    final JsonObject the;

    public void accept(Object value) {
        this.the((Module) value);
    }

    public final void the(@NotNull Module module) {
        Intrinsics.checkParameterIsNotNull(module, "");
        JsonObject jsonObject = new JsonObject();

        jsonObject.addProperty("State", module.getState());

        jsonObject.addProperty("KeyBind", module.getKeyBind());

        jsonObject.addProperty("Array", module.getArray());

        module.getValues().forEach(new ValueConfigSerializer(jsonObject));

        this.the.add(module.getName(), jsonObject);
    }

    ModuleConfigSerializer(JsonObject jsonObject) {
        this.the = jsonObject;
    }
}
