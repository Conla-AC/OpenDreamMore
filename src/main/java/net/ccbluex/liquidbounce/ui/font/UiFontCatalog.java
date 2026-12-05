package net.ccbluex.liquidbounce.ui.font;

import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public abstract class UiFontCatalog {
    public static AtlasFontRenderer the;
    public static AtlasFontRenderer be;
    public static AtlasFontRenderer and;
    public static AtlasFontRenderer of;
    public static AtlasFontRenderer a;
    public static AtlasFontRenderer in;
    public static AtlasFontRenderer to;
    public static AtlasFontRenderer have;
    public static AtlasFontRenderer it;
    public static AtlasFontRenderer I;
    public static AtlasFontRenderer that;
    public static AtlasFontRenderer recoveredField_54f541b33929;
    public static AtlasFontRenderer you;
    public static AtlasFontRenderer he;
    public static AtlasFontRenderer with;
    public static AtlasFontRenderer on;
    public static AtlasFontRenderer recoveredField_cd74f19e0150;
    public static AtlasFontRenderer say;
    public static List<AtlasFontRenderer> recoveredField_322cb7911d81;

    public static AtlasFontRenderer the(int intValue) {
        return recoveredField_322cb7911d81.get(intValue - 10);
    }

    public static void the() {
        AtlasFontRenderer strong2;
        AtlasFontRenderer strong3;
        AtlasFontRenderer strong4;
        AtlasFontRenderer strong5;
        AtlasFontRenderer strong6;
        AtlasFontRenderer strong7;
        AtlasFontRenderer strong8;
        AtlasFontRenderer strong9;
        AtlasFontRenderer strong10;
        AtlasFontRenderer strong11;
        AtlasFontRenderer strong12;
        AtlasFontRenderer strong13;
        AtlasFontRenderer strong14;
        AtlasFontRenderer strong15;
        AtlasFontRenderer strong16;
        AtlasFontRenderer strong17;
        AtlasFontRenderer strong18;
        AtlasFontRenderer strong19;
        say = strong19 = new AtlasFontRenderer(UiFontCatalog.and(35), true);
        recoveredField_cd74f19e0150 = strong18 = new AtlasFontRenderer(UiFontCatalog.a(40), true);
        on = strong17 = new AtlasFontRenderer(UiFontCatalog.of(22), true);
        with = strong16 = new AtlasFontRenderer(UiFontCatalog.of(20), true);
        he = strong15 = new AtlasFontRenderer(UiFontCatalog.of(18), true);
        you = strong14 = new AtlasFontRenderer(UiFontCatalog.of(16), true);
        recoveredField_54f541b33929 = strong13 = new AtlasFontRenderer(UiFontCatalog.of(14), true);
        that = strong12 = new AtlasFontRenderer(UiFontCatalog.of(12), true);
        I = strong11 = new AtlasFontRenderer(UiFontCatalog.be(50), true);
        it = strong10 = new AtlasFontRenderer(UiFontCatalog.be(40), true);
        have = strong9 = new AtlasFontRenderer(UiFontCatalog.be(30), true);
        to = strong8 = new AtlasFontRenderer(UiFontCatalog.be(24), true);
        in = strong7 = new AtlasFontRenderer(UiFontCatalog.be(23), true);
        a = strong6 = new AtlasFontRenderer(UiFontCatalog.be(22), true);
        of = strong5 = new AtlasFontRenderer(UiFontCatalog.be(20), true);
        and = strong4 = new AtlasFontRenderer(UiFontCatalog.be(18), true);
        the = strong3 = new AtlasFontRenderer(UiFontCatalog.be(14), true);
        be = strong2 = new AtlasFontRenderer(UiFontCatalog.be(16), true);
        recoveredField_322cb7911d81 = new ArrayList<AtlasFontRenderer>();
    }

    public static Font be(int intValue) {
        try {
            float f = intValue;

            return Font.createFont(0, Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("more/font/product-sans.ttf")).func_110527_b()).deriveFont(0, f);
        } catch (Exception exception) {
            ((Throwable) exception).printStackTrace();

            System.out.println("Error loading font");
            return new Font("default", 0, intValue);
        }
    }

    public static Font and(int intValue) {
        try {
            float f = intValue;

            return Font.createFont(0, Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("more/font/check.ttf")).func_110527_b()).deriveFont(0, f);
        } catch (Exception exception) {
            Exception exception2;

            ((Throwable) (exception2 = exception)).printStackTrace();
        }

        System.out.println("Error loading font");
        return new Font("default", 0, intValue);
    }

    public static Font of(int intValue) {
        try {
            float f = intValue;

            return Font.createFont(0, Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("more/font/product-sans.ttf")).func_110527_b()).deriveFont(0, f);
        } catch (Exception exception) {
            Exception exception2;

            ((Throwable) (exception2 = exception)).printStackTrace();

            System.out.println("Error loading font");
            return new Font("default", 0, intValue);
        }
    }

    public static Font a(int intValue) {
        try {
            float f = intValue;

            return Font.createFont(0, Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("more/font/product-sans.ttf")).func_110527_b()).deriveFont(0, f);
        } catch (Exception exception) {
            Exception exception2;

            ((Throwable) (exception2 = exception)).printStackTrace();

            System.out.println("Error loading font");
            return new Font("default", 0, intValue);
        }
    }
}
