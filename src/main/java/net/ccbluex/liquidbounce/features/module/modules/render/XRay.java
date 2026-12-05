package net.ccbluex.liquidbounce.features.module.modules.render;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.command.commands.XRayBlockListCommand;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "XRay",
        description = "Allows you to see ores through walls.",
        category = ModuleCategory.RENDER)
public final class XRay extends Module {
    @NotNull private final List<IBlock> xrayBlocks;

    @NotNull
    public final List getXrayBlocks() {
        return this.xrayBlocks;
    }

    @Override
    public void onToggle(boolean flag) {
        MinecraftInstance.mc.getRenderGlobal().loadRenderers();
    }

    public XRay() {
        this.xrayBlocks =
                CollectionsKt__CollectionsKt.mutableListOf(
                        new IBlock[] {
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.COAL_ORE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.IRON_ORE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.GOLD_ORE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.REDSTONE_ORE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.LAPIS_ORE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.DIAMOND_ORE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.EMERALD_ORE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.QUARTZ_ORE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.CLAY),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.GLOWSTONE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.CRAFTING_TABLE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.TORCH),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.LADDER),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.TNT),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.COAL_BLOCK),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.IRON_BLOCK),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.GOLD_BLOCK),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.DIAMOND_BLOCK),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.EMERALD_BLOCK),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.REDSTONE_BLOCK),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.LAPIS_BLOCK),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.FIRE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.MOSSY_COBBLESTONE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.MOB_SPAWNER),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.END_PORTAL_FRAME),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.ENCHANTING_TABLE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.BOOKSHELF),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.COMMAND_BLOCK),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.LAVA),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.FLOWING_LAVA),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.WATER),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.FLOWING_WATER),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.FURNACE),
                            MinecraftInstance.classProvider.getBlockEnum(BlockType.LIT_FURNACE)
                        });
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Command command = new XRayBlockListCommand(this, "xray", new String[0]);

        he2.getCommandManager().the(command);
    }
}
