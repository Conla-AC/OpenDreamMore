package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ClickGuiIntegerValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "BlockESP",
        description = "Allows you to see a selected block through walls.",
        category = ModuleCategory.RENDER)
public final class BlockESP extends Module {
    private final ListValue modeValue;
    private final ClickGuiIntegerValue blockValue;
    private final IntegerValue radiusValue;
    private final IntegerValue rValue;
    private final IntegerValue gValue;
    private final IntegerValue bValue;
    private final BoolValue rainbowValue;
    private final Stopwatch have;
    private final List<WBlockPos> posList;
    private Thread thread;

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        if (!this.have.the(1000L)) {
            return;
        }

        if (this.thread != null) {
            Thread thread2;

            Thread thread3 = this.thread;
            if (thread3 == null) {
                Intrinsics.throwNpe();
            }
            if ((thread2 = thread3).isAlive()) {
                return;
            }
        }

        int intValue = ((Number) ((Value) this.radiusValue).get()).intValue();

        Number number2 = (Number) ((Value) this.blockValue).get();
        IBlock block = BlockESP.the().getBlockById(number2.intValue());
        if (block == null) return;
        if (Intrinsics.areEqual(block, MinecraftInstance.classProvider.getBlockEnum(BlockType.AIR)))
            return;

        this.thread = new Thread((Runnable) new BlockEspScanTask(this, intValue, block), "BlockESP-BlockFinder");

        Thread thread5 = this.thread;
        if (thread5 == null) {
            Intrinsics.throwNpe();
        }

        thread5.start();
    }

    @EventTarget
    public final void onRender3D(@Nullable Render3DEvent render3DEvent) {
        List posList = this.posList;

        synchronized (posList) {
            Color color;

            boolean rainbow = (Boolean) this.rainbowValue.get();
            if (!rainbow) {
                int intValue = ((Number) this.rValue.get()).intValue();

                int intValue2 = ((Number) this.gValue.get()).intValue();

                Number number = (Number) this.bValue.get();
                color = new Color(intValue, intValue2, number.intValue());
            } else {
                color = ColorUtils.rainbow();
            }

            Color color2 = color;

            for (WBlockPos blockPos : this.posList) {
                String mode = (String) this.modeValue.get();

                if (mode == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }

                String text = mode.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(text, "");
                mode = text;
                int intValue3 = mode.hashCode();
                int rgb = -364983913;

                switch (intValue3) {
                    case 1650:
                        boolean flag = mode.equals("2d");
                        boolean flag2 = false;
                        if (flag) {

                            rgb = color2.getRGB();
                            Color color3 = Color.BLACK;
                            Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "");

                            RenderUtilities.the(blockPos, rgb, color3.getRGB());
                        }
                        break;
                    case 97739:
                        boolean flag3 = mode.equals("box");
                        boolean flag4 = false;
                        if (flag3) {
                            RenderUtilities.the(blockPos, color2, true);
                        }
                }
            }

            Unit unit = Unit.INSTANCE;
        }
    }

    @Override
    @NotNull
    public String getTag() {
        if (((Number) ((Value) this.blockValue).get()).intValue() == 26) {
            return "Bed";
        }

        return BlockUtils.getBlockName(((Number) ((Value) this.blockValue).get()).intValue());
    }

    public BlockESP() {
        this.modeValue = new ListValue("Mode", new String[] {"Box", "2D"}, "Box");
        this.blockValue = new ClickGuiIntegerValue("Block", 168);
        this.radiusValue = new IntegerValue("Radius", 40, 5, 120);
        this.rValue = new IntegerValue("R", 255, 0, 255);
        this.gValue = new IntegerValue("G", 179, 0, 255);
        this.bValue = new IntegerValue("B", 72, 0, 255);
        this.rainbowValue = new BoolValue("Rainbow", false);
        this.have = new Stopwatch();
        this.posList = new ArrayList();
    }

    public static final IExtractedFunctions the() {
        return MinecraftInstance.functions;
    }

    public static final Stopwatch the(BlockESP blockESP) {
        return blockESP.have;
    }

    public static final List be(BlockESP blockESP) {
        return blockESP.posList;
    }
}
