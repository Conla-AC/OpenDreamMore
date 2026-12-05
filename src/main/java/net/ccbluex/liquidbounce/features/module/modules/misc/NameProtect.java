package net.ccbluex.liquidbounce.features.module.modules.misc;

import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.TextEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.file.configs.FriendAliasEntry;
import net.ccbluex.liquidbounce.file.configs.FriendsConfig;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.text.StringUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "NameProtect",
        description = "Changes playernames clientside.",
        category = ModuleCategory.MISC)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class NameProtect extends Module {
    @JvmField @NotNull public final BoolValue allPlayersValue;
    @JvmField @NotNull public final BoolValue skinProtectValue;
    private final TextValue fakeNameValue;

    @EventTarget(ignoreCondition = true)
    public final void onText(@NotNull TextEvent textEvent) {
        Intrinsics.checkParameterIsNotNull(textEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        String text = textEvent.getText();
        if (text == null) {
            Intrinsics.throwNpe();
        }
        if (StringsKt__StringsKt.contains((CharSequence) text, "§8[§9§lMore§8] §3", false)) return;

        FriendsConfig water2 = LiquidBounce.INSTANCE.to().it;
        Intrinsics.checkExpressionValueIsNotNull(water2, "");

        Iterator iterator2 = water2.getFriends().iterator();
        while (true) {
            if (!iterator2.hasNext()) {
                if (!((Module) this).getState()) {
                    return;
                }
                break;
            }
            FriendAliasEntry water$the2 = (FriendAliasEntry) iterator2.next();

            String text2 = textEvent.getText();
            Intrinsics.checkExpressionValueIsNotNull(water$the2, "");
            String text3 = water$the2.the();
            StringBuilder textBuilder = new StringBuilder();

            String text4 = water$the2.be();
            Intrinsics.checkExpressionValueIsNotNull(text4, "");

            textEvent.setText(StringUtils.the(text2, text3, ((Object) textBuilder.append(ColorUtils.be(text4)).append("§f")).toString()));
        }

        String text5 = ColorUtils.be((String) ((Value) this.fakeNameValue).get());

        textEvent.setText(StringUtils.the(textEvent.getText(), player.getName(), "" + text5 + "§f"));

        if (!(Boolean) ((Value) this.allPlayersValue).get()) return;
        iterator2 = MinecraftInstance.mc.getNetHandler().getPlayerInfoMap().iterator();
        while (iterator2.hasNext()) {
            GameProfile gameProfile = ((INetworkPlayerInfo) iterator2.next()).getGameProfile();

            textEvent.setText(StringUtils.the(textEvent.getText(), gameProfile.getName(), "Protected User"));
        }
        return;
    }

    public NameProtect() {
        this.allPlayersValue = new BoolValue("AllPlayers", false);
        this.skinProtectValue = new BoolValue("SkinProtect", true);
        this.fakeNameValue = new TextValue("FakeName", "&cMe");
    }
}
