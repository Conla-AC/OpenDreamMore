package net.ccbluex.liquidbounce.injection.backend;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IGuiContainer;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.ccbluex.liquidbounce.injection.implementations.IMixinGuiContainer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class GuiContainerImpl<T extends GuiContainer> extends GuiScreenImpl<T>
        implements IGuiContainer {
    @Override
    public void handleMouseClick(
            @NotNull ISlot slot, int slotNumber, int clickedButton, int clickType) {
        Intrinsics.checkParameterIsNotNull(slot, "");
        Gui wrapped = this.getWrapped();
        if (wrapped == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.implementations.IMixinGuiContainer");
        }

        IMixinGuiContainer mixinGuiContainer = (IMixinGuiContainer) wrapped;

        Slot wrapped2 = ((SlotImpl) slot).getWrapped();

        ClickType clickType2;
        switch (clickType) {
            case 0:
                clickType2 = ClickType.PICKUP;
                break;
            case 1:
                clickType2 = ClickType.QUICK_MOVE;
                break;
            case 2:
                clickType2 = ClickType.SWAP;
                break;
            case 3:
                clickType2 = ClickType.CLONE;
                break;
            case 4:
                clickType2 = ClickType.THROW;
                break;
            case 5:
                clickType2 = ClickType.QUICK_CRAFT;
                break;
            case 6:
                clickType2 = ClickType.PICKUP_ALL;
                break;
            default:
                throw new IllegalArgumentException("Invalid mode " + clickType);
        }

        mixinGuiContainer.publicHandleMouseClick(wrapped2, slotNumber, clickedButton, clickType2);
    }

    @Override
    @Nullable
    public IContainer getInventorySlots() {
        IContainer iContainer;
        Container container = ((GuiContainer) this.getWrapped()).field_147002_h;
        if (container != null) {
            iContainer = new ContainerImpl(container);
        } else {
            iContainer = null;
        }
        return iContainer;
    }

    public GuiContainerImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
