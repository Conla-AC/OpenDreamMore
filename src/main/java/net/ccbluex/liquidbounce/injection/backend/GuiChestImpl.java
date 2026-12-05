package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IGuiChest;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IIInventory;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GuiChestImpl<T extends GuiChest> extends GuiContainerImpl<T>
        implements IGuiChest {
    @Override
    public int getInventoryRows() {
        return ((GuiChest) this.getWrapped()).field_147018_x;
    }

    @Override
    @Nullable
    public IIInventory getLowerChestInventory() {
        IIInventory iIInventory;
        IInventory iInventory = ((GuiChest) this.getWrapped()).field_147015_w;
        if (iInventory != null) {
            iIInventory = new IInventoryImpl(iInventory);
        } else {
            iIInventory = null;
        }
        return iIInventory;
    }

    @Override
    @Nullable
    public IContainer getInventorySlots() {
        IContainer iContainer;
        Container container = ((GuiChest) this.getWrapped()).field_147002_h;
        if (container != null) {
            iContainer = new ContainerImpl(container);
        } else {
            iContainer = null;
        }
        return iContainer;
    }

    public GuiChestImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
