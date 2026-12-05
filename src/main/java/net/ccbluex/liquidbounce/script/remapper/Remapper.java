package net.ccbluex.liquidbounce.script.remapper;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.NotNull;

public final class Remapper {
    private static final String srgName = "stable_22";
    private static final File srgFile;
    private static final HashMap<String, HashMap<String, String>> fields;
    private static final HashMap<String, HashMap<String, String>> methods;
    public static final Remapper INSTANCE;

    private static int kotlinLastIndexOfDefault(CharSequence receiver, char needle) {
        return StringsKt.lastIndexOf(receiver, needle, StringsKt.getLastIndex(receiver), false);
    }

    public final void loadSrg() {
        if (!srgFile.exists()) {
            try {
                srgFile.createNewFile();
                ClientUtils.getLogger().info("[Remapper] Extracting stable_22 srg...");
                Minecraft minecraft = Minecraft.func_71410_x();
                Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
                IResource iResource = minecraft.func_110442_L().func_110536_a(new ResourceLocation("More/mcp-stable_22.srg"));
                Intrinsics.checkExpressionValueIsNotNull(iResource, "");
                FileUtils.copyInputStreamToFile(iResource.func_110527_b(), srgFile);
            } catch (IOException exception) {
                throw Throwables.rethrow(exception);
            }
        }
        ClientUtils.getLogger().info("[Remapper] Loading srg...");
        this.parseSrg();
        ClientUtils.getLogger().info("[Remapper] Loaded srg.");
    }

    private final void parseSrg() {
        Iterable $this$forEach$iv = FilesKt.readLines(srgFile, Charsets.UTF_8);

        for (Object element$iv : $this$forEach$iv) {
            String methodName;
            String methodSrg;
            String fieldSrg;
            HashMap hashMap;
            Map map;
            String className2;

            String name;
            String it2 = (String) element$iv;

            List args = StringsKt.split((CharSequence) it2, new String[] {" "}, false, 0);
            if (StringsKt.startsWith(it2, "FD:", false)) {
                String fieldName;
                name = (String) args.get(1);
                String srg = (String) args.get(2);
                String name2 = name;

                int intValue = kotlinLastIndexOfDefault((CharSequence) name, '/');
                int intValue2;

                if (name2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String text = name2.substring(0, intValue);
                Intrinsics.checkExpressionValueIsNotNull(text, "");
                String className = StringsKt.replace(text, '/', '.', false);
                String name3 = name;
                intValue = kotlinLastIndexOfDefault((CharSequence) name, '/') + 1;

                if (name3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String fieldNameValue = name3.substring(intValue);
                Intrinsics.checkExpressionValueIsNotNull(fieldNameValue, "");
                fieldName = fieldNameValue;
                intValue2 = kotlinLastIndexOfDefault((CharSequence) srg, '/') + 1;

                if (srg == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String fieldSrgValue = srg.substring(intValue2);
                Intrinsics.checkExpressionValueIsNotNull(fieldSrgValue, "");
                fieldSrg = fieldSrgValue;
                Object fields2 = fields;

                if (!((Map<?, ?>) fields2).containsKey(className)) {
                    className2 = className;
                    map = fields;

                    hashMap = new HashMap();
                    map.put(className2, hashMap);
                }
                HashMap<String, String> hashMap2 = fields.get(className);
                if (hashMap2 == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(hashMap2, "");
                ((Map) hashMap2).put(fieldSrg, fieldName);
                continue;
            }
            if (!StringsKt.startsWith(it2, "MD:", false)) continue;
            name = (String) args.get(1);
            String desc = (String) args.get(2);
            String srg = (String) args.get(3);

            int intValue3 = kotlinLastIndexOfDefault((CharSequence) name, '/');
            int intValue4;
            String name4 = name;
            if (name4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String text2 = name4.substring(0, intValue3);
            Intrinsics.checkExpressionValueIsNotNull(text2, "");
            String className = StringsKt.replace(text2, '/', '.', false);
            String name5 = name;
            intValue3 = kotlinLastIndexOfDefault((CharSequence) name, '/') + 1;

            if (name5 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String methodNameValue = name5.substring(intValue3);
            Intrinsics.checkExpressionValueIsNotNull(methodNameValue, "");
            methodName = methodNameValue;
            intValue4 = kotlinLastIndexOfDefault((CharSequence) srg, '/') + 1;

            if (srg == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String methodSrgValue = srg.substring(intValue4);
            Intrinsics.checkExpressionValueIsNotNull(methodSrgValue, "");
            methodSrg = methodSrgValue;
            Object methods2 = methods;

            if (!((Map<?, ?>) methods2).containsKey(className)) {
                className2 = className;
                map = methods;

                hashMap = new HashMap();
                map.put(className2, hashMap);
            }
            HashMap<String, String> hashMap3 = methods.get(className);
            if (hashMap3 == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(hashMap3, "");
            ((Map) hashMap3).put(methodSrg + desc, methodName);
        }
    }

    @NotNull
    public final String remapField(@NotNull Class<?> type, @NotNull String name) {
        Intrinsics.checkParameterIsNotNull(type, "");
        Intrinsics.checkParameterIsNotNull(name, "");
        if (!fields.containsKey(type.getName())) {
            return name;
        }
        HashMap<String, String> hashMap = fields.get(type.getName());
        if (hashMap == null) {
            Intrinsics.throwNpe();
        }
        String orDefault = hashMap.getOrDefault(name, name);
        Intrinsics.checkExpressionValueIsNotNull(orDefault, "");
        return orDefault;
    }

    @NotNull
    public final String remapMethod(
            @NotNull Class<?> type, @NotNull String name, @NotNull String desc) {
        Intrinsics.checkParameterIsNotNull(type, "");
        Intrinsics.checkParameterIsNotNull(name, "");
        Intrinsics.checkParameterIsNotNull(desc, "");
        if (!methods.containsKey(type.getName())) {
            return name;
        }
        HashMap<String, String> hashMap = methods.get(type.getName());
        if (hashMap == null) {
            Intrinsics.throwNpe();
        }
        String orDefault = hashMap.getOrDefault(name + desc, name);
        Intrinsics.checkExpressionValueIsNotNull(orDefault, "");
        return orDefault;
    }

    private Remapper() {}

    static {
        Remapper remapper;
        INSTANCE = remapper = new Remapper();
        srgFile = new File(LiquidBounce.INSTANCE.to().the, "mcp-stable_22.srg");

        fields = new HashMap();

        methods = new HashMap();
    }
}
