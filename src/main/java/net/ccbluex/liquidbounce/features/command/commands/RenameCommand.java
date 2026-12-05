package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.text.StringUtils;
import org.jetbrains.annotations.NotNull;

public final class RenameCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length <= 1) {
            ((Command) this).chatSyntax("rename <name>");
            return;
        }
        if (MinecraftInstance.mc.getPlayerController().isNotCreative()) {
            ((Command) this).chat("§c§lError: §3You need to be in creative mode.");
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack = player.getHeldItem();

        if ((iItemStack != null ? iItemStack.getItem() : null) == null) {
            ((Command) this).chat("§c§lError: §3You need to hold a item.");
            return;
        }
        String text = StringUtils.the(stringArray, 1);
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        iItemStack.setStackDisplayName(ColorUtils.be(text));

        String text2 = "§3Item renamed to '" + iItemStack.getDisplayName() + "§3'";

        ((Command) this).chat(text2);
    }

    public RenameCommand() {
        super("rename", new String[0]);
    }
}
