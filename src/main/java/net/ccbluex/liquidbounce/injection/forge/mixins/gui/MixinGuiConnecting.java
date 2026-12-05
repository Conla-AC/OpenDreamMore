package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicInteger;
import net.ccbluex.liquidbounce.injection.backend.ServerDataImplKt;
import net.ccbluex.liquidbounce.ui.client.multiplayer.ServerReconnectHelper;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.CPacketLoginStart;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {GuiConnecting.class})
public abstract class MixinGuiConnecting extends GuiScreen {
    @Shadow @Final private static AtomicInteger field_146372_a;
    @Shadow @Final private static Logger field_146370_f;
    @Shadow private NetworkManager field_146371_g;
    @Shadow private boolean field_146373_h;
    @Shadow @Final private GuiScreen field_146374_i;

    @Inject(
            method = {"connect"},
            at = {@At(value = "HEAD")})
    private void headConnect(String ip, int port, CallbackInfo callbackInfo) {
        ServerReconnectHelper.the = ServerDataImplKt.wrap(new ServerData("", ip + ":" + port, false));
    }

    @Overwrite
    private void func_146367_a(String ip, int port) {
        field_146370_f.info("Connecting to " + ip + ", " + port);
        new Thread(
                        () -> {
                            InetAddress inetaddress = null;
                            try {
                                if (this.field_146373_h) {
                                    return;
                                }
                                inetaddress = InetAddress.getByName(ip);
                                this.field_146371_g = NetworkManager.func_181124_a(inetaddress, port, this.field_146297_k.field_71474_y.func_181148_f());
                                this.field_146371_g.func_150719_a(new NetHandlerLoginClient(this.field_146371_g, this.field_146297_k, this.field_146374_i));
                                this.field_146371_g.func_179290_a(new C00Handshake(ip, port, EnumConnectionState.LOGIN, true));
                                this.field_146371_g.func_179290_a(new CPacketLoginStart(this.field_146297_k.func_110432_I().func_148256_e()));
                            } catch (UnknownHostException unknownhostexception) {
                                if (this.field_146373_h) {
                                    return;
                                }
                                field_146370_f.error("Couldn't connect to server", (Throwable) unknownhostexception);
                                this.field_146297_k.func_147108_a(
                                        new GuiDisconnected(this.field_146374_i, "connect.failed", new TextComponentTranslation("disconnect.genericReason", "Unknown host")));
                            } catch (Exception exception) {
                                if (this.field_146373_h) {
                                    return;
                                }
                                field_146370_f.error("Couldn't connect to server", (Throwable) exception);
                                String s = exception.toString();
                                if (inetaddress != null) {
                                    String s1 = inetaddress + ":" + port;
                                    s = s.replaceAll(s1, "");
                                }
                                this.field_146297_k.func_147108_a(
                                        new GuiDisconnected(this.field_146374_i, "connect.failed", new TextComponentTranslation("disconnect.genericReason", s)));
                            }
                        },
                        "Server Connector #" + field_146372_a.incrementAndGet()).start();
    }

    @Override
    @Overwrite
    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
        this.func_146276_q_();
        RenderUtilities.the((float)(scaledResolution.func_78326_a() / 2), (float)(scaledResolution.func_78328_b() / 4 + 70));
        String ip = "Unknown";
        ServerData serverData = this.field_146297_k.func_147104_D();
        if (serverData != null) {
            ip = serverData.field_78845_b;
        }
        FontCatalog.and.drawCenteredString("Connecting to", scaledResolution.func_78326_a() / 2, scaledResolution.func_78328_b() / 4 + 110, 0xFFFFFF, true);
        FontCatalog.be.drawCenteredString(ip, scaledResolution.func_78326_a() / 2, scaledResolution.func_78328_b() / 4 + 120, 5407227, true);
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
}
