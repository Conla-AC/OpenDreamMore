package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

public final class RemoteViewCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        IEntity iEntity;
        IWorldClient iWorldClient;
        String text;

        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length >= 2) {
            text = stringArray[1];
            iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
        } else {
            if (!(Intrinsics.areEqual(MinecraftInstance.mc.getRenderViewEntity(), MinecraftInstance.mc.getThePlayer())
                    ^ true)) {
                ((Command) this).chatSyntax("remoteview <username>");
                return;
            }
            MinecraftInstance.mc.setRenderViewEntity(MinecraftInstance.mc.getThePlayer());
            return;
        }
        Iterator iterator2 = iWorldClient.getLoadedEntityList().iterator();
        do {
            if (!iterator2.hasNext()) {
                return;
            }
            iEntity = (IEntity) iterator2.next();
        } while (!Intrinsics.areEqual(text, iEntity.getName()));
        MinecraftInstance.mc.setRenderViewEntity(iEntity);

        String text2 = "Now viewing perspective of §8" + iEntity.getName() + "§3.";

        ((Command) this).chat(text2);

        String text3 = "Execute §8" + LiquidBounce.INSTANCE.getCommandManager().getPrefix() + "remoteview §3again to go back to yours.";

        ((Command) this).chat(text3);
    }

    @NotNull
    @Override
    public List tabComplete(@NotNull final String[] value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        if (value.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (value.length != 1) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final IWorldClient world = MinecraftInstance.mc.getTheWorld();
        if (world == null) {
            Intrinsics.throwNpe();
        }
        final Iterable players = world.getPlayerEntities();
        final Collection matches = new ArrayList();
        final Iterator iterator = players.iterator();
        while (iterator.hasNext()) {
            final Object next = iterator.next();
            final IEntityPlayer player = (IEntityPlayer) next;
            if (player.getName() != null) {
                final String name = player.getName();
                if (name == null) {
                    Intrinsics.throwNpe();
                }
                if (StringsKt__StringsJVMKt.startsWith(name, value[0], true)) {
                    matches.add(next);
                }
            }
        }
        final Iterable matchedPlayers = matches;
        final Collection names = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(matchedPlayers, 10));
        final Iterator matchedIterator = matchedPlayers.iterator();
        while (matchedIterator.hasNext()) {
            final String name = ((IEntityPlayer) matchedIterator.next()).getName();
            if (name == null) {
                Intrinsics.throwNpe();
            }
            names.add(name);
        }
        return (List) names;
    }

    public RemoteViewCommand() {
        super("remoteview", "rv");
    }
}
