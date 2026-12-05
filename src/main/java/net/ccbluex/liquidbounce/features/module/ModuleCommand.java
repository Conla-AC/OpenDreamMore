package net.ccbluex.liquidbounce.features.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.command.commands.LowercaseValueNameFunction;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.text.StringUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ClickGuiIntegerValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

public final class ModuleCommand extends Command {
    @NotNull private final Module module;
    @NotNull private final List<Value<?>> values;

    @Override
    public void execute(@NotNull String[] stringArray) {
        String text = "7o";

        byte index = 2;
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        Iterable values = this.values;

        ArrayList valueList = new ArrayList();
        int intValue = 0;

        for (Object value : values) {
            Value value2 = (Value) value;

            if (!(value2 instanceof FontValue)) {
                valueList.add(value);
            }
        }

        String text2 = CollectionsKt___CollectionsKt.joinToString(valueList, "/", "", "", -1, "...", LowercaseValueNameFunction.the);

        String name = this.module.getName();
        boolean flag = false;
        if (name == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        text = name.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        String text3 = text;
        if (stringArray.length < index) {
            String text4;
            if (this.values.size() == 1) {
                text4 = "" + text3 + ' ' + text2 + " <value>";
            } else {
                text4 = "" + text3 + " <" + text2 + '>';
            }

            this.chatSyntax(text4);
        } else {
            String text5 = stringArray[1];

            Value value3 = this.module.getValue(text5);
            if (value3 == null) {
                this.chatSyntax("" + text3 + " <" + text2 + '>');
            } else {
                boolean flag2 = value3 instanceof BoolValue;
                int intValue2 = value3 instanceof BoolValue ? 1 : 0;
                if (!flag2 && intValue2 == 0) {
                    if (stringArray.length < 3) {
                        if (value3 instanceof IntegerValue
                                || value3 instanceof FloatValue
                                || value3 instanceof TextValue) {
                            StringBuilder textBuilder = new StringBuilder().append(text3).append(' ');
                            String text6 = stringArray[1];

                            if (text6 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }

                            text = text6.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(text, "");

                            this.chatSyntax(textBuilder.append(text).append(" <value>").toString());
                        } else if (value3 instanceof ListValue || value3 instanceof ListValue) {
                            StringBuilder textBuilder2 = new StringBuilder().append(text3);
                            intValue2 = 134217728;

                            StringBuilder textBuilder3 = textBuilder2.append(' ');
                            String text7 = stringArray[1];
                            StringBuilder textBuilder4 = textBuilder3;

                            if (text7 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }

                            text = text7.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(text, "");
                            String text8 = text;

                            StringBuilder textBuilder5 = textBuilder4.append(text8).append(" <");

                            String text9 = ArraysKt___ArraysKt.joinToString(((ListValue) value3).getValues(), "/", "", "", -1, "...", null);
                            textBuilder4 = textBuilder5;

                            if (text9 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }

                            text = text9.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(text, "");
                            text8 = text;

                            this.chatSyntax(textBuilder4.append(text8).append('>').toString());
                        }

                        return;
                    }

                    try {
                        if (value3 instanceof ClickGuiIntegerValue) {
                            try {
                                intValue = Integer.parseInt(stringArray[index]);
                            } catch (NumberFormatException numberFormatException) {
                                IBlock block = and().getBlockFromName(stringArray[index]);
                                Integer idFromBlock;
                                if (block != null) {
                                    idFromBlock = and().getIdFromBlock(block);
                                } else {
                                    idFromBlock = null;
                                }

                                Integer intValue3 = idFromBlock;
                                if (intValue3 == null || intValue3.intValue() <= 0) {
                                    this.chat("§7Block §8" + stringArray[index] + "§7 does not exist!");
                                    return;
                                }

                                intValue = intValue3.intValue();
                            }

                            ClickGuiIntegerValue clickGuiIntegerValue = (ClickGuiIntegerValue) value3;
                            Integer intValue4 = intValue;

                            clickGuiIntegerValue.set(intValue4);

                            StringBuilder textBuilder6 = new StringBuilder().append("§7").append(this.module.getName()).append(" §8");
                            String text10 = stringArray[1];

                            if (text10 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }

                            text = text10.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(text, "");

                            this.chat(textBuilder6.append(text).append("§7 was set to §8").append(BlockUtils.getBlockName(intValue)).append("§7.").toString());
                            this.playEdit();
                            return;
                        }

                        boolean flag3 = value3 instanceof IntegerValue;
                        boolean flag4 = value3 instanceof IntegerValue;
                        if (!flag3 && !flag4) {
                            boolean flag5 = value3 instanceof FloatValue;
                            flag4 = value3 instanceof FloatValue;
                            if (!flag5 && !flag4) {
                                if (!(value3 instanceof ListValue)) {
                                    if (value3 instanceof TextValue) {
                                        TextValue textValue = (TextValue) value3;
                                        String text11 = StringUtils.the(stringArray, index);
                                        Intrinsics.checkExpressionValueIsNotNull(text11, "");

                                        textValue.set(text11);
                                    }

                                } else {
                                    if (((ListValue) value3).contains(stringArray[index])) {
                                        ((ListValue) value3).set(stringArray[index]);

                                    } else {
                                        StringBuilder textBuilder7 = new StringBuilder().append(text3).append(' ');
                                        String text12 = stringArray[1];
                                        StringBuilder textBuilder8 = textBuilder7;
                                        if (text12 == null) {
                                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                        }
                                        text = text12.toLowerCase();
                                        Intrinsics.checkExpressionValueIsNotNull(text, "");
                                        String text13 = text;
                                        StringBuilder textBuilder9 = textBuilder8.append(text13).append(" <");
                                        String text14 = ArraysKt___ArraysKt.joinToString(((ListValue) value3).getValues(), "/", "", "", -1, "...", null);
                                        textBuilder8 = textBuilder9;
                                        if (text14 == null) {
                                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                        }
                                        text = text14.toLowerCase();
                                        Intrinsics.checkExpressionValueIsNotNull(text, "");
                                        text13 = text;
                                        this.chatSyntax(textBuilder8.append(text13).append('>').toString());
                                        return;
                                    }
                                }
                            } else {
                                FloatValue floatValue = (FloatValue) value3;
                                Float floatValue2 = Float.parseFloat(stringArray[index]);
                                floatValue.set(floatValue2);
                            }
                        } else {
                            IntegerValue integerValue = (IntegerValue) value3;
                            Integer intValue5 = Integer.parseInt(stringArray[index]);
                            integerValue.set(intValue5);
                        }

                        this.chat("§7" + this.module.getName() + " §8" + stringArray[1] + "§7 was set to §8" + value3.get() + "§7.");
                        this.playEdit();
                    } catch (NumberFormatException numberFormatException2) {
                        this.chat("§8" + stringArray[index] + "§7 cannot be converted to number!");
                    }

                    return;
                }

                flag = !((Boolean) ((BoolValue) value3).get());
                BoolValue boolValue = (BoolValue) value3;
                Boolean flag6 = flag;

                boolValue.set(flag6);

                this.chat("§7" + this.module.getName() + " §8" + stringArray[1] + "§7 was toggled " + (flag ? "§8on§7" : "§8off§7."));
                this.playEdit();
            }
        }
    }

    @NotNull
    @Override
    public List tabComplete(@NotNull String[] strings) {
        Intrinsics.checkParameterIsNotNull(strings, "");

        if (strings.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }

        int length = strings.length;

        List valueList;
        switch (length) {
            case 2:
                String text = strings[0];
                Module module = this.module;
                Value value = module.getValue(text);
                byte byteValue = (byte) (value instanceof ClickGuiIntegerValue ? 1 : 0);
                byte byteValue2 = (byte) (value instanceof ClickGuiIntegerValue ? 1 : 0);
                if (byteValue == 0 && byteValue2 == 0) {
                    if (value instanceof ListValue) {
                        Iterable values = this.values;

                        for (Object value2 : values) {
                            Value value3 = (Value) value2;

                            if (StringsKt__StringsJVMKt.equals(value3.getName(), strings[0], true)
                                    && value3 instanceof ListValue) {
                                String[] values2 = ((ListValue) value3).getValues();

                                ArrayList valueList2 = new ArrayList();

                                for (String text2 : values2) {
                                    if (StringsKt__StringsJVMKt.startsWith(text2, strings[1], true)) {
                                        valueList2.add(text2);
                                    }
                                }

                                return valueList2;
                            }
                        }

                        return CollectionsKt__CollectionsKt.emptyList();
                    }

                    valueList = CollectionsKt__CollectionsKt.emptyList();
                    break;
                }

                Iterable itemRegistryKeys = and().getItemRegistryKeys();
                boolean flag = false;
                ArrayList valueList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(itemRegistryKeys, 10));
                boolean flag2 = false;
                Iterator iterator = itemRegistryKeys.iterator();

                while (true) {
                    if (!iterator.hasNext()) {
                        ArrayList valueList4 = valueList3;

                        valueList3 = new ArrayList();

                        for (Object value4 : valueList4) {
                            if (StringsKt__StringsJVMKt.startsWith((String) value4, strings[1], true)) {
                                valueList3.add(value4);
                            }
                        }

                        return valueList3;
                    }

                    String resourcePath = ((IResourceLocation) iterator.next()).getResourcePath();

                    if (resourcePath == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    String text3 = resourcePath.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text3, "");

                    valueList3.add(text3);
                }
            case 1:
                Iterable values3 = this.values;
                ;
                ArrayList valueList5 = new ArrayList();
                boolean flag3 = false;

                for (Object value5 : values3) {
                    Value value6 = (Value) value5;

                    if (!(value6 instanceof FontValue)
                            && StringsKt__StringsJVMKt.startsWith(value6.getName(), strings[0], true)) {
                        valueList5.add(value5);
                    }
                }

                values3 = valueList5;
                ;
                valueList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values3, 10));
                flag3 = false;

