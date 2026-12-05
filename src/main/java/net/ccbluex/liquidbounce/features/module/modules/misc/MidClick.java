package net.ccbluex.liquidbounce.features.module.modules.misc;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.file.configs.FriendsConfig;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;

@ModuleInfo(
        name = "MidClick",
        description = "Allows you to add a player as a friend by right clicking him.",
        category = ModuleCategory.MISC)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class MidClick extends Module {
    private boolean wasDown;

    @EventTarget
    public final void onRender(@Nullable Render2DEvent render2DEvent) {
        if (MinecraftInstance.mc.getCurrentScreen() != null) {
            return;
        }

        if (!this.wasDown && Mouse.isButtonDown(2)) {
            IEntity iEntity;
            IMovingObjectPosition iMovingObjectPosition = MinecraftInstance.mc.getObjectMouseOver();
            if (iMovingObjectPosition == null) {
                Intrinsics.throwNpe();
            }
            if (!MinecraftInstance.classProvider.isEntityPlayer(iEntity = iMovingObjectPosition.getEntityHit())) {
                ClientUtils.displayChatMessage("§c§lError: §aYou need to select a player.");
            } else {
                IEntity iEntity2 = iEntity;
                if (iEntity2 == null) {
                    Intrinsics.throwNpe();
                }
                String text = ColorUtils.the(iEntity2.getName());

                FriendsConfig water2 = LiquidBounce.INSTANCE.to().it;

                if (water2.containsFriendName(text)) {
                    water2.removeFriend(text);
                    LiquidBounce he3 = LiquidBounce.INSTANCE;
                    FileConfigBase million2 = water2;

                    he3.to().be(million2);

                    ClientUtils.displayChatMessage("§a§l" + text + "§c was removed from your friends.");
                } else {
                    water2.addFriendWithoutAlias(text);
                    LiquidBounce he4 = LiquidBounce.INSTANCE;
                    FileConfigBase million3 = water2;

                    he4.to().be(million3);

                    ClientUtils.displayChatMessage("§a§l" + text + "§c was added to your friends.");
                }
            }
        }

        this.wasDown = Mouse.isButtonDown(2);
    }
}
