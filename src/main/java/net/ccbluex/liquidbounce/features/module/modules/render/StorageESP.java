package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.world.ChestAura;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.StencilUtils;
import net.ccbluex.liquidbounce.utils.render.shader.FramebufferShader;
import net.ccbluex.liquidbounce.utils.render.shader.GlowShader;
import net.ccbluex.liquidbounce.utils.render.shader.OutlineShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(
        name = "StorageESP",
        description = "Allows you to see chests, dispensers, etc. through walls.",
        category = ModuleCategory.RENDER)
public final class StorageESP extends Module {
    private final ListValue modeValue;
    private final BoolValue chestValue;
    private final BoolValue enderChestValue;
    private final BoolValue furnaceValue;
    private final BoolValue dispenserValue;
    private final BoolValue hopperValue;
    private final BoolValue shulkerBoxValue;

    @EventTarget
    public final void onRender3D(@NotNull final Render3DEvent value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        try {
            final String s = (String) this.modeValue.get();
            if (StringsKt__StringsJVMKt.equals(s, "outline", true)) {
                ClientUtils.be();
                StencilUtils.of();
            }
            final float gammaSetting = MinecraftInstance.mc.getGameSettings().getGammaSetting();
            MinecraftInstance.mc.getGameSettings().setGammaSetting(100000.0F);
            final IWorldClient theWorld = MinecraftInstance.mc.getTheWorld();
            if (theWorld == null) {
                Intrinsics.throwNpe();
            }
            for (final ITileEntity tileEntity : theWorld.getLoadedTileEntityList()) {
                Color color2 = null;
                Color color = null;

                if (this.chestValue.get()
                        && MinecraftInstance.classProvider.isTileEntityChest(tileEntity)
                        && !ChestAura.the.getClickedBlocks().contains(tileEntity.getPos())) {
                    color = color2 = new Color(0, 66, 255);

                } else {
                    if (this.enderChestValue.get()
                            && MinecraftInstance.classProvider.isTileEntityEnderChest(tileEntity)
                            && !ChestAura.the.getClickedBlocks().contains(tileEntity.getPos())) {
                        color = color2 = Color.MAGENTA;

                    } else {
                        if (this.furnaceValue.get()
                                && MinecraftInstance.classProvider.isTileEntityFurnace(tileEntity)) {
                            color = color2 = Color.BLACK;

                        } else {
                            if (this.dispenserValue.get()
                                    && MinecraftInstance.classProvider.isTileEntityDispenser(tileEntity)) {
                                color = color2 = Color.BLACK;

                            } else {
                                if ((boolean) this.hopperValue.get()
                                        && MinecraftInstance.classProvider.isTileEntityHopper(tileEntity)) {

                                    color = color2 = Color.GRAY;

                                } else {
                                    if (this.shulkerBoxValue.get()
                                            && MinecraftInstance.classProvider.isTileEntityShulkerBox(tileEntity)) {
                                        color = color2 = new Color(110, 77, 110).brighter();

                                    } else {
                                        color = color2 = null;
                                    }
                                }
                            }
                        }
                    }
                }

                if (color2 != null) {
                    final Color color3 = color;
                    if (!MinecraftInstance.classProvider.isTileEntityChest(tileEntity)
                            && !MinecraftInstance.classProvider.isTileEntityChest(tileEntity)) {
                        RenderUtilities.the(tileEntity.getPos(), color3, !StringsKt__StringsJVMKt.equals(s, "otherbox", true));
                        continue;
                    }

                    if (s == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    final String lowerCase = s.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "");

                    switch (lowerCase) {
                        case "2d":
                            {
                                {
                                    final WBlockPos pos = tileEntity.getPos();
                                    final int rgb = color3.getRGB();
                                    final Color black = Color.BLACK;
                                    Intrinsics.checkExpressionValueIsNotNull(black, "");
                                    RenderUtilities.the(pos, rgb, black.getRGB());
                                    continue;
                                }
                            }
                        case "outline":
                            {
                                RenderUtilities.the(color3);
                                StencilUtils.the(3.0F);
                                the().renderTileEntity(tileEntity, value.getPartialTicks(), -1);
                                StencilUtils.the();
                                the().renderTileEntity(tileEntity, value.getPartialTicks(), -1);
                                StencilUtils.be();
                                the().renderTileEntity(tileEntity, value.getPartialTicks(), -1);
                                StencilUtils.the(color3);
                                the().renderTileEntity(tileEntity, value.getPartialTicks(), -1);
                                StencilUtils.and();
                                StencilUtils.be(Color.WHITE);
                                continue;
                            }
                        case "wireframe":
                            {
                                GL11.glPushMatrix();
                                GL11.glPushAttrib(1048575);
                                GL11.glPolygonMode(1032, 6913);
                                GL11.glDisable(3553);
                                GL11.glDisable(2896);
                                GL11.glDisable(2929);
                                GL11.glEnable(2848);
                                GL11.glEnable(3042);
                                GL11.glBlendFunc(770, 771);
                                the().renderTileEntity(tileEntity, value.getPartialTicks(), -1);
                                RenderUtilities.the(color3);
                                GL11.glLineWidth(1.5F);
                                the().renderTileEntity(tileEntity, value.getPartialTicks(), -1);
                                GL11.glPopAttrib();
                                GL11.glPopMatrix();
                                continue;
                            }
                        case "otherbox":
                            {
                                break;
                            }
                        case "box":
                            {
                                break;
                            }
                        default:
                            {
                                // Preserve unequal strings that collide with an original hash
                                // bucket.
                                if (lowerCase.hashCode() == 1650
                                        || lowerCase.hashCode() == -1171135301) {

                                    continue;
                                }
                                if (lowerCase.hashCode() == -1106245566) {

                                    continue;
                                }
                                if (lowerCase.hashCode() == -941784056) {

                                    continue;
                                }
                                if (lowerCase.hashCode() == 97739) {

                                    continue;
                                }
                                break;
                            }
                    }
                    RenderUtilities.the(tileEntity.getPos(), color3, !StringsKt__StringsJVMKt.equals(s, "otherbox", true));
                }
            }
            final IWorldClient entityWorld = MinecraftInstance.mc.getTheWorld();
            if (entityWorld == null) Intrinsics.throwNpe();
            for (IEntity entity : entityWorld.getLoadedEntityList()) {
                if (!MinecraftInstance.classProvider.isEntityMinecartChest(entity)) continue;
                if (s == null)
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                final String entityMode = s.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(entityMode, "");
                switch (entityMode) {
                    case "2d":
                        {
                            final WBlockPos position = entity.getPosition();
                            final int entityColor = new Color(0, 66, 255).getRGB();
                            final Color black = Color.BLACK;
                            Intrinsics.checkExpressionValueIsNotNull(black, "");
                            RenderUtilities.the(position, entityColor, black.getRGB());
                            break;
                        }
                    case "outline":
                        {
                            final boolean shadows = MinecraftInstance.mc.getGameSettings().getEntityShadows();
                            MinecraftInstance.mc.getGameSettings().setEntityShadows(false);
                            RenderUtilities.the(new Color(0, 66, 255));
                            StencilUtils.the(3.0F);
                            MinecraftInstance.mc.getRenderManager().renderEntityStatic(entity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                            StencilUtils.the();
                            MinecraftInstance.mc.getRenderManager().renderEntityStatic(entity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                            StencilUtils.be();
                            MinecraftInstance.mc.getRenderManager().renderEntityStatic(entity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                            StencilUtils.the(new Color(0, 66, 255));
                            MinecraftInstance.mc.getRenderManager().renderEntityStatic(entity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                            StencilUtils.and();
                            StencilUtils.be(Color.WHITE);
                            MinecraftInstance.mc.getGameSettings().setEntityShadows(shadows);
                            break;
                        }
                    case "wireframe":
                        {
                            final boolean shadows = MinecraftInstance.mc.getGameSettings().getEntityShadows();
                            MinecraftInstance.mc.getGameSettings().setEntityShadows(false);
                            GL11.glPushMatrix();
                            GL11.glPushAttrib(1048575);
                            GL11.glPolygonMode(1032, 6913);
                            GL11.glDisable(3553);
                            GL11.glDisable(2896);
                            GL11.glDisable(2929);
                            GL11.glEnable(2848);
                            GL11.glEnable(3042);
                            GL11.glBlendFunc(770, 771);
                            RenderUtilities.the(new Color(0, 66, 255));
                            MinecraftInstance.mc.getRenderManager().renderEntityStatic(entity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                            RenderUtilities.the(new Color(0, 66, 255));
                            GL11.glLineWidth(1.5F);
                            MinecraftInstance.mc.getRenderManager().renderEntityStatic(entity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                            GL11.glPopAttrib();
                            GL11.glPopMatrix();
                            MinecraftInstance.mc.getGameSettings().setEntityShadows(shadows);
                            break;
                        }
                    case "box":
                    case "otherbox":
                        RenderUtilities.the(entity, new Color(0, 66, 255), !StringsKt__StringsJVMKt.equals(s, "otherbox", true));
                        break;
                    default:
                        break;
                }
            }
            RenderUtilities.the(new Color(255, 255, 255, 255));
            MinecraftInstance.mc.getGameSettings().setGammaSetting(gammaSetting);
        } catch (Exception ignored) {
        }
    }

    @EventTarget
    public final void onRender2D(@NotNull Render2DEvent render2DEvent) {

        Intrinsics.checkParameterIsNotNull(render2DEvent, "");

        String mode = (String) this.modeValue.get();
        FramebufferShader framebufferShader =
                !StringsKt__StringsJVMKt.equals(mode, "shaderoutline", true)
                        ? (!StringsKt__StringsJVMKt.equals(mode, "shaderglow", true)
                                ? null
                                : GlowShader.to)
                        : OutlineShader.to;
        if (framebufferShader != null) {
            framebufferShader.the(render2DEvent.getPartialTicks());

            try {
                IRenderManager renderManager = MinecraftInstance.mc.getRenderManager();
                IWorldClient world = MinecraftInstance.mc.getTheWorld();
                if (world == null) {
                    Intrinsics.throwNpe();
                }
                Iterator iterator = world.getLoadedTileEntityList().iterator();
                while (iterator.hasNext()) {
                    ITileEntity tileEntity = (ITileEntity) iterator.next();
                    if (!MinecraftInstance.classProvider.isTileEntityChest(tileEntity)
                            || ChestAura.the.getClickedBlocks().contains(tileEntity.getPos())) {
                        continue;
                    }
                    IRenderManager renderer = MinecraftInstance.mc.getRenderManager();
                    double x = tileEntity.getPos().getX() - renderManager.getRenderPosX();
                    double y = tileEntity.getPos().getY() - renderManager.getRenderPosY();
                    renderer.renderEntityAt(tileEntity, x, y, tileEntity.getPos().getZ() - renderManager.getRenderPosZ(), render2DEvent.getPartialTicks());
                }
                IWorldClient entityWorld = MinecraftInstance.mc.getTheWorld();
                if (entityWorld == null) {
                    Intrinsics.throwNpe();
                }
                iterator = entityWorld.getLoadedEntityList().iterator();
                while (iterator.hasNext()) {
                    IEntity entity = (IEntity) iterator.next();
                    if (MinecraftInstance.classProvider.isEntityMinecartChest(entity)) {
                        renderManager.renderEntityStatic(entity, render2DEvent.getPartialTicks(), true);
                    }
                }
            } catch (Exception failure) {
                ClientUtils.getLogger().error("An error occurred while rendering all storages for shader esp", failure);
            }

            Color color = new Color(0, 66, 255);
            float floatValue;
            if (!StringsKt__StringsJVMKt.equals(mode, "shaderglow", true)) {
                floatValue = 1.5F;
            } else {
                floatValue = 2.5F;
            }

            framebufferShader.the(color, floatValue, 1.0F);
        }
    }

    public StorageESP() {
        String[] stringArray = new String[] { "Box", "OtherBox", "Outline", "ShaderOutline", "ShaderGlow", "2D", "WireFrame" };

        this.modeValue = new ListValue("Mode", stringArray, "Outline");
        this.chestValue = new BoolValue("Chest", true);
        this.enderChestValue = new BoolValue("EnderChest", true);
        this.furnaceValue = new BoolValue("Furnace", true);
        this.dispenserValue = new BoolValue("Dispenser", true);
        this.hopperValue = new BoolValue("Hopper", true);
        this.shulkerBoxValue = new BoolValue("ShulkerBox", true);
    }

    public static final IExtractedFunctions the() {
        return MinecraftInstance.functions;
    }
}
