package net.ccbluex.liquidbounce.injection.forge.mixins.block;

import java.util.Objects;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.movement.FastClimb;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {BlockLadder.class})
public abstract class MixinBlockLadder extends MixinBlock {
    @Shadow @Final public static PropertyDirection field_176382_a;
    @Shadow @Final protected static AxisAlignedBB field_185690_e;
    @Shadow @Final protected static AxisAlignedBB field_185689_d;
    @Shadow @Final protected static AxisAlignedBB field_185688_c;
    @Shadow @Final protected static AxisAlignedBB field_185687_b;

    @Overwrite
    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source2, BlockPos pos) {
        if (state.func_177230_c() instanceof BlockLadder) {
            FastClimb fastClimb = (FastClimb) LiquidBounce.moduleManager.requireModule(FastClimb.class);

            if (Objects.requireNonNull(fastClimb).getState()
                    && ((String) fastClimb.getModeValue().get()).equalsIgnoreCase("AAC3.0.0")) {
                switch (state.func_177229_b(field_176382_a)) {
                    case NORTH:
                        {
                            return new AxisAlignedBB(0.0, 0.0, 0.00999999f, 1.0, 1.0, 1.0);
                        }
                    case SOUTH:
                        {
                            return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.99f);
                        }
                    case WEST:
                        {
                            return new AxisAlignedBB(0.00999999f, 0.0, 0.0, 1.0, 1.0, 1.0);
                        }
                }
                return new AxisAlignedBB(0.0, 0.0, 0.0, 0.99f, 1.0, 1.0);
            }
        }
        switch (state.func_177229_b(field_176382_a)) {
            case NORTH:
                {
                    return field_185690_e;
                }
            case SOUTH:
                {
                    return field_185689_d;
                }
            case WEST:
                {
                    return field_185688_c;
                }
        }
        return field_185687_b;
    }
}
