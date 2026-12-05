package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.features.module.modules.player.InventoryCleaner;
import net.ccbluex.liquidbounce.features.module.modules.world.ChestStealer;
import net.ccbluex.liquidbounce.features.module.modules.world.Scaffold;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.ModuleUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiInventory;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AutoRunaway",
        description = "Automatically makes you /hub whenever your health is low.",
        category = ModuleCategory.COMBAT)
public final class AutoRunaway extends Module {
    @NotNull private FloatValue health;
    @NotNull private TextValue textValue;
    @NotNull private BoolValue autoDisableValue;
    @NotNull private BoolValue keepArmorValue;
    private boolean lmao;

    @NotNull
    public final FloatValue getHealth() {
        return this.health;
    }

    public final void setHealth(@NotNull FloatValue floatValue) {
        Intrinsics.checkParameterIsNotNull(floatValue, "");

        this.health = floatValue;
    }

    @NotNull
    public final TextValue getText() {
        return this.textValue;
    }

    public final void setText(@NotNull TextValue textValue) {
        Intrinsics.checkParameterIsNotNull(textValue, "");

        this.textValue = textValue;
    }

    @NotNull
    public final BoolValue getAutoDisableValue() {
        return this.autoDisableValue;
    }

    public final void the(@NotNull BoolValue boolValue) {
        Intrinsics.checkParameterIsNotNull(boolValue, "");

        this.autoDisableValue = boolValue;
    }

    @NotNull
    public final BoolValue getKeepArmorValue() {
        return this.keepArmorValue;
    }

    public final void be(@NotNull BoolValue boolValue) {
        Intrinsics.checkParameterIsNotNull(boolValue, "");

        this.keepArmorValue = boolValue;
    }

    public final boolean getLmao() {
        return this.lmao;
    }

    public final void setLmao(boolean flag) {
        this.lmao = flag;
    }

    private final void autoArmor(int intValue, boolean flag) {
        int intValue2;
        int windowId;
        IPlayerControllerMP iPlayerControllerMP;
        boolean flag2;

        if (intValue == -1) {
            return;
        }
        boolean flag3 = flag2 = !(MinecraftInstance.mc.getCurrentScreen() instanceof GuiInventory);

        while (flag2) {
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player, ICPacketEntityAction.WAction.OPEN_INVENTORY));
        }

        iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        windowId = player2.getInventoryContainer().getWindowId();
        intValue2 = flag ? 1 : 0;
        if (intValue2 == 0 && intValue < 9) {
            intValue2 = intValue + 36;

        } else {
            intValue2 = intValue;
        }

        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        iPlayerControllerMP.windowClick(windowId, intValue2, 0, 1, player3);
        if (!flag2) {
            return;
        }
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        if (MinecraftInstance.mc.getThePlayer() == null) return;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        Number number = (Number) ((Value) this.health).get();
        if (!(player.getHealth() < number.floatValue())) {
            return;
        }

        if (((Boolean) ((Value) this.keepArmorValue).get()).booleanValue()) {
            for (int i = 0; i <= 3; ++i) {
                this.autoArmor(8 - (3 - i), true);
            }
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }

        Number number2 = (Number) ((Value) this.health).get();
        if (player2.getHealth() <= number2.floatValue() && !this.lmao) {
            TextValue textValue = this.textValue;
            AutoRunaway.in().field_71439_g.func_71165_d((String) ((Value) textValue).get());

            this.lmao = true;
        }
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }

        Number number3 = (Number) ((Value) this.health).get();
        if (player3.getHealth() <= number3.floatValue()
                && ((Boolean) ((Value) this.autoDisableValue).get()).booleanValue()) {
            ModuleUtils.the(KillAura.class, Speed.class, Scaffold.class, InventoryCleaner.class, ChestStealer.class);
        }
        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
        if (player4 == null) {
            Intrinsics.throwNpe();
        }

        Number number4 = (Number) ((Value) this.health).get();
        if (!(player4.getHealth() >= number4.floatValue())) {
            return;
        }

        this.lmao = false;
    }

    public AutoRunaway() {
        this.health = new FloatValue("Health", 5.0F, 0.0f, 20.0F);
        this.textValue = new TextValue("Text", "/hub");
        this.autoDisableValue = new BoolValue("AutoDisable", true);
        this.keepArmorValue = new BoolValue("KeepArmor", true);
    }

    public static final Minecraft in() {
        return MinecraftInstance.minecraft;
    }
}
