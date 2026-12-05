package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.misc.AntiBot;
import net.ccbluex.liquidbounce.ui.font.AwtGlyphFontRenderer;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(
        name = "NameTags",
        description = "Changes the scale of the nametags so you can always read them.",
        category = ModuleCategory.RENDER)
public final class NameTags extends Module {
    private final BoolValue healthValue;
    private final BoolValue pingValue;
    private final BoolValue distanceValue;
    private final BoolValue armorValue;
    private final BoolValue clearNamesValue;
    private final FontValue fontValue;
    private final BoolValue borderValue;
    private final FloatValue scaleValue;

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");
        GL11.glPushAttrib(8192);
        GL11.glPushMatrix();
        GL11.glDisable(2896);
        GL11.glDisable(2929);
        GL11.glEnable(2848);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        Iterator iterator2 = iWorldClient.getLoadedEntityList().iterator();
        while (true) {
            String unformattedText;
            IEntityLivingBase entity;
            IEntity iEntity;
            if (!iterator2.hasNext()) {
                GL11.glPopMatrix();
                GL11.glPopAttrib();
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
            iEntity = (IEntity) iterator2.next();
            if ((EntityTargetingUtils.the(iEntity, false))) {
                entity = iEntity.asEntityLivingBase();
                if (!(((Boolean) ((Value) this.clearNamesValue).get()).booleanValue())) {
                    IIChatComponent iIChatComponent3 = iEntity.getDisplayName();
                    if ((iIChatComponent3 != null)) {

                        unformattedText = iIChatComponent3.getUnformattedText();

                        this.renderNameTag(entity, unformattedText);
                    } else {
                        continue;
                    }
                } else {
                    IIChatComponent iIChatComponent2 = iEntity.getDisplayName();
                    unformattedText = ColorUtils.the(iIChatComponent2 != null ? iIChatComponent2.getUnformattedText() : null);
                    if ((unformattedText == null)) {
                        continue;
                    } else {
                        this.renderNameTag(entity, unformattedText);
                    }
                }
            } else {
                continue;
            }
        }
    }

    private final void renderNameTag(IEntityLivingBase entityLivingBase, String text) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            IFontRenderer font = (IFontRenderer) this.fontValue.get();
            boolean bot = AntiBot.isBot(entityLivingBase);
            String text2 = !bot ? (!entityLivingBase.isInvisible() ? (!entityLivingBase.isSneaking() ? "§7" : "§4") : "§6") : "§3";
            int intValue = MinecraftInstance.classProvider.isEntityPlayer(entityLivingBase) ? EntityTargetingUtils.the(entityLivingBase.asEntityPlayer()) : 0;

            Boolean distance = (Boolean) this.distanceValue.get();
            String text3;
            if (!distance) {
                text3 = "";
            } else {
                text3 = "§7" + MathKt__MathJVMKt.roundToInt(player.getDistanceToEntity(entityLivingBase)) + "m ";
            }

            String text4 = text3;

            Boolean ping = (Boolean) this.pingValue.get();
            String text5;
            if (ping && MinecraftInstance.classProvider.isEntityPlayer(entityLivingBase)) {
                StringBuilder textBuilder = new StringBuilder();

                String text6;
                if (intValue > 200) {
                    text6 = "§c";
                } else {
                    text6 = intValue > 100 ? "§e" : "§a";
                }

                text5 = textBuilder.append(text6).append(intValue).append("ms §7").toString();
            } else {
                text5 = "";
            }

            String text7 = text5;

            Boolean health = (Boolean) this.healthValue.get();
            String text8;
            if (health) {
                text8 = "§7§c " + (int) entityLivingBase.getHealth() + " HP";
            } else {
                text8 = "";
            }

            String text9;
            String text10;

            text9 = text8;
            if (!bot) {
                text10 = "";
            } else {
                text10 = " §c§lBot";
            }

