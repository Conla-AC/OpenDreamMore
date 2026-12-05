package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

public final class VClipCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length <= 1) {
            this.chatSyntax("vclip <value>");
            return;
        }
        double distance = Double.parseDouble(stringArray[1]);
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }
        IEntity entity = player;
        if (player.isRiding()) {
            entity = player.getRidingEntity();
            if (entity == null) {
                Intrinsics.throwNpe();
            }
        }
        entity.setPosition(entity.getPosX(), entity.getPosY() + distance, entity.getPosZ());
        this.chat("You were teleported.");
    }

    public VClipCommand() {
        super("vclip", new String[0]);
    }
}
