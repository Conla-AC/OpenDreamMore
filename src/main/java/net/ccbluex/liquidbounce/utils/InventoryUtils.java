package net.ccbluex.liquidbounce.utils;

import java.util.Arrays;
import java.util.List;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.ClickWindowEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;

public final class InventoryUtils extends MinecraftInstance implements Listenable {
    public static final Stopwatch the;
    public static final List<IBlock> be;

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public static int the(int intValue, int intValue2, IItem iItem) {
        IItemStack iItemStack;

        int intValue3 = intValue;
        boolean flag = true;
        do {
            if (!flag || (flag = false) || !true) {
                ++intValue3;
            }
            if (intValue3 >= intValue2) {
                return -1;
            }
            iItemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue3).getStack();
        } while (iItemStack == null || !iItemStack.getItem().equals(iItem));
        return intValue3;
    }

    public static boolean the(IItemBlock iItemBlock) {
        IBlock block = iItemBlock.getBlock();
        if (be.contains(block)) return true;
        return !block.isFullCube(block.getDefaultState());
    }

    public static boolean the() {
        int intValue = 36;
        for (; (intValue < 45); intValue++) {
            if (MinecraftInstance.mc.getThePlayer().getInventory().getStackInSlot(intValue)
                    == null) {
                return true;
            }
        }
        return false;
    }

    public static int be() {
        for (int intValue = 36; intValue < 45; intValue++) {
            IItemStack itemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getStack();
            if (itemStack != null
                    && MinecraftInstance.classProvider.isItemBlock(itemStack.getItem())
                    && itemStack.getStackSize() > 0) {
                IBlock block = itemStack.getItem().asItemBlock().getBlock();
                if (block.isFullCube(block.getDefaultState())
                        && !be.contains(block)
                        && !MinecraftInstance.classProvider.isBlockBush(block)) {
                    return intValue;
                }
            }
        }

        int intValue2 = 36;

        while (true) {
            if (intValue2 >= 45) {
                return -1;
            }

            IItemStack itemStack2 = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue2).getStack();
            if (itemStack2 != null
                    && MinecraftInstance.classProvider.isItemBlock(itemStack2.getItem())
                    && itemStack2.getStackSize() > 0) {
                IBlock block2 = itemStack2.getItem().asItemBlock().getBlock();
                if (!be.contains(block2) && !MinecraftInstance.classProvider.isBlockBush(block2)) {
                    return intValue2;
                }
            }

            intValue2++;
        }
    }

    @EventTarget
    public void onClick(ClickWindowEvent clickWindowEvent) {
        the.the();
    }

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isCPacketPlayerBlockPlacement(iPacket)) {
            return;
        }

        the.the();
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    static {
        the = new Stopwatch();
        IBlock[] iBlockArray =
                new IBlock[] {
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.CHEST),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.ENDER_CHEST),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.TRAPPED_CHEST),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.ANVIL),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.SAND),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.WEB),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.TORCH),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.CRAFTING_TABLE),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.FURNACE),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.WATERLILY),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.DISPENSER),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.STONE_PRESSURE_PLATE),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.WODDEN_PRESSURE_PLATE),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.NOTEBLOCK),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.DROPPER),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.TNT),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.STANDING_BANNER),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.WALL_BANNER),
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.REDSTONE_TORCH)
                };

        be = Arrays.asList(iBlockArray);
    }
}