                for (Object value7 : values3) {
                    String name = ((Value) value7).getName();

                    if (name == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    String text4 = name.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text4, "");

                    valueList5.add(text4);
                }

                valueList = valueList5;
                break;
            default:
                valueList = CollectionsKt__CollectionsKt.emptyList();
        }

        return valueList;
    }

    @NotNull
    public final Module getModule() {
        return this.module;
    }

    @NotNull
    public final List getValues() {
        return this.values;
    }

    private static String moduleCommandName(Module module, List list) {
        Intrinsics.checkParameterIsNotNull(module, "");
        Intrinsics.checkParameterIsNotNull(list, "");
        String name = module.getName();
        if (name == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = name.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "");
        return lowerCase;
    }

    public ModuleCommand(@NotNull Module module, @NotNull List list) {
        super(moduleCommandName(module, list), new String[0]);
        this.module = module;
        this.values = list;

        if (this.values.isEmpty()) {
            throw new IllegalArgumentException("Values are empty!");
        }
    }

    private static List defaultValuesForCtor(Module module, List list, int mask) {
        return (mask & 2) != 0 ? module.getValues() : list;
    }

    public ModuleCommand(
            Module module, List list, int mask, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, defaultValuesForCtor(module, list, mask));
    }

    public static final IExtractedFunctions and() {
        return MinecraftInstance.functions;
    }
}
