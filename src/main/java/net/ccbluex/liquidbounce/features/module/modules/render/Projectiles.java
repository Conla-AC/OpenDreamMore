package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.MaterialType;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.render.ITessellator;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Cylinder;

@ModuleInfo(
        name = "Projectiles",
        description = "Allows you to see where arrows will land.",
        category = ModuleCategory.RENDER)
public final class Projectiles extends Module {
    private final ListValue colorMode;
    private final IntegerValue rValue;
    private final IntegerValue gValue;
    private final IntegerValue bValue;

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        int axisOrdinal;

        byte byteValue = 3;

        Intrinsics.checkParameterIsNotNull(render3DEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            IWorldClient world = MinecraftInstance.mc.getTheWorld();
            if (world != null) {
                IItemStack itemStack = player.getHeldItem();
                if (itemStack != null) {
                    IItem item = itemStack.getItem();
                    IRenderManager renderManager = MinecraftInstance.mc.getRenderManager();
                    boolean flag = false;

                    float floatValue = 1.5F;

                    float floatValue2 = 0.99F;
                    float floatValue3;
                    float floatValue4;
                    if (!MinecraftInstance.classProvider.isItemBow(item)) {
                        if (!MinecraftInstance.classProvider.isItemFishingRod(item)) {
                            if (MinecraftInstance.classProvider.isItemPotion(item)
                                    && itemStack.isSplash()) {
                                floatValue3 = 0.05F;

                                floatValue4 = 0.25F;

                                floatValue = 0.5F;
                            } else {
                                if (!MinecraftInstance.classProvider.isItemSnowball(item)
                                        && !MinecraftInstance.classProvider.isItemEnderPearl(item)
                                        && !MinecraftInstance.classProvider.isItemEgg(item)) {
                                    return;
                                }

                                floatValue3 = 0.03F;

                                floatValue4 = 0.25F;
                            }
                        } else {

                            floatValue3 = 0.04F;

                            floatValue4 = 0.25F;

                            floatValue2 = 0.92F;
                        }
                    } else {
                        if (!player.isUsingItem()) {
                            return;
                        }

                        flag = true;

                        floatValue3 = 0.05F;

                        floatValue4 = 0.3F;
                        float itemInUseDuration = player.getItemInUseDuration();

                        float floatValue5 = itemInUseDuration / 20.0F;
                        float floatValue6 = (floatValue5 * floatValue5 + floatValue5 * 2.0F) / 3.0F;

                        if (floatValue6 < 0.1F) {
                            return;
                        }

                        if (floatValue6 > 1.0F) {
                            floatValue6 = 1.0F;
                        }

                        floatValue = floatValue6 * 3.0F;
                    }

                    float rotationYaw;
                    if (RotationUtils.the != null) {
                        rotationYaw = RotationUtils.the.the();
                    } else {
                        rotationYaw = player.getRotationYaw();
                    }

                    float floatValue7 = rotationYaw;
                    float rotationPitch;
                    if (RotationUtils.the != null) {
                        rotationPitch = RotationUtils.the.be();
                    } else {
                        rotationPitch = player.getRotationPitch();
                    }

                    float floatValue8;
                    float floatValue9;
                    float floatValue10;
                    double doubleValue;
                    double doubleValue2;
                    double doubleValue3;
                    double doubleValue4;
                    int intValue;

                    floatValue8 = rotationPitch;
                    floatValue9 = floatValue7 / 180.0F * (float) Double.longBitsToDouble(-9218230760091865630L >>> 25217 ^ 936819689L);
                    floatValue10 = floatValue8 / 180.0F * (float) Double.longBitsToDouble(-9218230760605459920L >>> 2561);
                    double doubleValue5 = renderManager.getRenderPosX();
                    float floatValue11 = (float) Math.cos(floatValue9);
                    doubleValue = doubleValue5 - floatValue11 * 0.16F;
                    doubleValue3 = renderManager.getRenderPosY() + player.getEyeHeight() - 0.10000000149011612D;
                    doubleValue5 = renderManager.getRenderPosZ();
                    floatValue11 = (float) Math.sin(floatValue9);
                    doubleValue2 = doubleValue5 - floatValue11 * 0.16F;
                    doubleValue4 = -((float) Math.sin(floatValue9)) * (float) Math.cos(floatValue10) * (!flag ? 0.4D : 1.0);
                    if (!(MinecraftInstance.classProvider.isItemPotion(item)
                            && itemStack.isSplash())) {
                        intValue = 0;
                    } else {
                        intValue = -20;
                    }

                    float floatValue12;
                    double doubleValue6;

                    floatValue12 = -((float) Math.sin((floatValue8 + intValue) / 180.0F * 3.1415927F));
                    if (!flag) {
                        doubleValue6 = 0.4D;
                    } else {
                        doubleValue6 = 1.0;
                    }

                    double doubleValue7 = floatValue12 * doubleValue6;

                    double doubleValue8 = (float) Math.cos(floatValue9) * (float) Math.cos(floatValue10) * (!flag ? 0.4D : 1.0);

                    double doubleValue9 = Math.sqrt(doubleValue4 * doubleValue4 + doubleValue7 * doubleValue7 + doubleValue8 * doubleValue8);
                    doubleValue4 /= doubleValue9;
                    doubleValue7 /= doubleValue9;
                    doubleValue8 /= doubleValue9;
                    double doubleValue10 = doubleValue4 * floatValue;
                    double doubleValue11 = doubleValue7 * floatValue;
                    double doubleValue12 = doubleValue8 * floatValue;
                    IMovingObjectPosition movingObjectPosition = (IMovingObjectPosition) null;
                    boolean flag2 = false;
                    boolean flag3 = false;
                    ITessellator tessellatorInstance = MinecraftInstance.classProvider.getTessellatorInstance();
                    IWorldRenderer worldRenderer = tessellatorInstance.getWorldRenderer();
                    GL11.glDepthMask(false);

                    RenderUtilities.the(new int[] {3042, 2848});

                    RenderUtilities.be(new int[] {2929, 3008, 3553});

                    GL11.glBlendFunc(770, 771);

                    int intValue2;

                    GL11.glHint(3154, 4354);

                    String text = (String) this.colorMode.get();

                    if (text == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    String text2 = text.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text2, "");
                    text = text2;
                    text.hashCode();

                    switch (text) {
                        case "rainbow":
                            {
                                RenderUtilities.the(ColorUtils.rainbow());
                            }
                            break;
                        case "custom":
                            {
                                int intValue3 = ((Number) this.rValue.get()).intValue();

                                intValue2 = ((Number) this.gValue.get()).intValue();

                                int intValue4 = ((Number) this.bValue.get()).intValue();

                                RenderUtilities.the(new Color(intValue3, intValue2, intValue4, 255));
                            }
                            break;
                        case "bowpower":
                            {
                                Color color = Color.RED;
                                Intrinsics.checkExpressionValueIsNotNull(Color.RED, "");
                                Color color2 = Color.GREEN;
                                Intrinsics.checkExpressionValueIsNotNull(Color.GREEN, "");

                                RenderUtilities.the(this.interpolateHSB(color, color2, floatValue / 30 * 10));
                            }
                    }

                    GL11.glLineWidth(2.0F);
                    worldRenderer.begin(byteValue, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION));

                    while (!flag2) {
                        if (!(doubleValue3 > 0.0)) {
                            break;
                        }

                        movingObjectPosition =
                                world.rayTraceBlocks(
                                        new WVec3(doubleValue, doubleValue3, doubleValue2),
                                        new WVec3(doubleValue + doubleValue10, doubleValue3 + doubleValue11, doubleValue2 + doubleValue12),
                                        false,
                                        true,
                                        false);
                        WVec3 wVec3 = new WVec3(doubleValue, doubleValue3, doubleValue2);
                        WVec3 wVec32 = new WVec3(doubleValue + doubleValue10, doubleValue3 + doubleValue11, doubleValue2 + doubleValue12);
                        if (movingObjectPosition != null) {
                            flag2 = true;

                            double xCoord = movingObjectPosition.getHitVec().getXCoord();

                            double yCoord = movingObjectPosition.getHitVec().getYCoord();
                            WVec3 hitVec = movingObjectPosition.getHitVec();
                            wVec32 = new WVec3(xCoord, yCoord, hitVec.getZCoord());
                        }

                        IAxisAlignedBB axisAlignedBB =
                                MinecraftInstance.classProvider.createAxisAlignedBB(
                                                doubleValue - floatValue4,
                                                doubleValue3 - floatValue4,
                                                doubleValue2 - floatValue4,
                                                doubleValue + floatValue4,
                                                doubleValue3 + floatValue4,
                                                doubleValue2 + floatValue4).addCoord(doubleValue10, doubleValue11, doubleValue12).expand(1.0, 1.0, 1.0);
                        double doubleValue13 = (axisAlignedBB.getMinX() - 2.0D) / 16.0D;
                        int intValue5;
                        int intValue6 = (int) Math.floor(doubleValue13);

                        int intValue7 = (int) Math.floor((axisAlignedBB.getMaxX() + 2.0D) / 16.0D);
                        double doubleValue14 = (axisAlignedBB.getMinZ() - 2.0D) / 16.0D;
                        int intValue8;
                        int intValue9 = (int) Math.floor(doubleValue14);
                        double doubleValue15 = (axisAlignedBB.getMaxZ() + 2.0D) / 16.0D;
                        int intValue10;
                        intValue5 = (int) Math.floor(doubleValue15);

                        List valueList = new ArrayList();
                        int intValue11 = intValue6;
                        intValue10 = intValue7;
                        if (intValue6 <= intValue7) {
                            while (true) {
                                int intValue12 = intValue9;
                                int intValue13 = intValue5;
                                if (intValue9 <= intValue5) {
                                    while (true) {
                                        world.getChunkFromChunkCoords(intValue11, intValue12).getEntitiesWithinAABBForEntity(player, axisAlignedBB, valueList, null);
                                        if (intValue12 == intValue13) {
                                            break;
                                        }

                                        intValue12++;
                                    }
                                }

                                if (intValue11 == intValue10) {
                                    break;
                                }

                                intValue8 = intValue11 - 63;
                                intValue11 = intValue8 + 64;
                            }
                        }

                        for (IEntity entity : (Iterable<IEntity>) valueList) {
                            if (entity.canBeCollidedWith()
                                    && !Intrinsics.areEqual(entity, player)) {
                                IMovingObjectPosition movingObjectPosition2 =
                                        entity.getEntityBoundingBox().expand(floatValue4, floatValue4, floatValue4).calculateIntercept(wVec3, wVec32);
                                if (movingObjectPosition2 != null) {
                                    flag3 = true;
                                    flag2 = true;
                                    movingObjectPosition = movingObjectPosition2;
                                }
                            }
                        }

                        doubleValue += doubleValue10;
                        doubleValue3 += doubleValue11;
                        doubleValue2 += doubleValue12;
                        IIBlockState blockState = world.getBlockState(new WBlockPos(doubleValue, doubleValue3, doubleValue2));
                        if (!Intrinsics.areEqual(blockState.getBlock().getMaterial(blockState), MinecraftInstance.classProvider.getMaterialEnum(MaterialType.WATER))) {
                            doubleValue10 *= floatValue2;
                            doubleValue7 = doubleValue11 * floatValue2;
                            doubleValue12 *= floatValue2;
                        } else {
                            long longValue = 9207159076093542661L << 5440;

                            doubleValue10 *= Double.longBitsToDouble(longValue + (2102699361L << 7360) >>> 24513);

                            doubleValue7 = doubleValue11 * Double.longBitsToDouble(-4603579539939372930L ^ 1190393016L ^ -278358027L);
                            doubleValue12 *= 0.6D;
                        }

                        doubleValue11 = doubleValue7 - floatValue3;
                        worldRenderer.pos(doubleValue - renderManager.getRenderPosX(), doubleValue3 - renderManager.getRenderPosY(), doubleValue2 - renderManager.getRenderPosZ()).endVertex();
                    }

                    tessellatorInstance.draw();
                    GL11.glPushMatrix();
                    GL11.glTranslated(doubleValue - renderManager.getRenderPosX(), doubleValue3 - renderManager.getRenderPosY(), doubleValue2 - renderManager.getRenderPosZ());
                    if (movingObjectPosition != null) {
                        IEnumFacing sideHit = movingObjectPosition.getSideHit();
                        if (sideHit == null) {
                            Intrinsics.throwNpe();
                        }

                        axisOrdinal = sideHit.getAxisOrdinal();

                        switch (axisOrdinal) {
                            case 2:
                                String text3 = "84";
                                axisOrdinal = -2118768985;
                                int intValue14 = -432294942;
                                int intValue15 = -2004330159;
                                String text4 = "1iktj0m";
                                byte byteValue2 = 32;
                                GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
                                break;
                            case 0:
                                GL11.glRotatef(90.0F, 0.0F, 0.0F, 1.0F);
                            case 1:
                        }

                        if (flag3) {

                            RenderUtilities.the(new Color(255, 0, 0, 150));
                        }
                    }

                    GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
                    Cylinder cylinder = new Cylinder();
                    cylinder.setDrawStyle(100011);

                    cylinder.draw(0.2F, 0.0F, 0.0F, 60, 1);
                    GL11.glPopMatrix();
                    GL11.glDepthMask(true);
                    RenderUtilities.recoveredMethod_449bb3d6cafe();
                    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                }
            }
        }
    }

    @Nullable
    public final Color interpolateHSB(@NotNull Color color, @NotNull Color color2, float f) {
        Intrinsics.checkParameterIsNotNull(color, "");
        Intrinsics.checkParameterIsNotNull(color2, "");

        float[] fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);

        float[] fArray2 = Color.RGBtoHSB(color2.getRed(), color2.getGreen(), color2.getBlue(), null);
        float floatValue = (fArray[2] + fArray2[2]) / 2.0F;
        float floatValue2 = (fArray[1] + fArray2[1]) / 2.0F;
        float floatValue3 = fArray[0] > fArray2[0] ? fArray[0] : fArray2[0];
        float floatValue4 = fArray[0] > fArray2[0] ? fArray2[0] : fArray[0];

        return Color.getHSBColor((floatValue3 - floatValue4) * f + floatValue4, floatValue2, floatValue);
    }

    public Projectiles() {
        String[] stringArray = new String[] {"Custom", "BowPower", "Rainbow"};

        this.colorMode = new ListValue("Color", stringArray, "Custom");
        this.rValue = new IntegerValue("R", 0, 0, 255);
        this.gValue = new IntegerValue("G", 160, 0, 255);
        this.bValue = new IntegerValue("B", 255, 0, 255);
    }
}
