package net.ccbluex.liquidbounce.ui.font.managed;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import java.io.InputStream;
import java.util.EnumMap;
import net.ccbluex.liquidbounce.internal.throwable.FontManagerLambdaBootstrap;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.throwable.UncheckedThrowableBridge;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

final class FontFamilyCache extends EnumMap {
    private FontFamilyCache() {
        super(FontResource.class);
    }

    private FontFamily the(FontResource report2) {
        return (FontFamily)
                this.computeIfAbsent(
                        report2,
                        report3 -> {
                            try {
                                return CachedFontFamily.the(report2, FontFamilyCache.be(report2));
                            } catch (IOException iOException) {
                                IOException iOException2 = iOException;
                                throw UncheckedThrowableBridge.the(iOException2);
                            }
                        });
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Font be(FontResource report2) throws IOException {
        Font font;
        IResource iResource;
        IResourceManager iResourceManager = Minecraft.func_71410_x().func_110442_L();

        StringBuilder textBuilder = new StringBuilder();

        String text = report2.the();
        StringBuilder textBuilder2 = textBuilder.append("more/font/");
        ResourceLocation resourceLocation = new ResourceLocation(((Object) textBuilder2.append(text)).toString());
        try {
            iResource = FontFamilyCache.findResource(iResourceManager, resourceLocation);
        } catch (IOException iOException) {
            IOException iOException2 = iOException;

            StringBuilder textBuilder3 = new StringBuilder().append("Couldn't find resource: ");
            throw new IOException(((Object) textBuilder3.append(resourceLocation)).toString(), iOException2);
        }
        InputStream inputStream = iResource.func_110527_b();
        Throwable throwable = null;
        try {
            font = FontFamilyCache.the(inputStream);
        } catch (Throwable throwable2) {
            throwable = throwable2;
            if (inputStream != null) {
                if (throwable != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable throwable6) {
                        throwable.addSuppressed(throwable6);
                    }
                } else {
                    inputStream.close();
                }
            }
            throw Throwables.rethrow(throwable2);
        }
        if (inputStream != null) inputStream.close();
        return font;
    }

    private static Font the(InputStream inputStream) {
        try {
            return Font.createFont(0, inputStream);
        } catch (FontFormatException fontFormatException) {
            throw new RuntimeException("Resource does not contain the required font tables for the specified format", fontFormatException);
        } catch (IOException iOException) {
            IOException iOException2 = iOException;
            throw new RuntimeException("Couldn't completely read font resource", iOException2);
        }
    }

    private static IResource findResource(IResourceManager manager, ResourceLocation location)
            throws IOException {
        return manager.func_110536_a(location);
    }

    FontFamilyCache(FontManagerLambdaBootstrap economic$1) {
        this();
    }

    static FontFamily the(FontFamilyCache economic$the, FontResource report2) {
        return economic$the.the(report2);
    }
}
