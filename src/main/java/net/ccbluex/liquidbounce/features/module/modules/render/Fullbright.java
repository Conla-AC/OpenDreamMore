package net.ccbluex.liquidbounce.features.module.modules.render;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IGameSettings;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.event.ClientShutdownEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "Fullbright",
        description = "Brightens up the world around you.",
        category = ModuleCategory.RENDER)
public final class Fullbright extends Module {
    private final ListValue modeValue;
    private float prevGamma;

    @Override
    public void onEnable() {
        this.prevGamma = MinecraftInstance.mc.getGameSettings().getGammaSetting();
    }

    @Override
    public void onDisable() {
        if (this.prevGamma == -1.0F) {
            return;
        }

        MinecraftInstance.mc.getGameSettings().setGammaSetting(this.prevGamma);

        this.prevGamma = -1.0F;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;
        player.removePotionEffectClient(MinecraftInstance.classProvider.getPotionEnum(PotionType.NIGHT_VISION).getId());
    }

    @EventTarget(ignoreCondition = true)
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        if (!((Module) this).getState()) {
            Module module3;
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<XRay> type = XRay.class;

            Module module4 = he2.getModuleManager().requireModule(type);
            if (module4 == null) {
                Intrinsics.throwNpe();
            }
            if (!(module3 = module4).getState()) {
                if (this.prevGamma == -1.0F) return;

                MinecraftInstance.mc.getGameSettings().setGammaSetting(this.prevGamma);

                this.prevGamma = -1.0F;
                return;
            }
        }

        String mode = (String) ((Value) this.modeValue).get();

        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            case "nightvision":
                {
                    break;
                }
            case "gamma":
                {
                    if (!(MinecraftInstance.mc.getGameSettings().getGammaSetting() <= 100.0F)) {
                        return;
                    }

                    IGameSettings iGameSettings = MinecraftInstance.mc.getGameSettings();

                    iGameSettings.setGammaSetting(iGameSettings.getGammaSetting() + 1.0f);
                    return;
                }
            default:
                {
                    // Preserve unequal strings that collide with an original hash bucket.
                    if (mode.hashCode() == -820818432 || mode.hashCode() == 98120615) {

                        return;
                    }
                    break;
                }
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;
        player.addPotionEffect(MinecraftInstance.classProvider.createPotionEffect(MinecraftInstance.classProvider.getPotionEnum(PotionType.NIGHT_VISION).getId(), 1337, 1));
        return;
    }

    @EventTarget(ignoreCondition = true)
    public final void onShutdown(@Nullable ClientShutdownEvent clientShutdownEvent) {
        ((Module) this).onDisable();
    }

    public Fullbright() {
        this.modeValue = new ListValue("Mode", new String[] {"Gamma", "NightVision"}, "Gamma");
        this.prevGamma = -1.0F;
    }
}