            String text11 = text10;
            String text12 = "" + text4 + text7 + text2 + text + text9 + text11;
            GL11.glPushMatrix();
            ITimer timer = MinecraftInstance.mc.getTimer();
            IRenderManager renderManager = MinecraftInstance.mc.getRenderManager();
            GL11.glTranslated(
                    entityLivingBase.getLastTickPosX()
                            + (entityLivingBase.getPosX() - entityLivingBase.getLastTickPosX())
                                    * timer.getRenderPartialTicks()
                            - renderManager.getRenderPosX(),
                    entityLivingBase.getLastTickPosY()
                            + (entityLivingBase.getPosY() - entityLivingBase.getLastTickPosY())
                                    * timer.getRenderPartialTicks()
                            - renderManager.getRenderPosY()
                            + entityLivingBase.getEyeHeight()
                            + 0.55D,
                    entityLivingBase.getLastTickPosZ()
                            + (entityLivingBase.getPosZ() - entityLivingBase.getLastTickPosZ())
                                    * timer.getRenderPartialTicks()
                            - renderManager.getRenderPosZ());
            GL11.glRotatef(-MinecraftInstance.mc.getRenderManager().getPlayerViewY(), 0.0F, 1.0F, 0.0F);
            GL11.glRotatef(MinecraftInstance.mc.getRenderManager().getPlayerViewX(), 1.0F, 0.0F, 0.0F);
            float distanceToEntity = player.getDistanceToEntity(entityLivingBase);

            int intValue2;
            float floatValue = distanceToEntity * 0.25F;
            if (floatValue < 1.0F) {
                floatValue = 1.0F;
            }

            float floatValue2 = floatValue / 100.0F * ((Number) this.scaleValue.get()).floatValue();
            GL11.glScalef(-floatValue2, -floatValue2, floatValue2);

            AwtGlyphFontRenderer.the.the(true);
            float stringWidth = font.getStringWidth(text12);

            float floatValue3 = stringWidth * 0.5F;

            GL11.glDisable(3553);

            GL11.glEnable(3042);

            if (!(Boolean) this.borderValue.get()) {
                float floatValue4 = -floatValue3 - 2.0F;
                float floatValue5 = -2.0F;

                float floatValue6 = floatValue3 + 4.0F;
                float fontHeight = font.getFontHeight() + 2.0F;

                intValue2 = Integer.MIN_VALUE;

                RenderUtilities.a(floatValue4, floatValue5, floatValue6, fontHeight, Integer.MIN_VALUE);
            } else {

                RenderUtilities.of(-floatValue3 - 2.0F, -2.0F, floatValue3 + 4.0F, font.getFontHeight() + 2.0F, 2.0F, new Color(255, 255, 255, 90).getRGB(), Integer.MIN_VALUE);
            }

            GL11.glEnable(3553);
            float floatValue7 = 1.0F + -floatValue3;
            float floatValue8;
            if (!Intrinsics.areEqual(font, FontCatalog.the)) {
                floatValue8 = 1.5F;
            } else {
                floatValue8 = 1.0F;
            }

            font.drawString(text12, floatValue7, floatValue8, 16777215, true);

            AwtGlyphFontRenderer.the.the(false);

            if ((Boolean) this.armorValue.get()
                    && MinecraftInstance.classProvider.isEntityPlayer(entityLivingBase)) {
                MinecraftInstance.mc.getRenderItem().setZLevel(-147.0F);

                int[] intValueArray = new int[] {0, 1, 0, 0, 0, 0};

                intValueArray[2] = 2;

                intValueArray[3] = 3;

                intValueArray[4] = 5;
                intValueArray[5] = 4;

                for (int intValue3 : intValueArray) {
                    IItemStack itemStack = entityLivingBase.getEquipmentInSlot(intValue3);
                    if (itemStack != null) {
                        MinecraftInstance.mc.getRenderItem().renderItemAndEffectIntoGUI(itemStack, -50 + intValue3 * 20, -22);
                    }
                }

                GlStateManager.func_179141_d();
                GlStateManager.func_179084_k();
                GlStateManager.func_179098_w();
            }

            GL11.glPopMatrix();
        }
    }

    public NameTags() {
        this.healthValue = new BoolValue("Health", true);
        this.pingValue = new BoolValue("Ping", true);
        this.distanceValue = new BoolValue("Distance", false);
        this.armorValue = new BoolValue("Armor", true);
        this.clearNamesValue = new BoolValue("ClearNames", false);
        IFontRenderer iFontRenderer = FontCatalog.and;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");
        this.fontValue = new FontValue("Font", iFontRenderer);
        this.borderValue = new BoolValue("Border", true);
        this.scaleValue = new FloatValue("Scale", 1.0f, 1.0f, 4.0F);
    }
}
