package net.ccbluex.liquidbounce.api.minecraft.client;

import java.io.File;
import net.ccbluex.liquidbounce.api.minecraft.IParticleManager;
import net.ccbluex.liquidbounce.api.minecraft.client.audio.ISoundHandler;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IServerData;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.client.render.entity.IRenderItem;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.ITextureManager;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.IEntityRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.IRenderGlobal;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IGameSettings;
import net.ccbluex.liquidbounce.api.minecraft.client.shader.IFramebuffer;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.ISession;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.minecraft.network.play.INetHandlerPlayClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IMinecraft {
    @NotNull
    public IFramebuffer getFramebuffer();

    public boolean isFullScreen();

    @NotNull
    public File getDataDir();

    public int getDebugFPS();

    @NotNull
    public IRenderGlobal getRenderGlobal();

    @NotNull
    public IRenderItem getRenderItem();

    public int getDisplayWidth();

    public int getDisplayHeight();

    @NotNull
    public IEntityRenderer getEntityRenderer();

    public int getRightClickDelayTimer();

    public void setRightClickDelayTimer(int intValue);

    @NotNull
    public ISession getSession();

    public void setSession(@NotNull ISession session);

    @NotNull
    public ISoundHandler getSoundHandler();

    @Nullable
    public IMovingObjectPosition getObjectMouseOver();

    @NotNull
    public ITimer getTimer();

    @NotNull
    public IRenderManager getRenderManager();

    @NotNull
    public IPlayerControllerMP getPlayerController();

    @Nullable
    public IGuiScreen getCurrentScreen();

    @Nullable
    public IEntity getRenderViewEntity();

    public void setRenderViewEntity(@Nullable IEntity entity);

    @NotNull
    public IINetHandlerPlayClient getNetHandler();

    @NotNull
    public INetHandlerPlayClient getNetHandler2();

    @Nullable
    public IWorldClient getTheWorld();

    @Nullable
    public IEntityPlayerSP getThePlayer();

    @NotNull
    public ITextureManager getTextureManager();

    public boolean isIntegratedServerRunning();

    @Nullable
    public IServerData getCurrentServerData();

    @NotNull
    public IGameSettings getGameSettings();

    @NotNull
    public IFontRenderer getFontRendererObj();

    @NotNull
    public IParticleManager getEffectRenderer();

    public void displayGuiScreen(@Nullable IGuiScreen guiScreen);

    public void rightClickMouse();

    public void shutdown();

    public void toggleFullscreen();
}
