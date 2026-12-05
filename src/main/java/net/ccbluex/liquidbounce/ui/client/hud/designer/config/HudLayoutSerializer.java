package net.ccbluex.liquidbounce.ui.client.hud.designer.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudVerticalAnchor;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

public final class HudLayoutSerializer {
    private JsonArray elements;

    @NotNull
    public final String serializeHudElements() {
        String text = new GsonBuilder().setPrettyPrinting().create().toJson(this.elements);
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @NotNull
    public final HUD reconstructHud() {
        final HUD hud = new HUD();
        try {
            for (JsonElement entry : this.elements) {
                try {
                    if (!(entry instanceof JsonObject)) continue;
                    final JsonObject config = (JsonObject) entry;
                    if (!config.has("Type")) continue;
                    final JsonElement typeEntry = config.get("Type");
                    Intrinsics.checkExpressionValueIsNotNull(typeEntry, "");
                    final String typeName = typeEntry.getAsString();
                    for (Class<?> elementType : HUD.the.the()) {
                        if (!Intrinsics.areEqual(elementType.getAnnotation(HudElementInfo.class).the(), typeName))
                            continue;
                        final AbstractHudElement element = (AbstractHudElement) elementType.newInstance();
                        final JsonElement xEntry = config.get("X");
                        Intrinsics.checkExpressionValueIsNotNull(xEntry, "");
                        element.and((double) xEntry.getAsInt());
                        final JsonElement yEntry = config.get("Y");
                        Intrinsics.checkExpressionValueIsNotNull(yEntry, "");
                        element.of((double) yEntry.getAsInt());
                        final JsonElement scaleEntry = config.get("Scale");
                        Intrinsics.checkExpressionValueIsNotNull(scaleEntry, "");
                        element.the(scaleEntry.getAsFloat());

                        final JsonElement horizontalEntry = config.get("HorizontalFacing");
                        Intrinsics.checkExpressionValueIsNotNull(horizontalEntry, "");
                        final String horizontalName = horizontalEntry.getAsString();
                        Intrinsics.checkExpressionValueIsNotNull(horizontalName, "");
                        final HudHorizontalAnchor horizontal = HudHorizontalAnchor.of.the(horizontalName);
                        if (horizontal == null) Intrinsics.throwNpe();
                        final JsonElement verticalEntry = config.get("VerticalFacing");
                        Intrinsics.checkExpressionValueIsNotNull(verticalEntry, "");
                        final String verticalName = verticalEntry.getAsString();
                        Intrinsics.checkExpressionValueIsNotNull(verticalName, "");
                        final HudVerticalAnchor vertical = HudVerticalAnchor.of.the(verticalName);
                        if (vertical == null) Intrinsics.throwNpe();
                        element.the(new HudAnchor(horizontal, vertical));

                        for (Value<?> value : element.I()) {
                            if (!config.has(value.getName())) continue;
                            final JsonElement valueEntry = config.get(value.getName());
                            Intrinsics.checkExpressionValueIsNotNull(valueEntry, "");
                            value.fromJson(valueEntry);
                        }
                        if (config.has("font")) {
                            Value<?> fontValue = null;
                            for (Value<?> value : element.I()) {
                                if (value instanceof FontValue) {
                                    fontValue = value;
                                    break;
                                }
                            }
                            if (fontValue != null) {
                                final JsonElement fontEntry = config.get("font");
                                Intrinsics.checkExpressionValueIsNotNull(fontEntry, "");
                                fontValue.fromJson(fontEntry);
                            }
                        }
                        Intrinsics.checkExpressionValueIsNotNull(element, "");
                        hud.the(element);
                        break;
                    }
                } catch (Exception exception) {
                    ClientUtils.getLogger().error("Error while loading custom hud element from config.", exception);
                }
            }
            for (Class<?> elementType : HUD.the.the()) {
                if (!elementType.getAnnotation(HudElementInfo.class).and()) continue;
                final Iterable<?> elements = hud.the();
                boolean missing = true;
                if (!(elements instanceof Collection) || !((Collection<?>) elements).isEmpty()) {
                    for (Object candidate : elements) {
                        if (Intrinsics.areEqual(((AbstractHudElement) candidate).getClass(), elementType)) {
                            missing = false;
                            break;
                        }
                    }
                }
                if (missing) {
                    final Object instance = elementType.newInstance();
                    Intrinsics.checkExpressionValueIsNotNull(instance, "");
                    hud.the((AbstractHudElement) instance);
                }
            }
            return hud;
        } catch (Exception exception) {
            ClientUtils.getLogger().error("Error while loading custom hud config.", exception);
            return HUD.the.be();
        }
    }

    public HudLayoutSerializer(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        this.elements = new JsonArray();
        JsonArray jsonArray = new Gson().fromJson(text, JsonArray.class);
        Intrinsics.checkExpressionValueIsNotNull(jsonArray, "");
        this.elements = jsonArray;
    }

    public HudLayoutSerializer(@NotNull HUD hUD) {
        Intrinsics.checkParameterIsNotNull(hUD, "");
        this.elements = new JsonArray();

        for (AbstractHudElement able2 : (List<AbstractHudElement>) hUD.the()) {
            JsonObject jsonObject = new JsonObject();

            jsonObject.addProperty("Type", able2.and());

            jsonObject.addProperty("X", able2.on());

            jsonObject.addProperty("Y", able2.recoveredMethod_65ea33ed25a7());

            jsonObject.addProperty("Scale", Float.valueOf(able2.be()));

            jsonObject.addProperty("HorizontalFacing", able2.say().the().the());

            jsonObject.addProperty("VerticalFacing", able2.say().be().the());

            Iterator iterator2 = able2.I().iterator();
            while (iterator2.hasNext()) {
                Value value2;
                Value value3 = value2 = (Value) iterator2.next();
                Value value4 = value2;
                jsonObject.add(value3.getName(), value4.toJson());
            }

            this.elements.add(jsonObject);
        }
    }
}
