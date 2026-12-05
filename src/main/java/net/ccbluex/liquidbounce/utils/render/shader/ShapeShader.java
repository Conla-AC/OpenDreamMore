package net.ccbluex.liquidbounce.utils.render.shader;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class ShapeShader extends MinecraftInstance {
    private final int the;
    private final String be =
            "#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color1, color2, color3, color4;\nuniform float radius;\n\n#define NOISE .5/255.0\n\nfloat roundSDF(vec2 p, vec2 b, float r) {\n    return length(max(abs(p) - b , 0.0)) - r;\n}\n\nvec3 createGradient(vec2 coords, vec3 color1, vec3 color2, vec3 color3, vec3 color4){\n    vec3 color = mix(mix(color1.rgb, color2.rgb, coords.y), mix(color3.rgb, color4.rgb, coords.y), coords.x);\n    //Dithering the color\n    // from https://shader-tutorial.dev/advanced/color-banding-dithering/\n    color += mix(NOISE, -NOISE, fract(sin(dot(coords.xy, vec2(12.9898, 78.233))) * 43758.5453));\n    return color;\n}\n\nvoid main() {\n    vec2 st = gl_TexCoord[0].st;\n    vec2 halfSize = rectSize * .5;\n    \n    float smoothedAlpha =  (1.0-smoothstep(0.0, 2., roundSDF(halfSize - (gl_TexCoord[0].st * rectSize), halfSize - radius - 1., radius))) * color1.a;\n    gl_FragColor = vec4(createGradient(st, color1.rgb, color2.rgb, color3.rgb, color4.rgb), smoothedAlpha);\n}";
    private final String and =
            "#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color;\nuniform float radius;\nuniform bool blur;\n\nfloat roundSDF(vec2 p, vec2 b, float r) {\n    return length(max(abs(p) - b, 0.0)) - r;\n}\n\n\nvoid main() {\n    vec2 rectHalf = rectSize * .5;\n    // Smooth the result (free antialiasing).\n    float smoothedAlpha =  (1.0-smoothstep(0.0, 1.0, roundSDF(rectHalf - (gl_TexCoord[0].st * rectSize), rectHalf - radius - 1., radius))) * color.a;\n    gl_FragColor = vec4(color.rgb, smoothedAlpha);// mix(quadColor, shadowColor, 0.0);\n\n}";
    private String of =
            "uniform vec2 location, rectSize;\nuniform float radius;\nuniform vec4 color;\nfloat circle(vec2 pos)\n{\n    float d = length(pos);\n    return d;\n}\nvoid main() {\n  vec2 st = gl_FragCoord.xy - location - (rectSize * .5);\n  float distance = circle(st);\n  float blendAmount =  (1.0 - smoothstep(0.,2.,distance - radius)) * color.a;\ngl_FragColor = vec4(color.rgb, blendAmount);\n}";

    public ShapeShader(String text, String text2) {
        int program = GL20.glCreateProgram();
        try {
            int fragmentShader;
            switch (text) {
                case "roundedRect":
                    fragmentShader =
                            this.the(
                                    new ByteArrayInputStream(
                                            ("#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color;\nuniform float radius;\nuniform bool blur;\n\nfloat roundSDF(vec2 p, vec2 b, float r) {\n    return length(max(abs(p) - b, 0.0)) - r;\n}\n\n\nvoid main() {\n    vec2 rectHalf = rectSize * .5;\n    // Smooth the result (free antialiasing).\n    float smoothedAlpha =  (1.0-smoothstep(0.0, 1.0, roundSDF(rectHalf - (gl_TexCoord[0].st * rectSize), rectHalf - radius - 1., radius))) * color.a;\n    gl_FragColor = vec4(color.rgb, smoothedAlpha);// mix(quadColor, shadowColor, 0.0);\n\n}").getBytes()),
                                    35632);
                    break;
                case "roundedRectGradient":
                    fragmentShader =
                            this.the(
                                    new ByteArrayInputStream(
                                            ("#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color1, color2, color3, color4;\nuniform float radius;\n\n#define NOISE .5/255.0\n\nfloat roundSDF(vec2 p, vec2 b, float r) {\n    return length(max(abs(p) - b , 0.0)) - r;\n}\n\nvec3 createGradient(vec2 coords, vec3 color1, vec3 color2, vec3 color3, vec3 color4){\n    vec3 color = mix(mix(color1.rgb, color2.rgb, coords.y), mix(color3.rgb, color4.rgb, coords.y), coords.x);\n    //Dithering the color\n    // from https://shader-tutorial.dev/advanced/color-banding-dithering/\n    color += mix(NOISE, -NOISE, fract(sin(dot(coords.xy, vec2(12.9898, 78.233))) * 43758.5453));\n    return color;\n}\n\nvoid main() {\n    vec2 st = gl_TexCoord[0].st;\n    vec2 halfSize = rectSize * .5;\n    \n    float smoothedAlpha =  (1.0-smoothstep(0.0, 2., roundSDF(halfSize - (gl_TexCoord[0].st * rectSize), halfSize - radius - 1., radius))) * color1.a;\n    gl_FragColor = vec4(createGradient(st, color1.rgb, color2.rgb, color3.rgb, color4.rgb), smoothedAlpha);\n}").getBytes()),
                                    35632);
                    break;
                case "circle":
                    fragmentShader = this.the(new ByteArrayInputStream((this.of).getBytes()), 35632);
                    break;
                default:
                    fragmentShader = this.the(Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation(text)).func_110527_b(), 35632);
                    break;
            }
            GL20.glAttachShader(program, fragmentShader);
            GL20.glAttachShader(program, this.the(Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation(text2)).func_110527_b(), 35633));
        } catch (IOException failure) {
            failure.printStackTrace();
        }
        GL20.glLinkProgram(program);
        if (GL20.glGetProgrami(program, 35714) == 0) {
            throw new IllegalStateException("Shader failed to link!");
        }
        this.the = program;
    }

    public ShapeShader(String text) {
        this(text, "more/shader/vertex.vsh");
    }

    public static void the(float f, float floatValue, float floatValue2, float floatValue3) {
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.0f, 0.0f);
        GL11.glVertex2f(f, floatValue);
        GL11.glTexCoord2f(0.0f, 1.0f);
        GL11.glVertex2f(f, floatValue + floatValue3);
        GL11.glTexCoord2f(1.0f, 1.0f);
        GL11.glVertex2f(f + floatValue2, floatValue + floatValue3);
        GL11.glTexCoord2f(1.0f, 0.0f);
        GL11.glVertex2f(f + floatValue2, floatValue);
        GL11.glEnd();
    }

    public static String the(InputStream inputStream) {
        StringBuilder textBuilder = new StringBuilder();
        try {
            BufferedReader bufferedReader;
            String text;
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
            while ((text = (bufferedReader = bufferedReader2).readLine()) != null) {
                textBuilder.append(text).append('\n');
            }
            return ((Object) textBuilder).toString();
        } catch (Exception exception) {
            Exception exception2;

            ((Throwable) (exception2 = exception)).printStackTrace();
        }
        return ((Object) textBuilder).toString();
    }

    public void the() {
        GL20.glUseProgram(this.the);
    }

    public void be() {
        GL20.glUseProgram(0);
    }

    public int the(String text) {
        return GL20.glGetUniformLocation(this.the, text);
    }

    public void the(String text, float... fArray) {
        int intValue = GL20.glGetUniformLocation(this.the, text);
        switch (fArray.length) {
            case 1:
                {
                    GL20.glUniform1f(intValue, fArray[0]);
                    return;
                }
            case 2:
                {
                    GL20.glUniform2f(intValue, fArray[0], fArray[1]);
                    return;
                }
            case 3:
                {
                    GL20.glUniform3f(intValue, fArray[0], fArray[1], fArray[2]);
                    return;
                }
            case 4:
                {
                    GL20.glUniform4f(intValue, fArray[0], fArray[1], fArray[2], fArray[3]);
                    return;
                }
        }
    }

    public void the(String text, int... nArray) {
        int intValue = GL20.glGetUniformLocation(this.the, text);
        if (nArray.length > 1) {
            GL20.glUniform2i(intValue, nArray[0], nArray[1]);
            return;
        }
        GL20.glUniform1i(intValue, nArray[0]);
    }

    private int the(InputStream inputStream, int intValue) {
        int intValue2 = GL20.glCreateShader(intValue);
        GL20.glShaderSource(intValue2, ShapeShader.the(inputStream));
        GL20.glCompileShader(intValue2);
        if (GL20.glGetShaderi(intValue2, 35713) == 0) {
            String text = GL20.glGetShaderInfoLog(intValue2, 4096);

            System.out.println(text);
            throw new IllegalStateException(String.format("Shader (%s) failed to compile!", intValue));
        }
        return intValue2;
    }
}
