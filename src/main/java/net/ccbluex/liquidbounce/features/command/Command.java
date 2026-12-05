package net.ccbluex.liquidbounce.features.command;

import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

public abstract class Command extends MinecraftInstance {
    @NotNull private final String command;
    @NotNull private final String[] alias;

    public abstract void execute(@NotNull String[] strings);

    @NotNull
    public List tabComplete(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void chat(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        ClientUtils.displayChatMessage("§8[§9§lMore§8] §3" + text);
    }

    public final void chatSyntax(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        ClientUtils.displayChatMessage("§8[§9§lMore§8] §3Syntax: §7" + LiquidBounce.INSTANCE.getCommandManager().getPrefix() + text);
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public final void chatSyntax(@NotNull String[] strings) {
        Intrinsics.checkParameterIsNotNull(strings, "");
        ClientUtils.displayChatMessage("§8[§9§lMore§8] §3Syntax:");

        for (String text : strings) {
            StringBuilder textBuilder = new StringBuilder();

            textBuilder = textBuilder.append("§8> §7");

            textBuilder = textBuilder.append(LiquidBounce.INSTANCE.getCommandManager().getPrefix());

            textBuilder = textBuilder.append(this.command);

            StringBuilder textBuilder2 = textBuilder.append(' ');

            if (text == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text2 = text.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text2, "");

            ClientUtils.displayChatMessage(textBuilder2.append(text2).toString());
        }
    }

    public final void chatSyntaxError() {
        ClientUtils.displayChatMessage("§8[§9§lMore§8] §3Syntax error");
    }

    public final void playEdit() {
        MinecraftInstance.mc.getSoundHandler().playSound("random.anvil_use", 1.0f);
    }

    @NotNull
    public final String getCommand() {
        return this.command;
    }

    @NotNull
    public final String[] getAlias() {
        return this.alias;
    }

    public Command(@NotNull String text, String... stringArray) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        this.command = text;
        this.alias = stringArray;
    }
}
