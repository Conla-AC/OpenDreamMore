package net.ccbluex.liquidbounce.render.shader;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ccbluex.liquidbounce.utils.render.RenderCallback;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShaderProgram;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL20;

public class GlowOutlineShader {
    private static final String be;
    private static final String and;
    private static final ShaderProgram of;
    public static boolean the;
    private static Framebuffer a;
    private static final List<RenderCallback> in;

    private GlowOutlineShader() {}

    public static void the(RenderCallback nearly2) {
        if (!the) {
            in.add(nearly2);
            return;
        }
    }

    public static void be(RenderCallback nearly2) {
        nearly2.the();
        if (!the) {
            in.add(nearly2);
            return;
        }
    }

    public static void the(ScaledResolution scaledResolution, Framebuffer framebuffer) {
        if (a == null) {
            return;
        }
        a.func_147610_a(false);
        Iterator iterator2 = in.iterator();
        while (true) {
            if (!iterator2.hasNext()) {
                in.clear();
                framebuffer.func_147610_a(false);

                of.and();
                RenderUtilities.the(GlowOutlineShader.a.field_147617_g, scaledResolution.func_78326_a(), scaledResolution.func_78328_b());
                GL20.glUseProgram(0);
                a.func_147614_f();
                framebuffer.func_147610_a(false);
                return;
            }

            ((RenderCallback) iterator2.next()).the();
        }
    }

    public static void the(int intValue, int intValue2) {
        Framebuffer framebuffer;
        if (a != null) {
            a.func_147608_a();
        }
        a = framebuffer = new Framebuffer(intValue, intValue2, false);
    }

    static {
        and = "#version 120 \n\nvoid main() {\n    gl_TexCoord[0] = gl_MultiTexCoord0;\n    gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\n}";
        be =
                "#version 120\n\nuniform sampler2D texture;\nuniform vec2 texelSize;\n\nuniform vec4 colour;\nuniform float radius;\n\nvoid main() {\n    float a = 0.0;\n    vec3 rgb = colour.rgb;\n    float closest = 1.0;\n    for (float x = -radius; x <= radius; x++) {\n        for (float y = -radius; y <= radius; y++) {\n            vec2 st = gl_TexCoord[0].st + vec2(x, y) * texelSize;\n            vec4 smpl = texture2D(texture, st);\n            float dist = distance(st, gl_TexCoord[0].st);\n            if (smpl.a > 0.0 && dist < closest) {               rgb = smpl.rgb;\n               closest = dist;\n            }\n            a += smpl.a*smpl.a;\n        }\n    }\n    vec4 smpl = texture2D(texture, gl_TexCoord[0].st);\n    gl_FragColor = vec4(rgb, a * colour.a / (4.0 * radius * radius)) * (smpl.a > 0.0 ? 0.0 : 1.0);\n}\n";
        of =
                new GlowOutlineShader$1(
                        "#version 120 \n\nvoid main() {\n    gl_TexCoord[0] = gl_MultiTexCoord0;\n    gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\n}",
                        "#version 120\n\nuniform sampler2D texture;\nuniform vec2 texelSize;\n\nuniform vec4 colour;\nuniform float radius;\n\nvoid main() {\n    float a = 0.0;\n    vec3 rgb = colour.rgb;\n    float closest = 1.0;\n    for (float x = -radius; x <= radius; x++) {\n        for (float y = -radius; y <= radius; y++) {\n            vec2 st = gl_TexCoord[0].st + vec2(x, y) * texelSize;\n            vec4 smpl = texture2D(texture, st);\n            float dist = distance(st, gl_TexCoord[0].st);\n            if (smpl.a > 0.0 && dist < closest) {               rgb = smpl.rgb;\n               closest = dist;\n            }\n            a += smpl.a*smpl.a;\n        }\n    }\n    vec4 smpl = texture2D(texture, gl_TexCoord[0].st);\n    gl_FragColor = vec4(rgb, a * colour.a / (4.0 * radius * radius)) * (smpl.a > 0.0 ? 0.0 : 1.0);\n}\n");
        in = new ArrayList<RenderCallback>();
    }
}
