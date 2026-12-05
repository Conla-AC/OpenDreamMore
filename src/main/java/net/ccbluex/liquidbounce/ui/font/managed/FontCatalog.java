package net.ccbluex.liquidbounce.ui.font.managed;

import java.awt.Font;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.ui.font.FontDescriptor;
import net.ccbluex.liquidbounce.ui.font.LegacyFontRenderer;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.util.ResourceLocation;

public class FontCatalog extends MinecraftInstance {
    @FontDescriptor(the = "Minecraft Font")
    public static final IFontRenderer the;

    @FontDescriptor(the = "Roboto Medium", be = 18)
    public static IFontRenderer be;

    @FontDescriptor(the = "Roboto Medium", be = 20)
    public static IFontRenderer and;

    @FontDescriptor(the = "flux", be = 18)
    public static IFontRenderer of;

    @FontDescriptor(the = "flux", be = 23)
    public static IFontRenderer a;

    @FontDescriptor(the = "flux", be = 10)
    public static IFontRenderer in;

    @FontDescriptor(the = "Roboto Bold", be = 90)
    public static IFontRenderer to;

    @FontDescriptor(the = "Product Sans", be = 18)
    public static IFontRenderer have;

    @FontDescriptor(the = "Product Sans", be = 20)
    public static IFontRenderer it;

    @FontDescriptor(the = "Product Sans", be = 37)
    public static IFontRenderer I;

    @FontDescriptor(the = "Product Sans", be = 40)
    public static IFontRenderer that;

    @FontDescriptor(the = "Notification Icon", be = 35)
    public static IFontRenderer recoveredField_ba7c1db14548;

    @FontDescriptor(the = "Notification Icon", be = 40)
    public static IFontRenderer you;

    @FontDescriptor(the = "Tenacity", be = 40)
    public static IFontRenderer he;

    @FontDescriptor(the = "Tenacity", be = 20)
    public static IFontRenderer with;

    @FontDescriptor(the = "Tenacitybold", be = 15)
    public static IFontRenderer on;

    @FontDescriptor(the = "Tenacitybold", be = 18)
    public static IFontRenderer recoveredField_671dcaf468e2;

    @FontDescriptor(the = "Tenacitybold", be = 20)
    public static IFontRenderer say;

    @FontDescriptor(the = "Tenacitybold", be = 21)
    public static IFontRenderer recoveredField_a259f1e4e610;

    @FontDescriptor(the = "Tenacitycheck", be = 30)
    public static IFontRenderer they;

    @FontDescriptor(the = "Posterama", be = 15)
    public static IFontRenderer at;

    @FontDescriptor(the = "Posterama", be = 18)
    public static IFontRenderer but;

    @FontDescriptor(the = "Posterama", be = 20)
    public static IFontRenderer we;

    @FontDescriptor(the = "NB", be = 18)
    public static IFontRenderer his;

    @FontDescriptor(the = "NB", be = 20)
    public static IFontRenderer from;

    @FontDescriptor(the = "Roboto Medium", be = 13)
    public static IFontRenderer not;

    @FontDescriptor(the = "Roboto Medium", be = 15)
    public static IFontRenderer n;

    @FontDescriptor(the = "Roboto Medium", be = 18)
    public static IFontRenderer t;

    @FontDescriptor(the = "Roboto Medium", be = 20)
    public static IFontRenderer by;

    @FontDescriptor(the = "Roboto Medium", be = 22)
    public static IFontRenderer she;

