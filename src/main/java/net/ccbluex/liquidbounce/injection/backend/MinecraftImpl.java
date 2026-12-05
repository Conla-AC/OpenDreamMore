package net.ccbluex.liquidbounce.injection.backend;

import java.io.File;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.IParticleManager;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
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
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.Session;
import net.minecraft.util.Timer;
import net.minecraft.util.math.RayTraceResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftImpl implements IMinecraft {
    @NotNull private final Minecraft wrapped;

    @Override
    @NotNull
    public IFramebuffer getFramebuffer() {
        Framebuffer framebuffer = this.wrapped.func_147110_a();
        Intrinsics.checkExpressionValueIsNotNull(framebuffer, "");

        return new FramebufferImpl(framebuffer);
    }

    @Override
    public boolean isFullScreen() {
        return this.wrapped.func_71372_G();
    }

    @Override
    @NotNull
    public File getDataDir() {
        File file = this.wrapped.field_71412_D;
        Intrinsics.checkExpressionValueIsNotNull(file, "");
        return file;
    }

    @Override
    public int getDebugFPS() {
        return Minecraft.func_175610_ah();
    }

    @Override
    @NotNull
    public IRenderGlobal getRenderGlobal() {
        RenderGlobal renderGlobal = this.wrapped.field_71438_f;
        Intrinsics.checkExpressionValueIsNotNull(renderGlobal, "");

        return new RenderGlobalImpl(renderGlobal);
    }

    @Override
    @NotNull
    public IRenderItem getRenderItem() {
        RenderItem renderItem = this.wrapped.func_175599_af();
        Intrinsics.checkExpressionValueIsNotNull(renderItem, "");

        return new RenderItemImpl(renderItem);
    }

    @Override
    public int getDisplayWidth() {
        return this.wrapped.field_71443_c;
    }

    @Override
    public int getDisplayHeight() {
        return this.wrapped.field_71440_d;
    }

    @Override
    @NotNull
    public IEntityRenderer getEntityRenderer() {
        EntityRenderer entityRenderer = this.wrapped.field_71460_t;
        Intrinsics.checkExpressionValueIsNotNull(entityRenderer, "");

        return new EntityRendererImpl(entityRenderer);
    }

    @Override
    public int getRightClickDelayTimer() {
        return this.wrapped.field_71467_ac;
    }

    @Override
    public void setRightClickDelayTimer(int value2) {
        this.wrapped.field_71467_ac = value2;
    }

    @Override
    @NotNull
    public ISession getSession() {
        Session session = this.wrapped.field_71449_j;
        Intrinsics.checkExpressionValueIsNotNull(session, "");

        return new SessionImpl(session);
    }

    @Override
    public void setSession(@NotNull ISession value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        Minecraft wrapped = this.wrapped;

        Session wrapped2 = ((SessionImpl) value).getWrapped();
        wrapped.field_71449_j = wrapped2;
    }

    @Override
    @NotNull
    public ISoundHandler getSoundHandler() {
        SoundHandler soundHandler = this.wrapped.func_147118_V();
        Intrinsics.checkExpressionValueIsNotNull(soundHandler, "");

        return new SoundHandlerImpl(soundHandler);
    }

    @Override
    @Nullable
    public IMovingObjectPosition getObjectMouseOver() {
        IMovingObjectPosition iMovingObjectPosition;
        RayTraceResult rayTraceResult = this.wrapped.field_71476_x;
        if (rayTraceResult != null) {
            iMovingObjectPosition = new MovingObjectPositionImpl(rayTraceResult);
        } else {
            iMovingObjectPosition = null;
        }
        return iMovingObjectPosition;
    }

    @Override
    @NotNull
    public ITimer getTimer() {
        Timer timer = this.wrapped.field_71428_T;
        Intrinsics.checkExpressionValueIsNotNull(timer, "");

        return new TimerImpl(timer);
    }

    @Override
    @NotNull
    public IRenderManager getRenderManager() {
        RenderManager renderManager = this.wrapped.func_175598_ae();
        Intrinsics.checkExpressionValueIsNotNull(renderManager, "");

        return new RenderManagerImpl(renderManager);
    }

    @Override
    @NotNull
    public IPlayerControllerMP getPlayerController() {
        PlayerControllerMP playerControllerMP = this.wrapped.field_71442_b;
        Intrinsics.checkExpressionValueIsNotNull(playerControllerMP, "");

        return new PlayerControllerMPImpl(playerControllerMP);
    }

    @Override
    @Nullable
    public IGuiScreen getCurrentScreen() {
        IGuiScreen iGuiScreen;
        GuiScreen guiScreen = this.wrapped.field_71462_r;
        if (guiScreen != null) {
            iGuiScreen = new GuiScreenImpl<GuiScreen>(guiScreen);
        } else {
            iGuiScreen = null;
        }
        return iGuiScreen;
    }

    @Override
    @Nullable
    public IEntity getRenderViewEntity() {
        IEntity iEntity;
        Entity entity = this.wrapped.func_175606_aa();
        if (entity != null) {
            iEntity = new EntityImpl<Entity>(entity);
        } else {
            iEntity = null;
        }
        return iEntity;
    }

    @Override
    public void setRenderViewEntity(@Nullable IEntity value) {
        Minecraft wrapped = this.wrapped;
        Entity entity;
        if (value != null) {
            Minecraft wrapped2 = this.wrapped;

            if (value == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.EntityImpl<*>");
            }

            Entity wrapped3 = ((EntityImpl) value).getWrapped();
            wrapped = wrapped2;
            entity = wrapped3;
        } else {
            entity = null;
        }

        wrapped.func_175607_a(entity);
    }

    @Override
    @NotNull
    public IINetHandlerPlayClient getNetHandler() {
        NetHandlerPlayClient netHandlerPlayClient = this.wrapped.func_147114_u();
        if (netHandlerPlayClient == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(netHandlerPlayClient, "");

        return new INetHandlerPlayClientImpl(netHandlerPlayClient);
    }

    @Override
    @NotNull
    public INetHandlerPlayClient getNetHandler2() {
        NetHandlerPlayClient netHandlerPlayClient = this.wrapped.func_147114_u();
        if (netHandlerPlayClient == null) {
            Intrinsics.throwNpe();
        }

        this.getWrapped();

        Intrinsics.checkExpressionValueIsNotNull(netHandlerPlayClient, "");
        return netHandlerPlayClient;
    }

    @Override
    @Nullable
    public IWorldClient getTheWorld() {
        IWorldClient iWorldClient;
        WorldClient worldClient = this.wrapped.field_71441_e;
        if (worldClient != null) {
            iWorldClient = new WorldClientImpl(worldClient);
        } else {
            iWorldClient = null;
        }
        return iWorldClient;
    }

    @Override
    @Nullable
    public IEntityPlayerSP getThePlayer() {
        IEntityPlayerSP player;
        EntityPlayerSP entityPlayerSP = this.wrapped.field_71439_g;
        if (entityPlayerSP != null) {
            player = new EntityPlayerSPImpl<EntityPlayerSP>(entityPlayerSP);
        } else {
            player = null;
        }
        return player;
    }

    @Override
    @NotNull
    public ITextureManager getTextureManager() {
        TextureManager textureManager = this.wrapped.func_110434_K();
        Intrinsics.checkExpressionValueIsNotNull(textureManager, "");

        return new TextureManagerImpl(textureManager);
    }

    @Override
    public boolean isIntegratedServerRunning() {
        return this.wrapped.func_71387_A();
    }

    @Override
    @Nullable
    public IServerData getCurrentServerData() {
        IServerData iServerData;
        ServerData serverData = this.wrapped.func_147104_D();
        if (serverData != null) {
            iServerData = new ServerDataImpl(serverData);
        } else {
            iServerData = null;
        }
        return iServerData;
    }

    @Override
    @NotNull
    public IGameSettings getGameSettings() {
        GameSettings gameSettings = this.wrapped.field_71474_y;
        Intrinsics.checkExpressionValueIsNotNull(gameSettings, "");
        return new GameSettingsImpl(gameSettings);
    }

    @Override
    @NotNull
    public IFontRenderer getFontRendererObj() {
        FontRenderer fontRenderer = this.wrapped.field_71466_p;
        Intrinsics.checkExpressionValueIsNotNull(fontRenderer, "");

        return new FontRendererImpl(fontRenderer);
    }

    @Override
    @NotNull
    public IParticleManager getEffectRenderer() {
        ParticleManager particleManager = this.wrapped.field_71452_i;
        Intrinsics.checkExpressionValueIsNotNull(particleManager, "");

        return new ParticleManagerImpl(particleManager);
    }

    @Override
    public void displayGuiScreen(@Nullable IGuiScreen screen) {
        Minecraft wrapped = this.wrapped;
        GuiScreen guiScreen;
        if (screen != null) {
            Minecraft wrapped2 = this.wrapped;

            if (screen == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.GuiScreenImpl<*>");
            }

            GuiScreen wrapped3 = (GuiScreen) ((GuiScreenImpl) screen).getWrapped();
            wrapped = wrapped2;
            guiScreen = wrapped3;
        } else {
            guiScreen = null;
        }

        wrapped.func_147108_a(guiScreen);
    }

    @Override
    public void rightClickMouse() {
        this.wrapped.func_147121_ag();
    }

    @Override
    public void shutdown() {
        this.wrapped.func_71400_g();
    }

    @Override
    public void toggleFullscreen() {
        this.wrapped.func_71352_k();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof MinecraftImpl && Intrinsics.areEqual(((MinecraftImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Minecraft getWrapped() {
        return this.wrapped;
    }

    public MinecraftImpl(@NotNull Minecraft wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
