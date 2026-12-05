package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Base64;
import javax.imageio.ImageIO;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.system.SystemTrayNotifier;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@HudElementInfo(the = "Image")
public final class Image extends AbstractHudElement {
    private final TextValue be;
    private final IResourceLocation and;
    private int of;
    private int a;
    public static final ImageCompanion the;

    @Override
    @NotNull
    public Border you() {
        RenderUtilities.the(this.and, 0, 0, this.of / 2, this.a / 2);

        return new Border(0.0f, 0.0f, (float) this.of / 2.0f, (float) this.a / 2.0f);
    }

    @Override
    public boolean that() {
        File file = SystemTrayNotifier.the();
        if (file == null) return false;

        if (!file.exists()) {
            SystemTrayNotifier.the("Error", "The file does not exist.");
            return false;
        }

        if (file.isDirectory()) {
            SystemTrayNotifier.the("Error", "The file is a directory.");
            return false;
        }

        this.the(file);
        return true;
    }

    private final Image the(String text) {
        try {
            ((Value) this.be).changeValue(text);

            Base64.Decoder decoder = Base64.getDecoder();
            Object value = new ByteArrayInputStream(decoder.decode(text));
            BufferedImage bufferedImage = ImageIO.read((InputStream) value);
            ((InputStream) value).close();

            Intrinsics.checkExpressionValueIsNotNull(bufferedImage, "");

            this.of = bufferedImage.getWidth();

            this.a = bufferedImage.getHeight();

            MinecraftInstance.mc.getTextureManager().loadTexture(this.and, MinecraftInstance.classProvider.createDynamicTexture(bufferedImage));
            return this;
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        return this;
    }

    @NotNull
    public final Image the(@NotNull File file) {
        Intrinsics.checkParameterIsNotNull(file, "");
        try {
            byte[] byArray = Files.readAllBytes(file.toPath());

            String text = Base64.getEncoder().encodeToString(byArray);
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            this.the(text);
            return this;
        } catch (Exception exception) {
            Exception exception2;

            ((Throwable) (exception2 = exception)).printStackTrace();
        }
        return this;
    }

    public Image() {
        super(0.0, 0.0, 0.0f, null, 15, null);
        this.be = new ImageTextValue(this, "Image", "");

        RandomUtils randomUtils = RandomUtils.the;
        this.and = MinecraftInstance.classProvider.createResourceLocation(randomUtils.the(128));
        this.of = 64;
        this.a = 64;
    }

    static {
        the = new ImageCompanion(null);
    }

    public static final Image the(Image appear2, String text) {
        return appear2.the(text);
    }
}
