package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ModuleInfo(
        name = "BlockOverlay",
        description = "Allows you to change the design of the block overlay.",
        category = ModuleCategory.RENDER)
public final class BlockOverlay extends Module {
    private final IntegerValue rValue;
    private final IntegerValue gValue;
    private final IntegerValue bValue;
    private final BoolValue rainbowValue;
    @NotNull private final BoolValue infoValue;

    @NotNull
    public final BoolValue getInfoValue() {
        return this.infoValue;
    }

    @Nullable
    public final WBlockPos getCurrentBlock() {
        IMovingObjectPosition iMovingObjectPosition = MinecraftInstance.mc.getObjectMouseOver();
        Object value = iMovingObjectPosition;
        if (iMovingObjectPosition == null) return null;
        WBlockPos blockPos = ((IMovingObjectPosition) value).getBlockPos();
        value = blockPos;
        if (blockPos == null) return null;
        Object value2 = value;
        if (!BlockUtils.a((WBlockPos) value2)) {
            return null;
        }
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        if (iWorldClient.getWorldBorder().contains((WBlockPos) value2)) return (WBlockPos) value2;
        return null;
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Color color;
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");

        WBlockPos blockPos = this.getCurrentBlock();
        if (blockPos == null) {
            return;
        }

        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IBlock block = iWorldClient.getBlockState(blockPos).getBlock();

        float f = render3DEvent.getPartialTicks();

        if (!((Boolean) ((Value) this.rainbowValue).get()).booleanValue()) {
            Number number = (Number) ((Value) this.rValue).get();

            Number number2 = (Number) ((Value) this.gValue).get();

            Number number3 = (Number) ((Value) this.bValue).get();

            color = new Color(number.intValue(), number2.intValue(), number3.intValue(), 102);
        } else {
            color = ColorUtils.rainbow(0.4F);
        }
        Color color3 = color;
        MinecraftInstance.classProvider.getGlStateManager().enableBlend();
        MinecraftInstance.classProvider.getGlStateManager().tryBlendFuncSeparate(770, 771, 1, 0);
        RenderUtilities.the(color3);
        GL11.glLineWidth(2.0f);
        MinecraftInstance.classProvider.getGlStateManager().disableTexture2D();
        GL11.glDepthMask(false);
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        double d = player.getLastTickPosX() + (player.getPosX() - player.getLastTickPosX()) * (double) f;
        double doubleValue = player.getLastTickPosY() + (player.getPosY() - player.getLastTickPosY()) * (double) f;
        double doubleValue2 = player.getLastTickPosZ() + (player.getPosZ() - player.getLastTickPosZ()) * (double) f;
        IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient2 == null) {
            Intrinsics.throwNpe();
        }
        IWorld iWorld = iWorldClient2;
        IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient3 == null) {
            Intrinsics.throwNpe();
        }
        IAxisAlignedBB iAxisAlignedBB =
                block.getSelectedBoundingBox(iWorld, iWorldClient3.getBlockState(blockPos), blockPos).expand(0.0020000000949949026D, 0.0020000000949949026D, 0.0020000000949949026D).offset(-d, -doubleValue, -doubleValue2);
        RenderUtilities.the(iAxisAlignedBB);
        RenderUtilities.be(iAxisAlignedBB);
        GL11.glDepthMask(true);
        MinecraftInstance.classProvider.getGlStateManager().enableTexture2D();
        MinecraftInstance.classProvider.getGlStateManager().disableBlend();
        MinecraftInstance.classProvider.getGlStateManager().resetColor();
    }

    @EventTarget
    public final void onRender2D(@NotNull Render2DEvent render2DEvent) {
        int intValue;

        intValue = 2;

        Intrinsics.checkParameterIsNotNull(render2DEvent, "");

        if (((Boolean) ((Value) this.infoValue).get()).booleanValue()) {
            WBlockPos blockPos = this.getCurrentBlock();
            if (blockPos == null) {
                return;
            }

            IBlock block = BlockUtils.getBlock(blockPos);
            if (block == null) {
                return;
            }

            String text = "" + block.getLocalizedName() + " §7ID: " + BlockOverlay.and().getIdFromBlock(block);
            IMinecraft iMinecraft = MinecraftInstance.mc;
            Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "");
            IScaledResolution iScaledResolution = MinecraftInstance.classProvider.createScaledResolution(iMinecraft);
            float f = (float) (iScaledResolution.getScaledWidth() / intValue) - 2.0f;
            float floatValue = (float) (iScaledResolution.getScaledHeight() / intValue) + 5.0F;
            float floatValue2 = (float)(iScaledResolution.getScaledWidth() / intValue + FontCatalog.and.getStringWidth(text)) + 2.0f;
            float floatValue3 = (float) (iScaledResolution.getScaledHeight() / intValue) + 16.0F;

            Color color = Color.BLACK;
            Intrinsics.checkExpressionValueIsNotNull(color, "");

            int rgb = color.getRGB();
            Color color3 = Color.BLACK;
            Intrinsics.checkExpressionValueIsNotNull(color3, "");

            RenderUtilities.and(f, floatValue, floatValue2, floatValue3, 3.0F, rgb, color3.getRGB());
            MinecraftInstance.classProvider.getGlStateManager().resetColor();
            float floatValue4 = (float) iScaledResolution.getScaledWidth() / 2.0f;
            float floatValue5 = (float) iScaledResolution.getScaledHeight() / 2.0f + 7.0F;
            Color color5 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color5, "");

            FontCatalog.and.drawString(text, floatValue4, floatValue5, color5.getRGB(), false);
        }
    }

    public BlockOverlay() {
        this.rValue = new IntegerValue("R", 68, 0, 255);
        this.gValue = new IntegerValue("G", 117, 0, 255);
        this.bValue = new IntegerValue("B", 255, 0, 255);
        this.rainbowValue = new BoolValue("Rainbow", false);
        this.infoValue = new BoolValue("Info", false);
    }

    public static final IExtractedFunctions and() {
        return MinecraftInstance.functions;
    }
}
