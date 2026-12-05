package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.net.URI;
import java.net.URISyntaxException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketResourcePackStatus;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketResourcePackSend;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "ResourcePackSpoof",
        description = "Prevents servers from forcing you to download their resource pack.",
        category = ModuleCategory.MISC)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class ResourcePackSpoof extends Module {
    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        if (!MinecraftInstance.classProvider.isSPacketResourcePackSend(packetEvent.getPacket())) {
            return;
        }

        ISPacketResourcePackSend iSPacketResourcePackSend = packetEvent.getPacket().asSPacketResourcePackSend();
        String url = iSPacketResourcePackSend.getUrl();
        String hash = iSPacketResourcePackSend.getHash();
        try {
            String scheme = new URI(url).getScheme();
            boolean flag = Intrinsics.areEqual("level", scheme);

            if (Intrinsics.areEqual("http", scheme) ^ true
                    && Intrinsics.areEqual("https", scheme) ^ true
                    && !flag) throw new URISyntaxException(url, "Wrong protocol");

            if (flag) {
                if (StringsKt__StringsKt.contains((CharSequence) url, "..", false))
                    throw new URISyntaxException(url, "Invalid levelstorage resourcepack path");

                if (!StringsKt__StringsJVMKt.endsWith(url, "/resources.zip", false))
                    throw new URISyntaxException(url, "Invalid levelstorage resourcepack path");
            }
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createICPacketResourcePackStatus(iSPacketResourcePackSend.getHash(), ICPacketResourcePackStatus.WAction.ACCEPTED));
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createICPacketResourcePackStatus(
                                    iSPacketResourcePackSend.getHash(),
                                    ICPacketResourcePackStatus.WAction.SUCCESSFULLY_LOADED));
            return;
        } catch (URISyntaxException uRISyntaxException) {
            ClientUtils.getLogger().error("Failed to handle resource pack", (Throwable) uRISyntaxException);
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createICPacketResourcePackStatus(hash, ICPacketResourcePackStatus.WAction.FAILED_DOWNLOAD));
        }
    }
}
