package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IKeyBinding;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.ClickWindowEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "InventoryMove",
        description = "Allows you to walk while an inventory is opened.",
        category = ModuleCategory.MOVEMENT)
public final class InventoryMove extends Module {
    private final BoolValue undetectableValue;
    @NotNull private final BoolValue aACAdditionProValue;
    private final BoolValue noMoveClicksValue;
    private final IKeyBinding[] affectedBindings;

    @NotNull
    public final BoolValue getAACAdditionProValue() {
        return this.aACAdditionProValue;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");

        this.be();
    }

    public final void be() {
        if (MinecraftInstance.classProvider.isGuiChat(MinecraftInstance.mc.getCurrentScreen())) {
            return;
        }
        if (MinecraftInstance.classProvider.isGuiIngameMenu(MinecraftInstance.mc.getCurrentScreen())) {
            return;
        }

        if (((Boolean) ((Value) this.undetectableValue).get()).booleanValue()
                && MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) return;

        IKeyBinding[] iKeyBindingArray = this.affectedBindings;
        int length = iKeyBindingArray.length;
        int index = 0;
        for (; (index < length); index++) {
            IKeyBinding iKeyBinding = iKeyBindingArray[index];
            iKeyBinding.setPressed(MinecraftInstance.mc.getGameSettings().isKeyDown(iKeyBinding));
        }
    }

    @EventTarget
    public final void onClick(@NotNull ClickWindowEvent clickWindowEvent) {
        Intrinsics.checkParameterIsNotNull(clickWindowEvent, "");

        if (!((Boolean) ((Value) this.noMoveClicksValue).get()).booleanValue()) {
            return;
        }
        if (!MovementUtils.of()) {
            return;
        }

        ((CancellableEvent) clickWindowEvent).be();
    }

    @Override
    public void onDisable() {
        int intValue = MinecraftInstance.mc.getCurrentScreen() != null ? 1 : 0;

        IKeyBinding[] iKeyBindingArray = this.affectedBindings;
        int length = iKeyBindingArray.length;
        int index = 0;
        while (true) {

            IKeyBinding iKeyBinding;

            int intValue2;
            if (index >= length) {
                return;
            }
            iKeyBinding = iKeyBindingArray[index];
            if (!(!(!MinecraftInstance.mc.getGameSettings().isKeyDown(iKeyBinding)
                            || (intValue2 = intValue) != 0)
                    && intValue2 == 0)) {
                iKeyBinding.setPressed(false);
            }
            index++;
        }
    }

    @Override
    @Nullable
    public String getTag() {
        if (!!(Boolean) ((Value) this.aACAdditionProValue).get()) return "AACAdditionPro";
        return null;
    }

    public InventoryMove() {
        this.undetectableValue = new BoolValue("Undetectable", false);
        this.aACAdditionProValue = new BoolValue("AACAdditionPro", false);
        this.noMoveClicksValue = new BoolValue("NoMoveClicks", false);

        this.affectedBindings =
                new IKeyBinding[] {
                    MinecraftInstance.mc.getGameSettings().getKeyBindForward(),
                    MinecraftInstance.mc.getGameSettings().getKeyBindBack(),
                    MinecraftInstance.mc.getGameSettings().getKeyBindRight(),
                    MinecraftInstance.mc.getGameSettings().getKeyBindLeft(),
                    MinecraftInstance.mc.getGameSettings().getKeyBindJump(),
                    MinecraftInstance.mc.getGameSettings().getKeyBindSprint()
                };
    }
}