    public static void initializeFonts() {
        long l = System.currentTimeMillis();
        ClientUtils.getLogger().info("Loading Fonts.");
        not = FontCatalog.be("sfui.ttf", 13);
        n = FontCatalog.be("sfui.ttf", 15);
        t = FontCatalog.be("sfui.ttf", 18);
        by = FontCatalog.be("sfui.ttf", 20);
        she = FontCatalog.be("sfui.ttf", 22);
        be = FontCatalog.be("roboto-medium.ttf", 18);
        and = FontCatalog.be("roboto-medium.ttf", 20);
        to = FontCatalog.be("roboto-bold.ttf", 90);
        have = FontCatalog.be("product-sans.ttf", 18);
        it = FontCatalog.be("product-sans.ttf", 20);
        I = FontCatalog.be("product-sans.ttf", 37);
        that = FontCatalog.be("product-sans.ttf", 40);
        recoveredField_ba7c1db14548 = FontCatalog.be("notification-icon.ttf", 35);
        you = FontCatalog.be("notification-icon.ttf", 40);
        at = FontCatalog.be("posterama.ttf", 15);
        but = FontCatalog.be("posterama.ttf", 18);
        we = FontCatalog.be("posterama.ttf", 20);
        with = FontCatalog.be("tenacitybold.ttf", 40);
        he = FontCatalog.be("tenacitybold.ttf", 40);
        on = FontCatalog.be("tenacitybold.ttf", 15);
        recoveredField_671dcaf468e2 = FontCatalog.be("tenacitybold.ttf", 18);
        say = FontCatalog.be("tenacitybold.ttf", 20);
        recoveredField_a259f1e4e610 = FontCatalog.be("tenacitybold.ttf", 21);
        they = FontCatalog.be("tenacitycheck.ttf", 30);
        of = FontCatalog.be("fluxicon.ttf", 18);
        in = FontCatalog.be("fluxicon.ttf", 10);
        a = FontCatalog.be("fluxicon.ttf", 23);
        his = FontCatalog.be("newicon.ttf", 18);
        from = FontCatalog.be("newicon.ttf", 23);

        StringBuilder textBuilder = new StringBuilder();
        long longValue = System.currentTimeMillis() - l;

        StringBuilder textBuilder2 = textBuilder.append("Loaded Fonts. (").append(longValue);
        ClientUtils.getLogger().info(((Object) textBuilder2.append("ms)")).toString());
    }

    public static IFontRenderer getFontRenderer(String name, int size) {
        for (Field field : FontCatalog.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                Object renderer = field.get(null);
                if (!(renderer instanceof IFontRenderer)) {
                    continue;
                }
                FontDescriptor metadata = field.getAnnotation(FontDescriptor.class);
                if (metadata.the().equals(name) && metadata.be() == size) {
                    return (IFontRenderer) renderer;
                }
            } catch (IllegalAccessException exception) {
                exception.printStackTrace();
            }
        }
        return be("default", 35);
    }

    public static FontMetadata the(IFontRenderer renderer) {
        for (Field field : FontCatalog.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                Object value = field.get(null);

                System.out.println(field.get(null) == null);
                if (!value.equals(renderer)) {
                    continue;
                }
                FontDescriptor metadata = field.getAnnotation(FontDescriptor.class);
                return new FontMetadata(metadata.the(), metadata.be());
            } catch (IllegalAccessException exception) {
                exception.printStackTrace();
            }
        }
        return null;
    }

    public static List be() {
        ArrayList<IFontRenderer> renderers = new ArrayList<IFontRenderer>();
        Field[] fields = FontCatalog.class.getDeclaredFields();
        for (Field field : fields) {
            try {
                field.setAccessible(true);
                Object renderer = field.get(null);
                if (renderer instanceof IFontRenderer) {
                    renderers.add((IFontRenderer) renderer);
                }
            } catch (IllegalAccessException exception) {
                exception.printStackTrace();
            }
        }
        return renderers;
    }

    private static IFontRenderer be(String text, int intValue) {
        Font font;
        try {
            StringBuilder textBuilder = new StringBuilder().append("more/font/");
            InputStream inputStream =
                    MinecraftInstance.minecraft.func_110442_L().func_110536_a(new ResourceLocation(((Object) textBuilder.append(text)).toString())).func_110527_b();
            Font font2 = Font.createFont(0, inputStream);
            float f = intValue;

            font2 = font2.deriveFont(0, f);
            inputStream.close();
            font = font2;
            return MinecraftInstance.classProvider.wrapFontRenderer(new LegacyFontRenderer(font));
        } catch (Exception exception) {
            Exception exception2;

            ((Throwable) (exception2 = exception)).printStackTrace();
            font = new Font("default", 0, intValue);
            return MinecraftInstance.classProvider.wrapFontRenderer(new LegacyFontRenderer(font));
        }
    }

    static {
        the = MinecraftInstance.mc.getFontRendererObj();
    }
}
