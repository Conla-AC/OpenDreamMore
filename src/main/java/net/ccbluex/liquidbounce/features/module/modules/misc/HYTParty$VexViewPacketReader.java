package net.ccbluex.liquidbounce.features.module.modules.misc;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

public final class HYTParty$VexViewPacketReader {
    @NotNull private final String the;
    @NotNull private final String be;
    @NotNull private final JsonElement packetData;
    @NotNull private final HashMap<String, String> buttonList;
    @NotNull private String a;
    @NotNull private final String in;

    @NotNull
    public final String the() {
        return this.the;
    }

    @NotNull
    public final String be() {
        return this.be;
    }

    @NotNull
    public final JsonElement getPacketData() {
        return this.packetData;
    }

    @NotNull
    public final HashMap getButtonList() {
        return this.buttonList;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final void the(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        this.a = text;
    }

    @NotNull
    public final String in() {
        return this.in;
    }

    public HYTParty$VexViewPacketReader(@NotNull String text) {
        Object exception2;
        JsonElement jsonElement;

        Intrinsics.checkParameterIsNotNull(text, "");
        this.in = text;
        HYTParty$VexViewPacketReader hYTParty$VexViewPacketReader = this;

        this.buttonList = new HashMap<>();
        this.a = "normal";

        JsonElement jsonElement2 = HYTParty.the(HYTParty.be).parse(this.in);
        Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "");
        JsonObject jsonObject = jsonElement2.getAsJsonObject();
        JsonElement jsonElement3 = jsonObject.get("packet_sub_type");
        Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "");
        String asString = jsonElement3.getAsString();
        Intrinsics.checkExpressionValueIsNotNull(asString, "");
        this.the = asString;
        JsonElement jsonElement4 = jsonObject.get("packet_type");
        Intrinsics.checkExpressionValueIsNotNull(jsonElement4, "");
        String asString2 = jsonElement4.getAsString();
        Intrinsics.checkExpressionValueIsNotNull(asString2, "");
        this.be = asString2;
        hYTParty$VexViewPacketReader = this;

        JsonElement jsonElement5 = jsonObject.get("packet_data");
        try {
            JsonParser jsonParser = HYTParty.the(HYTParty.be);

            Intrinsics.checkExpressionValueIsNotNull(jsonElement5, "");
            JsonElement jsonElement7 = jsonParser.parse(jsonElement5.getAsString());
            Intrinsics.checkExpressionValueIsNotNull(jsonElement7, "");
            JsonObject jsonObject2 = jsonElement7.getAsJsonObject();
            Intrinsics.checkExpressionValueIsNotNull(jsonObject2, "");
            jsonElement = jsonObject2;
        } catch (Exception exception) {
            exception2 = exception;

            jsonElement = jsonElement5;
            Intrinsics.checkExpressionValueIsNotNull(jsonElement5, "");
        }
        JsonElement jsonElement6 = jsonElement;
        Intrinsics.checkExpressionValueIsNotNull(jsonElement6, "");
        this.packetData = jsonElement6;

        if (this.packetData instanceof JsonObject) {
            ClientUtils.getLogger().info("Processing packet data...");

            Iterable entries = ((JsonObject) this.packetData).entrySet();
            Iterator iterator2 = entries.iterator();
            while (iterator2.hasNext()) {
                int intValue;
                List list;
                Map.Entry entry = (Map.Entry) iterator2.next();
                String key = (String) entry.getKey();
                if (key == null) continue;
                switch (key) {
                    case "scrollinglist":
                        {
                            break;
                        }
                    case "base":
                        {
                            {
                                this.a = "normal";
                                Object v = entry.getValue();
                                Intrinsics.checkExpressionValueIsNotNull(v, "");
                                String asString3 = ((JsonElement) v).getAsString();
                                Intrinsics.checkExpressionValueIsNotNull(asString3, "");
                                list = StringsKt__StringsKt.split((CharSequence) asString3, new String[] {"<#>"}, false, 0);
                                for (intValue = 0; intValue < list.size(); ++intValue) {
                                    if (!StringsKt__StringsKt.contains((CharSequence) list.get(intValue), "[but]", false)) {
                                        continue;
                                    }
                                    List buttonParts = StringsKt__StringsKt.split((CharSequence) list.get(intValue), new String[] {"<&>"}, false, 0);

                                    ((Map) this.buttonList).put(StringsKt___StringsKt.drop((String) buttonParts.get(0), 5), buttonParts.get(6));
                                }
                                continue;
                            }
                        }
                    default:
                        {
                            // Preserve unequal strings that collide with an original hash bucket.
                            if (key.hashCode() == 740151315) {

                                continue;
                            }
                            if (key.hashCode() == 3016401) {

                                continue;
                            }
                            continue;
                        }
                }
                this.a = "switcher";
                Object v = entry.getValue();
                Intrinsics.checkExpressionValueIsNotNull(v, "");
                String asString4 = ((JsonElement) v).getAsString();
                Intrinsics.checkExpressionValueIsNotNull(asString4, "");
                list = StringsKt__StringsKt.split((CharSequence) asString4, new String[] {"<#>"}, false, 0);
                for (intValue = 0; intValue < list.size(); ++intValue) {
                    if (!StringsKt__StringsKt.contains((CharSequence) list.get(intValue), "[but]", false)) continue;
                    List buttonParts = StringsKt__StringsKt.split((CharSequence) list.get(intValue), new String[] {"<&>"}, false, 0);

                    ((Map) this.buttonList).put(StringsKt___StringsKt.drop((String) buttonParts.get(0), 5), buttonParts.get(6));
                }

                break;
            }
        }
    }
}
